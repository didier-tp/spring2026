package tp.appliSpring.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import tp.appliSpring.repository.CompteRepository;
import tp.appliSpring.service.ServiceCompte;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/site/bank")
@RequiredArgsConstructor
public class BankController {

    private final CompteRepository compteRepository;
    private final ServiceCompte serviceCompte;

    @ModelAttribute("virementForm")
    public VirementForm virementFormInModel(){
        return new VirementForm();  // valeur par défaut au tout début
    }

    @RequestMapping("/toVirement")
    public String toVirement(Model model){
        //...
        return "virement"; //virement.html
    }

    @RequestMapping("/doVirement")
    public String doVirement(Model model,
                             @ModelAttribute("virementForm") @Valid VirementForm virementForm,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("message" , "erreur de saisie:" + bindingResult.toString());
            return "virement"; //pour redemander une meilleur saisie des params du virement
        }
        serviceCompte.transfer(virementForm.getMontant(),virementForm.getNumCptDeb(),virementForm.getNumCptCred());
        model.addAttribute("listeComptes", compteRepository.findAll());
        model.addAttribute("message" , "virement effecté");
        return "comptes";  //comptes.html
    }


    @RequestMapping("/toListeComptes")
    public String toListeCompte(Model model) {
        model.addAttribute("listeComptes", compteRepository.findAll());
        return "comptes";  //comptes.html
    }

}
