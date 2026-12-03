package tp.appliSpring.rest;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;
import tp.appliSpring.converter.MyMapper;
import tp.appliSpring.dto.Compte;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.repository.CompteRepository;
import tp.appliSpring.service.ServiceCompte;

import java.io.UnsupportedEncodingException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;


@WebMvcTest(controllers = CompteRestCtrl.class /*,
        excludeAutoConfiguration = { OAuth2ResourceServerWebSecurityAutoConfiguration.class }*/)
public class TestCompteRestCtrl {
    @Autowired
    private MockMvcTester mockMvcTester;

    @MockitoBean
    private ServiceCompte serviceCompte;

    @MockitoBean //anciennement @MockBean
    private CompteRepository compteRepository; //not real implementation but mock to configure

    @MockitoBean //anciennement @MockBean
    private MyMapper myMapper;

    @Test
    public void testCompteByNum(){
//préparation du mock (qui sera utilisé en arrière plan du contrôleur rest à tester):
        CompteEntity compteEntity = new CompteEntity(1L,"compteA",40.0);
        Compte compte = new Compte(1L,"compteA",40.0);
        Optional<CompteEntity> compteEntityOptional = Optional.of(compteEntity);
//System.out.println("comptes="+comptes);
        Mockito.when(compteRepository.findById(1L)).thenReturn(compteEntityOptional);
        Mockito.when(myMapper.compteEntityToCompte(compteEntity)).thenReturn(compte);

        MvcTestResult testResult = mockMvcTester.get()
                .uri("/rest/bank-api/v1/comptes/1").exchange();
        try {
            System.out.println("comptes/1 result" + testResult.getResponse().getContentAsString());
        } catch (UnsupportedEncodingException e) {
            System.err.println(e.getMessage());
        }
        assertThat(testResult)
            //.hasStatusOk();
                .hasStatus(HttpStatus.OK)
                .bodyJson()
                .isLenientlyEqualTo("""
            {"numero":1,"label":"compteA","solde":40.0 }
        """);
    }

}
