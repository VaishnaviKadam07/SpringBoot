package com.marvellous.route;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


public class web
{
    @GetMapping("web")
    public String webDisplay()
    {
        return "Inside web";
    }
}
