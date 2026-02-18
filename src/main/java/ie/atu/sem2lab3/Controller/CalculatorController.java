package ie.atu.sem2lab3.Controller;

import ie.atu.sem2lab3.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalculatorController {
    private final CalculatorService CalculatorService;


    public CalculatorController(CalculatorService calculatorService) {
        this.CalculatorService = calculatorService;
    }

    @GetMapping("/add")
    public ResponseEntity<Integer> add(@RequestParam int a, @RequestParam int b){
        int result = CalculatorService.add(a, b);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam int a, @RequestParam int b){
        if(b==0){
            return ResponseEntity.badRequest().body("division by 0 is not possible");
        }
        int result = CalculatorService.divide(a, b);
        return ResponseEntity.ok(result);
    }
}
