package tp.appliSpring.repository;

import io.micrometer.observation.annotation.Observed;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tp.appliSpring.dto.CompteEssentiel;
import tp.appliSpring.entity.CompteEntity;

import java.util.List;

public interface CompteRepository extends JpaRepository<CompteEntity,Long> , JpaSpecificationExecutor<CompteEntity> {
    //principales méthodes héritées: .findById() , .save() , ...


    //version avec convention de nom de méthode et requête SQL généré/dérivée automatiquement
    @Observed(name = "compteRepository.findBySoldeBetween") //actuator/metrics/compteRepository.findBySoldeBetween
    List<CompteEntity> findBySoldeBetween(double soldeMini, double soldeMaxi);


    //version avec nom de méthode quelconque et requete JPQL spécifique
    @Query("SELECT c FROM CompteEntity c WHERE c.solde >= :soldeMini AND c.solde <= :soldeMaxi")
    List<CompteEntity> findBySoldeEntreMinMax(double soldeMini, double soldeMaxi);

    @Query("SELECT new tp.appliSpring.dto.CompteEssentiel(c.label,c.solde)  FROM CompteEntity c WHERE c.solde >= :soldeMini AND c.solde <= :soldeMaxi")
    List<CompteEssentiel> findComptesEssentielsBySoldeEntreMinMax(double soldeMini, double soldeMaxi);

    //requete associée : @NamedQuery de nom CompteEntity.findWithOperations placé dans classe CompteEntity
    CompteEntity findWithOperations(long numCompte);

    @EntityGraph("entity-graph-compte-operations")
    CompteEntity findByNumero(long numCompte);
}
