package org.rikkei.session07.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
            execution(
            * org.rikkei.session07.service.impl.ProductServiceImpl.deleteProduct(..))
            &&
            args(id,username,role)
            """)
    public void checkAdmin(
            Long id,
            String username,
            String role) {

        if (!role.equalsIgnoreCase("ADMIN")) {

            throw new SecurityException(
                    "Only ADMIN can delete product");
        }
    }
}