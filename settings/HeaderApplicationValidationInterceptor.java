package com.example.app.settings;

import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

@Component
public class HeaderApplicationValidationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            @NotNull HttpServletResponse response,
            @NotNull Object handler
    ) throws Exception {
        String headerValue = request.getHeader("Application");
        String newAppHeader = request.getHeader("NewAPP");

        if (nonNull(headerValue) && Integer.parseInt(headerValue) <= 2) {
            // Se for um app antigo (Application <= 2) e não tiver o header NewAPP=true, bloqueia
            if (isNull(newAppHeader) || !newAppHeader.equals("true")) {
                response.setStatus(HttpServletResponse.SC_PRECONDITION_FAILED);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"error\": \"Funcionalidade não disponível para os aplicativos (Android e iOS). A solicitação deve ser feita por meio da Cora.\"}");
                return false;
            }
        }

        return true;
    }
}
