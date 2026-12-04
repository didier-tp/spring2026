package tp.appliSpring.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import tp.appliSpring.entity.ClientEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ActiveProfiles({"reinitdb"})
@SpringBootTest()
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@Slf4j
public class TestClientRepository {

    private final ClientRepository clientRepository;

    private final PasswordEncoder passwordEncoder;

    @Test
    public void test1(){
        //Long numero, String prenom, String nom, String adresse, String email, String password
        ClientEntity c1 = clientRepository.save(new ClientEntity(null,"p1","n1","a1","p1.n1@xyz.com" ,
                                                passwordEncoder.encode("pwd1")));
        ClientEntity c2 = clientRepository.save(new ClientEntity(null,"p2","n2","a2","p2.n2@xyz.com" ,
                passwordEncoder.encode("pwd2")));

        ClientEntity cRelu = clientRepository.findByEmail("p1.n1@xyz.com").get(0);
        log.debug("cRelu="+cRelu + " avec password crypté : " + cRelu.getPassword());
        assertEquals("p1.n1@xyz.com",cRelu.getEmail());
    }
}
