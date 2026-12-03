package tp.appliSpring.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/site/basic")
public class BasicController {

    @RequestMapping("/toWelcome")
    public String helloWorld(Model model) {
        model.addAttribute("message", LocalDateTime.now().toString());
        return "welcome";  //welcome.jsp ou welcome.html selon type de vue
    }
}
