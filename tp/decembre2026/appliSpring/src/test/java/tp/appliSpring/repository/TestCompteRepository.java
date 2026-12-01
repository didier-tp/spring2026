package tp.appliSpring.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import tp.appliSpring.criteria.SearchCriteria;
import tp.appliSpring.dto.CompteEssentiel;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.entity.OperationEntity;
import tp.appliSpring.specification.CompteEntitySpecification;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ActiveProfiles({"reinitdb"})
@SpringBootTest()
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@Slf4j
public class TestCompteRepository {

    private final CompteRepository compteRepository; //à tester
    private final OperationRepository operationRepository;

    @Test
    @Sql({"/import_comptes.sql"}) //import_comptes.sql dans src/test/resources
    public void test1(){
        //List<CompteEntity> comptes = compteRepository.findBySoldeBetween(100,600);
        List<CompteEntity> comptes = compteRepository.findBySoldeEntreMinMax(100,600);
        assertTrue(comptes.size()==4);
        log.debug("comptes (avec solde entre 100 et 600):="+comptes);

        List<CompteEssentiel> comptesEssentiels = compteRepository.findComptesEssentielsBySoldeEntreMinMax(100,600);
        assertTrue(comptesEssentiels.size()==4);
        log.debug("comptesEssentiels (avec solde entre 100 et 600):="+comptesEssentiels);
    }

    @Test
    public void testCompteWithOperations(){
        //1 on insere comptes et quelques operations:
        CompteEntity cptXy = compteRepository.save(new CompteEntity(null,"compteXy",200.0));
        OperationEntity op1 = new OperationEntity(null,"achat 1",-12.0, LocalDate.of(2026,11,01));
        op1.setCompte(cptXy);    operationRepository.save(op1);
        OperationEntity op2 = new OperationEntity(null,"achat 2",-15.0, LocalDate.of(2026 , 11 , 15 ));
        op2.setCompte(cptXy);     operationRepository.save(op2);

        CompteEntity cptZz = compteRepository.save(new CompteEntity(null,"compteZz",300.0));
        OperationEntity op3 = new OperationEntity(null,"achat 3",-42.0, LocalDate.of(2026 , 11 , 8 ));
        op3.setCompte(cptZz); operationRepository.save(op3);

        //2 on recherche un des comptes avec ses operations
        //CompteEntity cptxyRelu = compteRepository.findWithOperations(cptXy.getNumero());
        CompteEntity cptxyRelu = compteRepository.findByNumero(cptXy.getNumero());
        log.debug("cptXyRelu"+cptxyRelu);
        log.debug("operations de cptXyRelu:" + cptxyRelu.getOperations());
        assertTrue(cptxyRelu.getOperations().size()==2);

        List<OperationEntity> operationsDuCompteXyEntre1erJanvierEt12Nov = operationRepository.findByCompteNumeroAndDateOpBetween(
                cptXy.getNumero(),
                LocalDate.of(2026,1,01) ,
                LocalDate.of(2026,11,12));
        log.debug("operationsDuCompteXyEntre1erJanvierEt12Nov:" + operationsDuCompteXyEntre1erJanvierEt12Nov);
        assertTrue(operationsDuCompteXyEntre1erJanvierEt12Nov.size()==1);

    }

    @Test
    @Sql({"/import_comptes.sql"})
    public void testComptesAvecSoldeMiniAndxxxWithSpecification(){

        CompteEntitySpecification specSoldeMini =
                new CompteEntitySpecification(new SearchCriteria("solde", ">", "99"));

        CompteEntitySpecification specLabelComportantA =
                new CompteEntitySpecification(new SearchCriteria("label", "~", "A"));

        List<CompteEntity> compteAvecSoldeSuperieurA99EtComportantA = this.compteRepository.findAll(
                Specification.where(specSoldeMini).and(specLabelComportantA));
        assertTrue(compteAvecSoldeSuperieurA99EtComportantA.size()>=2);
        log.debug("compteAvecSoldeSuperieurA99EtComportantA=" + compteAvecSoldeSuperieurA99EtComportantA);

    }

}
