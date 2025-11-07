package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {

    int balance = 10000;

    @GetMapping("/balance")
    public String getBalance(){
        return "10000";
    }

    @PostMapping("/add")
    public int updateBalance(@RequestParam String AccountNumber,@RequestParam int num){
        return balance +num;
    }

    @GetMapping("/contact")
    private String contactUs(){
        return "You can contact us at 123-456-7890.";
    }

}
