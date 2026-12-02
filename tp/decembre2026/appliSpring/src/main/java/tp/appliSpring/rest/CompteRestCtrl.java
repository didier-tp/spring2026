package tp.appliSpring.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tp.appliSpring.converter.MyMapper;
import tp.appliSpring.dto.Compte;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.repository.CompteRepository;

import java.util.List;

@RestController
@RequestMapping(value="/rest/bank-api/v1/comptes" /* , headers="Accept=application/json" */ )
@RequiredArgsConstructor
public class CompteRestCtrl {

    private final CompteRepository compteRepository;
    private final MyMapper myMapper;

    @GetMapping("/{num}")
    //public ResponseEntity<Compte> getCompteByNum(@PathVariable("num") Long num){
    public Compte getCompteByNum(@PathVariable("num") Long num){
        CompteEntity cptEntity = compteRepository.findById(num).get();
        return myMapper.compteEntityToCompte(cptEntity);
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
