package tp.appliSpring.exemple;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Coordinateur {
	

	@Autowired @Qualifier("monAfficheurV2")
	private MonAfficheur monAfficheur=null; //référence vers afficheur à injecter

	/*
    si pas de @qualifier , éventuel conflit entre V1 et V2:
	No qualifying bean of type 'tp.appliSpring.exemple.MonAfficheur' available:
       expected single matching bean but found 2: monAfficheurV1,monAfficheurV2
	 */
	@Autowired @Qualifier("monCalculateurDouble")
	private MonCalculateur monCalculateur=null;//référence vers calculateur à injecter
	
	public Coordinateur(){
		System.out.println("dans Coordinateur() , monAfficheur="+monAfficheur);
		System.out.println("dans Coordinateur() , monCalculateur="+monCalculateur);
	}

	public void calculerEtAfficher() {
		double x=4;
		double res =monCalculateur.calculer(x); //x*x ou bien 2*x ou bien ...
		monAfficheur.afficher("res="+res);// >> res=16 en v1 ou bien ** res=16
	}

	@PostConstruct
	public void initialiser(){
		System.out.println("dans initialiser() avec @PostConstruct , monAfficheur="+monAfficheur);
		System.out.println("dans initialiser() avec @PostConstruct , monCalculateur="+monCalculateur);
	}
}
