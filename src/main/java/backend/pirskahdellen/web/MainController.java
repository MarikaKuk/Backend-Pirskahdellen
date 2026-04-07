package backend.pirskahdellen.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class MainController {

    @GetMapping(value = { "/home", "/", "/*" })
    public String getHomepage() {
        return "homepage";
    }

}
