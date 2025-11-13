import { Routes, Route, NavLink, Outlet, useNavigate, useOutletContext } from 'react-router-dom'
import { useEffect, useState } from 'react'
import './App.css'

function Layout() {
  const navigate = useNavigate()
  const [session, setSession] = useState({ authenticated: false, role: null, username: null, loading: true })

  useEffect(() => {
    fetch('http://localhost:8081/api/session', { credentials: 'include' })
      .then(r => r.ok ? r.json() : Promise.resolve({ authenticated: false }))
      .then(data => setSession({ ...data, loading: false }))
      .catch(() => setSession({ authenticated: false, role: null, username: null, loading: false }))
  }, [])

  const onLogout = async () => {
    try {
      await fetch('http://localhost:8081/logout', {
        method: 'POST',
        credentials: 'include',
      })
    } catch (e) {
      console.error('Error al cerrar sesión:', e)
    } finally {
      setSession({ authenticated: false, role: null, username: null, loading: false })
      navigate('/login')
    }
  }

  return (
    <div className="app">
      <nav className="navbar">
        <div className="container navbar-inner">
          <span className="brand">Sabor Gourmet</span>
          <div className="nav-links">
            {!session.authenticated && (
              <NavLink to="/login" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Login</NavLink>
            )}
            {session.authenticated && session.role === 'ADMIN' && (
              <>
                <NavLink to="/admin" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Admin</NavLink>
                <NavLink to="/inventario" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Inventario</NavLink>
                <NavLink to="/pedidos" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Pedidos</NavLink>
                <NavLink to="/ventas" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Ventas</NavLink>
                <button onClick={onLogout} className="btn small" style={{ marginLeft: '12px' }}>Cerrar sesión</button>
              </>
            )}
            {session.authenticated && session.role !== 'ADMIN' && (
              <>
                <NavLink to="/inventario" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Inventario</NavLink>
                <NavLink to="/pedidos" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Pedidos</NavLink>
                <NavLink to="/ventas" className={({isActive}) => isActive ? 'nav-link active' : 'nav-link'}>Ventas</NavLink>
                <button onClick={onLogout} className="btn small" style={{ marginLeft: '12px' }}>Cerrar sesión</button>
              </>
            )}
          </div>
        </div>
      </nav>
      <main className="container">
        <Outlet context={{ session }} />
      </main>
    </div>
  )
}

// Página inicial: login primero y redirección por rol
function Login() {
  const { session } = useOutletContext()
  const navigate = useNavigate()
  useEffect(() => {
    if (session.authenticated && !session.loading) {
      if (session.role === 'ADMIN') navigate('/admin')
      else navigate('/pedidos')
    }
  }, [session, navigate])
  return (
    <section className="login">
      <h1 className="page-title">Iniciar sesión</h1>
      <form action="http://localhost:8081/login" method="post" className="login-form">
        <div className="field">
          <label htmlFor="username">Usuario</label>
          <input id="username" name="username" type="text" required />
        </div>
        <div className="field">
          <label htmlFor="password">Contraseña</label>
          <input id="password" name="password" type="password" required />
        </div>
        <button type="submit" className="btn">Entrar</button>
      </form>
    </section>
  )
}

// Admin: visible sólo para ADMIN

function Admin() {
  const { session } = useOutletContext()
  const navigate = useNavigate()
  const [usuarios, setUsuarios] = useState([])
  useEffect(() => {
    if (!session.loading) {
      if (!session.authenticated) navigate('/login')
      else if (session.role !== 'ADMIN') navigate('/pedidos')
    }
  }, [session, navigate])
  useEffect(() => {
    if (session.authenticated && session.role === 'ADMIN') {
      fetch('http://localhost:8081/api/usuarios', { credentials: 'include' })
        .then(r => r.ok ? r.json() : [])
        .then(setUsuarios)
        .catch(() => setUsuarios([]))
    }
  }, [session])
  return (
    <section>
      <h1 className="page-title">Panel de Administración</h1>
      <p className="muted">Gestión de mesas y usuarios.</p>
      <div className="actions"><button className="btn">Nueva mesa</button><button className="btn secondary">Exportar</button></div>
      <table className="table">
        <thead>
          <tr><th>Nº Mesa</th><th>Capacidad</th><th>Estado</th><th>Acciones</th></tr>
        </thead>
        <tbody>
          <tr><td>1</td><td>4</td><td>DISPONIBLE</td><td><button className="btn small">Editar</button></td></tr>
          <tr><td>2</td><td>6</td><td>OCUPADA</td><td><button className="btn small">Editar</button></td></tr>
        </tbody>
      </table>
      <h2 className="page-title" style={{fontSize:'22px'}}>Usuarios y roles</h2>
      <table className="table">
        <thead>
          <tr><th>Usuario</th><th>Rol</th><th>Estado</th></tr>
        </thead>
        <tbody>
          {usuarios.map(u => (
            <tr key={u.username}><td>{u.username}</td><td>{u.rol}</td><td>{u.estado ? 'ACTIVO' : 'INACTIVO'}</td></tr>
          ))}
          {usuarios.length === 0 && (
            <tr><td colSpan={3} className="muted">Sin usuarios cargados</td></tr>
          )}
        </tbody>
      </table>
    </section>
  )
}

function Inventario() {
  const { session } = useOutletContext()
  const esAdmin = session.authenticated && session.role === 'ADMIN'
  const navigate = useNavigate()
  useEffect(() => {
    if (!session.loading && !session.authenticated) {
      navigate('/login')
    }
  }, [session, navigate])
  return (
    <section>
      <h1 className="page-title">Inventario</h1>
      <p className="muted">Listado y control de productos.</p>
      {esAdmin && (
        <div className="actions"><button className="btn">Añadir producto</button><button className="btn secondary">Importar</button></div>
      )}
      <table className="table">
        <thead>
          <tr>
            <th>Producto</th><th>Stock</th><th>Precio</th>
            {esAdmin && <th>Acciones</th>}
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>Tomates</td><td>35</td><td>S/ 2.50</td>
            {esAdmin && <td><button className="btn small">Editar</button></td>}
          </tr>
          <tr>
            <td>Queso</td><td>20</td><td>S/ 4.80</td>
            {esAdmin && <td><button className="btn small">Editar</button></td>}
          </tr>
        </tbody>
      </table>
    </section>
  )
}

function Pedidos() {
  const { session } = useOutletContext()
  const navigate = useNavigate()
  useEffect(() => {
    if (!session.loading && !session.authenticated) {
      navigate('/login')
    }
  }, [session, navigate])
  return (
    <section>
      <h1 className="page-title">Pedidos</h1>
      <p className="muted">Gestión de órdenes actuales.</p>
      <div className="grid">
        <div className="card"><h3>Mesa 2</h3><p>Estado: EN_PREPARACION</p><button className="btn small">Ver</button></div>
        <div className="card"><h3>Mesa 5</h3><p>Estado: PENDIENTE</p><button className="btn small">Ver</button></div>
      </div>
    </section>
  )
}

function Ventas() {
  const { session } = useOutletContext()
  const navigate = useNavigate()
  useEffect(() => {
    if (!session.loading && !session.authenticated) {
      navigate('/login')
    }
  }, [session, navigate])
  return (
    <section>
      <h1 className="page-title">Ventas</h1>
      <p className="muted">Registro y cierre de ventas.</p>
      <div className="grid">
        <div className="card"><h3>Hoy</h3><p>Total: S/ 320.00</p></div>
        <div className="card"><h3>Ayer</h3><p>Total: S/ 280.50</p></div>
      </div>
    </section>
  )
}

export default function App() {
  return (
    <Routes>
      <Route element={<Layout />}> 
        <Route index element={<Login />} />
        <Route path="login" element={<Login />} />
        <Route path="admin" element={<Admin />} />
        <Route path="inventario" element={<Inventario />} />
        <Route path="pedidos" element={<Pedidos />} />
        <Route path="ventas" element={<Ventas />} />
        <Route path="*" element={<section><h1>404</h1><p>Página no encontrada</p></section>} />
      </Route>
    </Routes>
  )
}
