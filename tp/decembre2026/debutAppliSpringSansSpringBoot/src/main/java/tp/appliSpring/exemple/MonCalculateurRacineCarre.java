package tp.appliSpring.exemple;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import tp.appliSpring.annotation.LogExecutionTime;

@Component
public class MonCalculateurRacineCarre implements MonCalculateur {

	@Override
	@LogExecutionTime
	public double calculer(double x) {
		if(x<0) throw new IllegalArgumentException ("x="+x+" négatif invalide pour calcul de racine carree");
		return Math.sqrt(x);
	}

}
