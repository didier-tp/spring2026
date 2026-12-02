package tp.appliSpring.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.entity.OperationEntity;
import tp.appliSpring.repository.CompteRepository;
import tp.appliSpring.repository.OperationRepository;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ActiveProfiles({"reinitdb"})
@SpringBootTest()
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@Slf4j
public class TestServiceCompte {

    private final ServiceCompte serviceCompte; //à tester
    private final CompteRepository compteRepository; //pour aider à tester rapidement en tp
    private final OperationRepository operationRepository; //pour aider à tester rapidement en tp

    @Test
    public void testVirement() {
        CompteEntity cptA = compteRepository.save(new CompteEntity(null,"compteA",200.0));
        CompteEntity cptB = compteRepository.save(new CompteEntity(null,"compteB",60.0));
        double sA = cptA.getSolde(); double sB=cptB.getSolde();
        log.debug("avant bon virement, cptA="+sA + "cptB=" + sB);
        serviceCompte.transfer(50,cptA.getNumero(),cptB.getNumero());
        CompteEntity cptAReluApres = compteRepository.findById(cptA.getNumero()).get();
        CompteEntity cptBReluApres = compteRepository.findById(cptB.getNumero()).get();
        double sAapres = cptAReluApres.getSolde(); double sBapres=cptBReluApres.getSolde();
        log.debug("apres bon virement, cptA="+sAapres + "cptB=" + sBapres);
        //verifier -50 et +50 sur les différences de soldes sur A et B :
        Assertions.assertEquals(sA - 50, sAapres,0.000001);
        Assertions.assertEquals(sB + 50, sBapres,0.000001);
    }

    @Test
    public void testMauvaisVirement() {
        CompteEntity cptA = compteRepository.save(new CompteEntity(null,"compteA",200.0));
        CompteEntity cptB = compteRepository.save(new CompteEntity(null,"compteB",60.0));
        double sA = cptA.getSolde(); double sB=cptB.getSolde();
        log.debug("avant mauvais virement, cptA="+sA + "cptB=" + sB);
        try {
            serviceCompte.transfer(50,cptA.getNumero(),-1L);
        } catch (RuntimeException e) {
            log.info("execption normalement attendue" + e.getMessage());
        }
        CompteEntity cptAReluApres = compteRepository.findById(cptA.getNumero()).get();
        CompteEntity cptBReluApres = compteRepository.findById(cptB.getNumero()).get();
        double sAapres = cptAReluApres.getSolde(); double sBapres=cptBReluApres.getSolde();
        log.debug("apres mauvais virement, cptA="+sAapres + "cptB=" + sBapres);
        //verifier -0 et +0 sur les différences de soldes sur A et B (rollback expected):
        Assertions.assertEquals(sA , sAapres,0.000001);
        Assertions.assertEquals(sB , sBapres,0.000001);
    }


    @Test
    public void testOperationsDuCompte(){
        CompteEntity cptXy = compteRepository.save(new CompteEntity(null,"compteXy",200.0));
        OperationEntity op1 = new OperationEntity(null,"achat 1",-12.0, LocalDate.of(2026,11,01));
        op1.setCompte(cptXy);    operationRepository.save(op1);
        OperationEntity op2 = new OperationEntity(null,"achat 2",-15.0, LocalDate.of(2026 , 11 , 15 ));
        op2.setCompte(cptXy);     operationRepository.save(op2);

        CompteEntity cptZz = compteRepository.save(new CompteEntity(null,"compteZz",300.0));
        OperationEntity op3 = new OperationEntity(null,"achat 3",-42.0, LocalDate.of(2026 , 11 , 8 ));
        op3.setCompte(cptZz); operationRepository.save(op3);

        List<OperationEntity> operations = serviceCompte.getOperationsDuCompte(cptXy.getNumero());
        log.debug("operations du compte :" + operations);
        assertTrue(operations.size()==2);
    }
}
