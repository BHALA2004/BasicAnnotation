package com.bala.annotationDemo.repo;

import org.springframework.stereotype.Repository;

/**
 * Repository Same as Component
 * Used for DB operations and interacts with Entity
 */
@Repository
public class AnnotationRestRepo {

    public String getName3(){
        return "Bala Name 3";
    }

}
