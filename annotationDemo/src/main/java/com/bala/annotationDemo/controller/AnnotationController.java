package com.bala.annotationDemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

///Controller annotation -> return anything as view
///request -> Controller -> return string with model -> view resolver -> render (fitting the model into view by thymleaf and given to client)
@Controller
public class AnnotationController {

    @RequestMapping(path = "/getName1",method = RequestMethod.GET)
    public Object getName(Model model){
        model.addAttribute("name","Bala");
        return "bala";
    }

}






