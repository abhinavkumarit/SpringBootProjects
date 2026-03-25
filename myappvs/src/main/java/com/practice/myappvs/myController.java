package com.practice.myappvs;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class myController {
    @RequestMapping("/test")
    // @ResponseBody
    public String home(){
        return "home";
    }
}
