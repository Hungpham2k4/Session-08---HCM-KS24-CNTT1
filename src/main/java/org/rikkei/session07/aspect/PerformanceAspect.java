package org.rikkei.session07.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around("""
            execution(
            * org.rikkei.session07.service.impl.ProductServiceImpl.inspectInventory(..))
            """)
    public Object measureTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start =
                System.currentTimeMillis();

        Object result =
                joinPoint.proceed();

        long end =
                System.currentTimeMillis();

        System.out.println(
                "Inventory inspection executed in "
                        + (end - start)
                        + " ms");

        return result;
    }
}