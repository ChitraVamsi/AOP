package in.vamsi.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(* in.vamsi.*.*.*(..))")
//    public void beforeCoreLogic(JoinPoint joinPoint){
//        System.out.println("Starting...");
//        System.out.println("Method: "+ joinPoint.getSignature());
//
//    }
//
//    @After("execution(* in.vamsi.*.*.*(..))")
//    public void afterCoreLogic(JoinPoint joinPoint){
//        System.out.println("Stopping...");
//        System.out.println("Method: "+ joinPoint.getSignature());
//    }

    // @Before After rendu around lone raskochuu..
    @Around("execution(* in.vamsi.*.*.*(..))")
    public void aroundCoreLogic(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("Starting...");
        proceedingJoinPoint.proceed();
        System.out.println("Stopping");
    }

//    @AfterReturning("execution(* in.vamsi.*.*.*(..))")
//    public void afterReturningLogic(JoinPoint joinPoint){
//        System.out.println("Stopping...");
//        System.out.println("Method: "+ joinPoint.getSignature());
//    }
//
//    @AfterThrowing("execution(* in.vamsi.*.*.*(..))")
//    public void afterThrowingLogic(JoinPoint joinPoint){
//        System.out.println("Stopping...");
//        System.out.println("Method: "+ joinPoint.getSignature());
//    }
}

