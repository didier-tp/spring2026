package tp.appliSpring.exemple;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor(onConstructor_ = @__(@Autowired))
public class CoordinateurAvecInjectionParConstructeur {
	
	private final MonAfficheur monAfficheur; //référence vers afficheur à injecter
	
	private final MonCalculateur monCalculateur;//référence vers calculateur à injecter


/*
	//version injectant par défaut les versions marquées vie @Primary
	@Autowired
	public CoordinateurAvecInjectionParConstructeur(
			MonAfficheur monAfficheur, 
			MonCalculateur monCalculateur) {
		super();
		this.monAfficheur = monAfficheur;
		this.monCalculateur = monCalculateur;
	}
	*/


	public CoordinateurAvecInjectionParConstructeur(){
		//constructeur inutile pour introduire de la zizanie
		monAfficheur=null; monCalculateur=null;
	}


	/*
	//version injectant des versions spécifiques
	public CoordinateurAvecInjectionParConstructeur(
			@Qualifier("monAfficheurV2") MonAfficheur monAfficheur,
			@Qualifier("monCalculateurDouble") MonCalculateur monCalculateur) {
		super();
		this.monAfficheur = monAfficheur;
		this.monCalculateur = monCalculateur;
	}
	*/


	public void calculerEtAfficher() {
		double x=4;
		double res =monCalculateur.calculer(x); //x*x ou bien 2*x ou bien ...
		monAfficheur.afficher("res="+res);// >> res=16 en v1 ou bien ** res=16
	}
}
