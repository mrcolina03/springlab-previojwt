package espe.edu.ec.springlabpreviojwt.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) {
        request.setAttribute("t0", System.currentTimeMillis());
        // Log inicial opcional
        System.out.println("preHandle -> " + request.getMethod() + " " + request.getRequestURI());
        return true;
    }

    @Override
    public void postHandle(@NonNull HttpServletRequest request,
                           @NonNull HttpServletResponse response,
                           @NonNull Object handler,
                           @Nullable ModelAndView modelAndView) {
        Long t0 = (Long) request.getAttribute("t0");
        if (t0 != null) {
            long elapsed = System.currentTimeMillis() - t0;
            // Se añade el header personalizado
            response.addHeader("X-Elapsed-Time", elapsed + " ms");
        }
    }

    @Override
    public void afterCompletion(@NonNull HttpServletRequest request,
                                @NonNull HttpServletResponse response,
                                @NonNull Object handler,
                                @Nullable Exception ex) {
        Long t0 = (Long) request.getAttribute("t0");
        long elapsed = (t0 == null ? 0 : System.currentTimeMillis() - t0);

        // Registro en consola solicitado
        System.out.println("Audit -> Método: " + request.getMethod() +
                ", URI: " + request.getRequestURI() +
                ", Status: " + response.getStatus() +
                ", Tiempo: " + elapsed + " ms");
    }
}