package com.bala.annotationDemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


/// @Controller + @ResponseBody -> Return value becomes HTTP Response Body.
/// No View Resolver, No Thymeleaf, Model is ignored.
@Controller
public class AnnotationControllerWithResponseBody {

    @RequestMapping(path = "/getName2", method = RequestMethod.GET)
    @ResponseBody
    public Object getName(Model model) {
        model.addAttribute("name", "Bala");
        return "bala";
    }


}
