package tp.appliSpring.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class MyExceptionAspect {

	@Pointcut("execution(* tp.appliSpring.exemple.*.*(..))")
	public void surPackageExemple() {}


	@AfterThrowing(pointcut = "surPackageExemple()", throwing = "ex" )
	public void logAfterThrowingAllMethodsAdvice(JoinPoint jp , Exception ex ) throws Throwable
	{
		//ou log.error(...)
		System.out.println("**** MyExceptionAspect - " + ex.getMessage() + " de type " + ex.getClass().getSimpleName() +  " in " +jp.getSignature().toLongString());
	}

	
}
