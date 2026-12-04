package tp.appliSpring.service;

import io.micrometer.observation.annotation.Observed;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.entity.OperationEntity;
import tp.appliSpring.exception.MyNotFoundException;
import tp.appliSpring.repository.CompteRepository;

import java.util.List;
import java.util.Optional;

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

    @Override
    @Transactional
    public List<OperationEntity> getOperationsDuCompte(long numCpt) {
        CompteEntity cpt= this.compteRepository.findById(numCpt).get();
        cpt.getOperations().size();//bidouille pour remonter tout de suite les operations (même en mode lazy)

        //CompteEntity cpt= compteRepository.findWithOperations(numCpt); //meilleur code (plus performant)
        return cpt.getOperations();
    }

    @Override
    @Observed(name="compte.searchById") ////.../actuator/metrics/compte.searchById
    public CompteEntity searchById(long num) throws MyNotFoundException {
        Optional<CompteEntity> optCpt = this.compteRepository.findById(num);
        if(optCpt.isEmpty()) throw new MyNotFoundException("CompteEntity not found for num="+num);
        return optCpt.get();
    }

    @Override
    public void removeById(long num) throws MyNotFoundException {
        if(!this.compteRepository.existsById(num))
            throw new MyNotFoundException("CompteEntity not found to delete for num="+num);
        this.compteRepository.deleteById(num);
    }

    @Override
    public void update(CompteEntity cptEntity) throws MyNotFoundException {
        if(!this.compteRepository.existsById(cptEntity.getNumero()))
            throw new MyNotFoundException("CompteEntity not found to update for num="+cptEntity.getNumero());
        this.compteRepository.save(cptEntity);
    }
}
