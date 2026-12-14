package it.unisalento.ingsoftware.ciao_mondo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/")
public class GreetingsController {

    @GetMapping
    public ModelAndView greetings() { //Passare valori alla view
        String greetingsMessage = getGreetingsByTime(LocalTime.now()) + " Mondo!";
        return new ModelAndView("hello-world"). //Method chaining
                addObject("message", greetingsMessage);
    }

    @GetMapping(params = "to")
    public ModelAndView userGreetings(@RequestParam("to") String toUser,
                                      @RequestHeader("User-Agent") String userAgent) {
        String greetingMessage = String.format("%s %s",
                getGreetingsByTime(LocalTime.now()),
                toUser);
        return new ModelAndView("hello-user").
                addObject("message", greetingMessage).
                addObject("userAgent", userAgent);
    }

    @ModelAttribute("from")
    public String name() {
        return "Luca";
    }

    private static String getGreetingsByTime(LocalTime now) {
        String greetings;
        if (now.isBefore(LocalTime.NOON)) {
            greetings = "Buongiorno";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            greetings = "Buon pomeriggio";
        } else {
            greetings = "Buonasera";
        }
        DateTimeFormatter myFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        greetings = "Sono le ore " + now.format(myFormatter) + " " + greetings;
        return greetings;
    }

    @GetMapping(params = "req-param")
    public String greetingsWithParam() {
        return "hello-world-params";
    }

    @GetMapping(headers = "req-header=hValue")
    public String greetingsWithHeader() {
        return "hello-world-headers";
    }
}
