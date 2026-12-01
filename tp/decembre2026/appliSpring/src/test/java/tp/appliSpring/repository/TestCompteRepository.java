package tp.appliSpring.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import tp.appliSpring.entity.CompteEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ActiveProfiles({"reinitdb"})
@SpringBootTest()
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@Slf4j
public class TestCompteRepository {

    private final CompteRepository compteRepository; //à tester

    @Test
    @Sql({"/import_comptes.sql"}) //import_comptes.sql dans src/test/resources
    public void test1(){
        //List<CompteEntity> comptes = compteRepository.findBySoldeBetween(100,600);
        List<CompteEntity> comptes = compteRepository.findBySoldeEntreMinMax(100,600);
        assertTrue(comptes.size()==4);
        log.debug("comptes (avec solde entre 100 et 600):="+comptes);
    }

}
