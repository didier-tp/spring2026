package tp.appliSpring.exemple;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ExempleApp {
	public static void main(String[] args) {
		System.setProperty("spring.profiles.default","perf");//avec @Profile("perf") placé près de @Aspect
		
		ApplicationContext contextSpring = new AnnotationConfigApplicationContext(ExempleConfig.class);
		//contextSpring représente un ensemble de composants pris en charge par spring
		//et qui est initialisé selon une ou plusieurs classes de configuration.
		
		//MonCalculateur monCalculateur = contextSpring.getBean(MonCalculateur.class);
		//MonCalculateur monCalculateur= (MonCalculateur) contextSpring.getBean("monCalculateurCarre");
		MonCalculateur monCalculateur=  contextSpring.getBean("monCalculateurCarre",MonCalculateur.class);
		System.out.println("resCalcul="+monCalculateur.calculer(4));//4*4=16.0 ou autre

		System.out.println("type exact du composant de nom 'monCalculateurCarre' avec @EnableAspectJAutoProxy ="
				+contextSpring.getBean("monCalculateurCarre").getClass().getSimpleName());
        /*
		MonCalculateurCarre mcc = contextSpring.getBean(MonCalculateurCarre.class);
		System.out.println("resCalculAuCarre="+mcc.calculer(4));//4*4=16.0
        */

        try {
            MonCalculateur monCalculateurRacineCarree=  contextSpring.getBean("monCalculateurRacineCarre",MonCalculateur.class);
            double x=-16;
            double y = monCalculateurRacineCarree.calculer(x);
            System.out.println("la racineCarre de x="+x + " vaut " + y );
        } catch (Exception e) {
			System.err.println("erreur attendue : " + e.getMessage());
        }

        Coordinateur coordinateurPrisEnChargeParSpring = contextSpring.getBean(Coordinateur.class);
		coordinateurPrisEnChargeParSpring.calculerEtAfficher();

		CoordinateurAvecInjectionParConstructeur coordinateurPrisEnChargeParSpringAvecInjectionConstructeur =
				  contextSpring.getBean(CoordinateurAvecInjectionParConstructeur.class);
		coordinateurPrisEnChargeParSpringAvecInjectionConstructeur.calculerEtAfficher();
		
		((AnnotationConfigApplicationContext) contextSpring).close();
	}
}
