package tp.appliSpring.service.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import tp.appliSpring.entity.ClientEntity;
import tp.appliSpring.repository.ClientRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@Profile("withSecurity")
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final ClientRepository clientRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //on considère de l'email est la valeur du username
        ClientEntity clientEntity = clientRepository.findByEmail(username).get(0);
        if(clientEntity==null){
            throw new UsernameNotFoundException(username + " not found");
        }
        List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
        authorities.add(new SimpleGrantedAuthority("ROLE_CUSTOMER"));
        return new User(username,clientEntity.getPassword(),authorities);

    }
}
