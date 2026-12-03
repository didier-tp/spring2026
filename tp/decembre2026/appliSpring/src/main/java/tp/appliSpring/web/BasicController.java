package tp.appliSpring.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/site/basic")
@SessionAttributes( value={"x"} )
public class BasicController {

    @ModelAttribute("x")
    public Double xInModel(){
        return 0.0;  // valeur par défaut au tout début
    }

    @RequestMapping("/toWelcome")
    public String helloWorld(Model model) {
        model.addAttribute("message", LocalDateTime.now().toString());
        return "welcome";  //welcome.jsp ou welcome.html selon type de vue
    }

    @RequestMapping("/calculRacine")
    public String calculRacine(Model model , @RequestParam(name="x",required = false) Double x) {
        if(x!=null) {
            model.addAttribute("x", x); //on remplace la valeur par défaut par la valeur saisie
        } else {
            x = (Double) model.getAttribute("x");
        }
        Double y = Math.sqrt(x);
        model.addAttribute("y", y);
        return "racine";
    }
}
