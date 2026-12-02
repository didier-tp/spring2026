package tp.appliSpring.service;

public interface ServiceCompte {
    //...
    void transfer(double montant, Long numCptDeb, Long numCptCred) throws RuntimeException;
}
