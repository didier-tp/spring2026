package my.auto.config;

import my.auto.data.SecurityParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
//dans un contexte springBoot , le fichier application.properties (ou bien un des dérivés/profiles)
//sera automatiquement analysé
public class MyAutoSecurityConfig {

    @Value("${my.auto.config.security-param.white-list:/public/p1}")
    String defaultWhiteList;

    @ConditionalOnMissingBean(name="securityParam")
    @Bean  //par défaut @Bean(name="securityParam")
    public SecurityParam securityParam(){
        //return new SecurityParam("/public/p1;/public/p2");
        return new SecurityParam(defaultWhiteList);
    }
}
