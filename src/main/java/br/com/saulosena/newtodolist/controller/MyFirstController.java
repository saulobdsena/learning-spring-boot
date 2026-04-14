package br.com.saulosena.newtodolist.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/firstRoute")
public class MyFirstController {

    /**
     * HTTP Methods
     * GET - Get information
     * POST - Post data
     * PUT - Change information
     * PATCH - Change specific information
     * DELETE - Delete data
     */

    // Class Method / Functionality of a class
    @GetMapping("/firstMethod")
    public String firstMensager(){
        return "It works!";
    }

}
