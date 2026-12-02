package tp.appliSpring.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tp.appliSpring.converter.MyMapper;
import tp.appliSpring.dto.Compte;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.repository.CompteRepository;
import tp.appliSpring.service.ServiceCompte;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value="/rest/bank-api/v1/comptes" /* , headers="Accept=application/json" */ )
@RequiredArgsConstructor
public class CompteRestCtrl {

    private final CompteRepository compteRepository;
    private final ServiceCompte serviceCompte;
    private final MyMapper myMapper;

    /*
    @GetMapping("/{num}")
    public Compte getCompteByNum(@PathVariable("num") Long num){
        //CompteEntity cptEntity = compteRepository.findById(num).get();
        CompteEntity cptEntity = serviceCompte.searchById(num);
        return myMapper.compteEntityToCompte(cptEntity);
    }*/

    @GetMapping("/{num}")
    public ResponseEntity<Compte> getCompteByNum(@PathVariable("num") Long num) {
        Optional<Compte> optCptEntity = compteRepository.findById(num).map(myMapper::compteEntityToCompte);
        return ResponseEntity.of(optCptEntity);
    }

    //RECHERCHE MULTIPLE :
    //URL de déclenchement: webappXy/rest/bank-api/v1/comptes
                     // ou webappXy/rest/bank-api/v1/comptes?soldeMini=1
    @GetMapping()
    public List<Compte> getComptesByCriteria(
            @RequestParam(value="soldeMini",required=false) Double soldeMini) {
        if(soldeMini==null)
            return myMapper.compteEntityListToCompteList(compteRepository.findAll());
        else
            return myMapper.compteEntityListToCompteList(compteRepository.findBySoldeBetween(soldeMini , Double.MAX_VALUE));
    }


}
