package tp.appliSpring.web;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/site/basic")
@SessionAttributes( value={"x"} )
public class BasicController {

    @ModelAttribute("x")
    public Double xInModel(){
        return 0.0;  // valeur par défaut au tout début
    }

    @RequestMapping("/endSession")
    public String endSession(Model model, HttpSession session, SessionStatus sessionStatus) {
    /* if(model.containsAttribute("customer"))
        model.asMap().remove("customer"); */
        session.invalidate();
        sessionStatus.setComplete();
        return "welcome";
    }

    // Login form
    @RequestMapping("/login")
    public String login() {
        return "login";
    }

    // Login form with error
    @RequestMapping("/login-error")
    public String loginError(Model model) {
        model.addAttribute("loginError", true);
        return "login";
    }

    @RequestMapping("/toWelcome")
    public String helloWorld(Model model) {
        model.addAttribute("message", LocalDateTime.now().toString());
        return "welcome";  //welcome.jsp ou welcome.html selon type de vue
    }

    @RequestMapping("/calculRacine")
    public String calculRacine(Model model , @RequestParam(name="px",required = false) Double px) {
        if(px!=null) {
            model.addAttribute("x", px); //on remplace la valeur par défaut par la valeur saisie
        } else {
            px = (Double) model.getAttribute("x");
        }
        Double y = Math.sqrt(px);
        model.addAttribute("y", y);
        return "racine";
    }
}
