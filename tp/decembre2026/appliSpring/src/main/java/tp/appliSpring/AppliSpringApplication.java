package tp.appliSpring;

import lombok.extern.slf4j.Slf4j;
import my.auto.config.MyAutoSecurityConfig;
import my.auto.data.SecurityParam;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Slf4j
// @Import(value = MyAutoSecurityConfig.class) automatique si auto config démarrée automatiquement
public class AppliSpringApplication {

	/*
	//redefinition possible de la configuration automatique d'un bean
	@Bean(name="securityParam")
	SecurityParam securityParam(){
		return new SecurityParam("/public/p3");
	}
	 */

	public static void main(String[] args) {

		ConfigurableApplicationContext springContext =
				SpringApplication.run(AppliSpringApplication.class, args);
		log.info("http://localhost:8080/appliSpring");

		SecurityParam securityParam = springContext.getBean(SecurityParam.class);
		log.info("whitelist = " + securityParam.getWhiteList());


	}

}
