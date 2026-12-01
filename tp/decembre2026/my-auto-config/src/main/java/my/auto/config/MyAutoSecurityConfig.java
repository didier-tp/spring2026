package my.auto.config;

import my.auto.data.SecurityParam;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyAutoSecurityConfig {

    @Bean
    public SecurityParam securityParam(){
        return new SecurityParam("/public/p1;/public/p2");
    }
}
