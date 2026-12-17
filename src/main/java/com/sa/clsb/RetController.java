package com.sa.clsb;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RetController {

    private RetvalsRepository rr;

    public RetController(RetvalsRepository r) {

        this.rr = r;

    }

    @GetMapping("/retrval")
    public String retrval() {

        String jj = "1";

        Retvals rra = rr.findById(1).get();

        jj = rra.getValsent() + " " + rra.getSname();

        return jj;

    }
    
    

    
    

}