package tp.appliSpring.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.repository.CompteRepository;

@Service
@RequiredArgsConstructor
//@Transactional
public class ServiceCompteImpl implements ServiceCompte{

    private final CompteRepository compteRepository;

    @Override
    @Transactional
    public void transfer(double montant, Long numCptDeb, Long numCptCred) throws RuntimeException {
        try {
// transaction globale initialisée dès le début de l'exécution de transferer
            CompteEntity cptDeb = this.compteRepository.findById(numCptDeb).get();
//le dao exécute son code dans la grande transaction
//commencée par le service sans la fermer et l'objet cptDeb remonte à l'état persistant
            cptDeb.setSolde(cptDeb.getSolde() - montant);
            this.compteRepository.save(cptDeb); //facultatif si @Transactional
//idem pour compte à créditer
            CompteEntity cptCred= this.compteRepository.findById(numCptCred).get();
            cptCred.setSolde(cptCred.getSolde() + montant);
            this.compteRepository.save(cptCred) ; //facultatif si @Transactional
//en fin de transaction réussie (sans exception) , toutes les modification effectuées
//sur les objets à l'état persistant seront répercutées en base (.save() automatiques)
        } catch (Exception e) {
            throw new RuntimeException("echec virement",e);
//le rollback se fait de façon fiable car BankException hérite de RuntimeException
        }
    }
}
