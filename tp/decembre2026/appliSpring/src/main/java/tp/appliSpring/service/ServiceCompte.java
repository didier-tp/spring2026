package tp.appliSpring.service;

import tp.appliSpring.entity.OperationEntity;

import java.util.List;

public interface ServiceCompte {
    //...
    void transfer(double montant, Long numCptDeb, Long numCptCred) throws RuntimeException;
    List<OperationEntity> getOperationsDuCompte(long numCpt);
}
