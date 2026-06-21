package com.bala.annotationDemo.controller;

import com.bala.annotationDemo.service.AnnotationRestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


/** @RestController = @Controller + @ResponseBody

 Request
   ↓
 DispatcherServlet
   ↓
 Controller
   ↓
 return "bala"
   ↓
 Http Message Converter
   ↓
 Response Body = "bala"
   ↓
 Tomcat sends response to Client

 No View Resolver
 No Thymeleaf Rendering
 Model data is ignored because no View is rendered



@ResponseBody or @RestController bypasses View Rendering.
The return value is written directly to the HTTP Response Body.

 */

@RestController
public class AnnotationRestController {

    @Autowired
    AnnotationRestService annotationRestService;

    @RequestMapping(path = "/getName3", method = RequestMethod.GET)
    public Object getName(Model model) {
        return annotationRestService.getName3();
    }

}

