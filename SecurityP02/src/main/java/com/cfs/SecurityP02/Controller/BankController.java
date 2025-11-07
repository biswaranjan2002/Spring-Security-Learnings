package com.cfs.SecurityP02.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {

    @GetMapping("/contactUs")
    public String contactUs() {
        return "Contact us at: 943589523574";
    }

    @GetMapping("/transfer")
    public String transfer(){
        return "Your money transfered successfully";
    }

    @GetMapping("/admin")
    public String admin(){
        return "Welcome Admin";
    }

    @GetMapping("/about")
    public String about(){
        return "This is a banking application.";
    }

}
