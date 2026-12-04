package tp.appliSpring.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tp.appliSpring.converter.MyMapper;
import tp.appliSpring.dto.Compte;
import tp.appliSpring.entity.CompteEntity;
import tp.appliSpring.repository.CompteRepository;
import tp.appliSpring.service.ServiceCompte;

import java.net.URI;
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

    //url : .../rest/api-bank/v1/comptes/1
    @DeleteMapping("/{numCompte}")
    @PreAuthorize("hasAuthority('SCOPE_resource.delete') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteCompteByNum(@PathVariable("numCompte") long numCompte){
        serviceCompte.removeById(numCompte);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
        //NO_CONTENT = 204 = OK mais sans message
        //exception handler may return NOT_FOUND (or INTERNAL_SERVER_ERROR)
        //via automatic try/catch
    }

    //appelé en mode POST
    //avec url = ...../rest/api-bank/v1/comptes
    //avec dans la partie "body" de la requête { "numero" : null , "label" : "…." , "solde" : 50.0 }
    @PreAuthorize("hasAuthority('SCOPE_resource.write') or hasRole('ADMIN') ")
    @PostMapping("")
    public ResponseEntity<?> postCompte(@Valid @RequestBody Compte obj) {
        CompteEntity cptEntity = myMapper.compteToCompteEntity(obj);
        CompteEntity savedObj = compteRepository.save(cptEntity);  //avec id auto_incrémenté
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedObj.getNumero()).toUri();
        return ResponseEntity.created(location).body(myMapper.compteEntityToCompte(savedObj));
        //return 201/CREATED with savedObj  AND with URI to find added obj

    }

    //à appeler en mode PUT
    //avec url = ...../rest/api-bank/v1/comptes/1
    //avec dans la partie "body" de la requête { "id" : 1 , "label" : "..." , "solde" : 120.0  }
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_resource.write')")
    public ResponseEntity<Compte> putCompte(@RequestBody Compte obj,
                                            @PathVariable("id") Long idToUpdate) {
        obj.setNumero(idToUpdate);
        CompteEntity cptEntity = myMapper.compteToCompteEntity(obj);
        serviceCompte.update(cptEntity);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        //204 : OK sans aucun message dans partie body
        //exception handler may return NOT_FOUND or INTERNAL_SERVER_ERROR
    }


}
