package tp.appliSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tp.appliSpring.entity.CompteEntity;

public interface CompteRepository extends JpaRepository<CompteEntity,Long> {
    //principales méthodes héritées: .findById() , .save() , ...

    /*
    Ajouter dans CompteRepository une méthode permettant de rechercher les comptes dont le solde est entre une valeur mini et une valeur maxi.
    On proposera deux versions de cette méthode :
    - une première respectant les convention de nommage des méthodes pour une requête automatique
    - une seconde codée avec @Query() et JpaQL
    */
}
