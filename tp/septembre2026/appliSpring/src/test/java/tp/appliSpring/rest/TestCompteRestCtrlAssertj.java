package tp.appliSpring.rest;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.security.oauth2.server.resource.autoconfigure.web.OAuth2ResourceServerWebSecurityAutoConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.mapper.MyMapper;
import tp.appliSpring.model.Compte;
import tp.appliSpring.service.ServiceCompte;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

//@ExtendWith(SpringExtension.class) //par defaut @WebMvcTest de Spring 7
@WebMvcTest(controllers = CompteRestCtrl.class,
                excludeAutoConfiguration  = {  OAuth2ResourceServerWebSecurityAutoConfiguration.class })
public class TestCompteRestCtrlAssertj {

    @Autowired
    private MockMvcTester mockMvcTester;

    @MockitoBean //anciennement @MockBean
    private ServiceCompte compteService; //not real implementation but mock to configure

    @MockitoBean //anciennement @MockBean
    private MyMapper myMapper;

    //@Autowired dont work on MyMapper because default @WebMvcTest component scan ignore MyMapper
    private MyMapper realMapper=MyMapper.INSTANCE;

    @Test //à lancer sans le profile withSecurity
    public void testComptesDuClient1WithMockOfCompteService(){
        //préparation du mock (qui sera utilisé en arrière plan du contrôleur rest à tester):
        List<CompteEntity> comptesEntities = new ArrayList<>();
        comptesEntities.add(new CompteEntity(1L,"compteA",40.0));
        comptesEntities.add(new CompteEntity(2L,"compteB",90.0));
        //System.out.println("comptesEntities="+comptesEntities);
        List<Compte> comptes = realMapper.compteEntityListToCompteList(comptesEntities);
        //System.out.println("comptes="+comptes);

        Mockito.when(compteService.findByClientNumero(1)).thenReturn(comptesEntities);
        Mockito.when(myMapper.compteEntityListToCompteList(Mockito.anyList())).thenReturn(comptes);

        MvcTestResult testResult = mockMvcTester.get()
                .uri("/rest/api-bank/v1/comptes?numClient=1").exchange();
        try {
            System.out.println("comptes?numClient=1 result" + testResult.getResponse().getContentAsString());
        } catch (UnsupportedEncodingException e) {
            System.err.println(e.getMessage());
        }

        assertThat(testResult)
                //.hasStatusOk();
                .hasStatus(HttpStatus.OK)
                .bodyJson()
                .isLenientlyEqualTo("""
                 [ {"numero":1,"label":"compteA","solde":40.0 },
                   {"numero":2,"label":"compteB","solde":90.0 }
                  ]
                """);

    }

    @Test //à lancer sans le profile withSecurity
    public void testPostCompte(){
        CompteEntity compteEntityToSave = new CompteEntity(null, "compte xyz",0.0);
        Mockito.when(myMapper.compteToCompteEntity(Mockito.any())).thenReturn(compteEntityToSave);
        CompteEntity savedCompteEntity = new CompteEntity(5L, "compte xyz",0.0);
        Mockito.when(compteService.saveOrUpdate(compteEntityToSave)).thenReturn(savedCompteEntity);
        Mockito.when(myMapper.compteEntityToCompte(savedCompteEntity)).thenReturn(new Compte(5L, "compte xyz",0.0));

        MvcTestResult  testResult =
                mockMvcTester.post().uri("/rest/api-bank/v1/comptes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                         { "label": "compte xyz", "solde": 0  }
                        """).exchange();
        try {
            System.out.println("post compte  result: " + testResult.getResponse().getContentAsString());
        } catch (UnsupportedEncodingException e) {
            System.err.println(e.getMessage());
        }

        assertThat(testResult)
                //.hasStatusOk();
                .hasStatus(HttpStatus.CREATED)
                .bodyJson()
                .isLenientlyEqualTo("""
                  {"numero":5,"label":"compte xyz","solde":0 }
                  """);
    }
}
