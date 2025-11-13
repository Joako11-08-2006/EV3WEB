package com.saborgourmet.app.aop;

import com.saborgourmet.app.model.Bitacora;
import com.saborgourmet.app.model.Usuario;
import com.saborgourmet.app.repository.BitacoraRepository;
import com.saborgourmet.app.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditoriaAspect {

    private final BitacoraRepository bitacoraRepository;
    private final UsuarioRepository usuarioRepository;

    @AfterReturning("@annotation(com.saborgourmet.app.aop.Auditable)")
    @SuppressWarnings("null")
    public void audit(JoinPoint jp) {
        MethodSignature sig = (MethodSignature) jp.getSignature();
        Method method = sig.getMethod();
        Auditable auditable = method.getAnnotation(Auditable.class);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = null;
        if (auth != null && auth.isAuthenticated()) {
            usuario = usuarioRepository.findByNombreUsuario(auth.getName()).orElse(null);
        }

        Bitacora b = Bitacora.builder()
                .usuario(usuario)
                .accion(auditable.action())
                .recurso(auditable.resource().isEmpty() ? method.getDeclaringClass().getSimpleName() + "." + method.getName() : auditable.resource())
                .fechaHora(LocalDateTime.now())
                .build();
        bitacoraRepository.save(b);
    }
}