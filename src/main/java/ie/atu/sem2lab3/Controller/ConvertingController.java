package ie.atu.sem2lab3.Controller;

import ie.atu.sem2lab3.service.ConvertingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conv")
public class ConvertingController {
    private final ConvertingService ConvertingService;

    public ConvertingController(ConvertingService convertingService) {
        this.ConvertingService = convertingService;
    }

    @GetMapping("/zloty")
    public ResponseEntity<?> zloty(@RequestParam double priceEuro){
        double conversion = ConvertingService.zloty(priceEuro);
        return ResponseEntity.ok().body(conversion + "zł");
    }

    @GetMapping("/pound")
    public ResponseEntity<?> pound(@RequestParam double priceEuro){
        double conversion = ConvertingService.pound(priceEuro);
        return ResponseEntity.ok().body(conversion + "£");
    }
}
