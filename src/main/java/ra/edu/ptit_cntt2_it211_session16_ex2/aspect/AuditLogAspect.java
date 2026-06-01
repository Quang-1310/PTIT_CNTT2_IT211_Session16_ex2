package ra.edu.ptit_cntt2_it211_session16_ex2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Objects;

@Aspect
@Component
public class AuditLogAspect {

    @After("execution(* ra.edu.ptit_cntt2_it211_session16_ex2.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String username = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        LocalDateTime now = LocalDateTime.now();

        System.out.println("[AUDIT LOG] Tài khoản '" + username + "' đã gọi hàm '" + methodName + "' vào lúc " + now);
    }
}
