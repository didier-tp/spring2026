package tp.appliSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tp.appliSpring.entity.ClientEntity;

import java.util.List;

public interface ClientRepository extends JpaRepository<ClientEntity,Long> {
    List<ClientEntity> findByEmail(String email);
}
