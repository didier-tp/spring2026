package tp.appliSpring.conf;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class MyHealthIndicator implements HealthIndicator {
    long checkSomething(){
        return 1;
    }
    @Override
    public Health health() {
        int nbProcessors = Runtime.getRuntime().availableProcessors();
        if (nbProcessors <= 0) {
            return Health.down().withDetail("Something Result", nbProcessors).build();
        }
        return Health.up().withDetail("nbProcessor", nbProcessors)
                .withDetail("isYyyOk", true).build();
    }
}