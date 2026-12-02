package tp.appliSpring.service;

import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.entity.OperationEntity;
import tp.appliSpring.exception.MyNotFoundException;

import java.util.List;

public interface ServiceCompte {
    //...
    void transfer(double montant, Long numCptDeb, Long numCptCred) throws RuntimeException;
    List<OperationEntity> getOperationsDuCompte(long numCpt);
    CompteEntity searchById(long num) throws MyNotFoundException;
    void removeById(long num) throws MyNotFoundException;
    void update(CompteEntity cptEntity) throws MyNotFoundException;

}
