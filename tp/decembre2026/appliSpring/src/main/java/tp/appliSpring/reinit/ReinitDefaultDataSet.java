package tp.appliSpring.reinit;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import tp.appliSpring.entity.ClientEntity;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.entity.OperationEntity;
import tp.appliSpring.repository.ClientRepository;
import tp.appliSpring.repository.CompteRepository;
import tp.appliSpring.repository.OperationRepository;

import java.time.LocalDate;

@Component
@Profile("reinitdb")
@RequiredArgsConstructor
public class ReinitDefaultDataSet {
    private final CompteRepository compteRepository;
    private final OperationRepository operationRepository;

    private final ClientRepository clientRepository;

    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void reinitDefaultDataSetInEarlyDevMode(){

        ClientEntity c1 = clientRepository.save(new ClientEntity(null,"p1","n1","a1","p1.n1@xyz.com" ,
                passwordEncoder.encode("pwd1")));
        ClientEntity c2 = clientRepository.save(new ClientEntity(null,"p2","n2","a2","p2.n2@xyz.com" ,
                passwordEncoder.encode("pwd2")));

        CompteEntity cptXy = compteRepository.save(new CompteEntity(null,"compteXy",200.0));
        OperationEntity op1 = new OperationEntity(null,"achat 1",-12.0, LocalDate.of(2026,11,01));
        op1.setCompte(cptXy);    operationRepository.save(op1);
        OperationEntity op2 = new OperationEntity(null,"achat 2",-15.0, LocalDate.of(2026 , 11 , 15 ));
        op2.setCompte(cptXy);     operationRepository.save(op2);

        CompteEntity cptZz = compteRepository.save(new CompteEntity(null,"compteZz",300.0));
        OperationEntity op3 = new OperationEntity(null,"achat 3",-42.0, LocalDate.of(2026 , 11 , 8 ));
        op3.setCompte(cptZz); operationRepository.save(op3);
    }
}
