package tp.appliSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tp.appliSpring.entity.OperationEntity;

import java.time.LocalDate;
import java.util.List;


public interface OperationRepository extends JpaRepository<OperationEntity,Long> {
    //principales méthodes héritées: .findById() , .save() , ...

    List<OperationEntity> findByCompteNumeroAndDateOpBetween(long numCompte, LocalDate dateMini, LocalDate dateMaxi);
}

