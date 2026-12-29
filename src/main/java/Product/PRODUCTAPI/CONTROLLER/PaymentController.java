package Product.PRODUCTAPI.CONTROLLER;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class PaymentController {

    @PostMapping("/pay")
    public String pay(@RequestParam double amount) {
        return "Payment Success ₹"+amount;
    }




}
