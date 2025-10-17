package com.klef.dev.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("adminapi")
public class BackendController {
	@GetMapping("/")
        public String home()
        {
        	return "Admin Service Project Home"; 
        }
	@GetMapping("/root")
    public String root()
    {
    	return "Admin Root is running"; 
    }
	@GetMapping("/test")
    public String test()
    {
    	return "Test is running!...."; 
    }
	@GetMapping("/demo")
    public String demo()
    {
    	return "Demo service is running"; 
    }
}