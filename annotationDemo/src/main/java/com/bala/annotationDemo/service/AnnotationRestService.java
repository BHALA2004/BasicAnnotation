package com.bala.annotationDemo.service;

import com.bala.annotationDemo.repo.AnnotationRestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 @Service is a type of @Component.
 Spring creates and manages its object (Bean).
 Used for business logic.@Service
 */

@Service
public class AnnotationRestService {

    /**
     * Autowired is used to inject the Repo bean in this service from Ioc Container
     * if not injected throws a Null Exception because its initialized not injected
     */
    @Autowired
    AnnotationRestRepo annotationRestRepo;

    public String getName3(){
        return annotationRestRepo.getName3();
    }

}
