package org.dev.microservices.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController("/myservice")
public class MyController {
    
    @GetMapping("/car")
    public ResponseEntity<List<String>> getCarName(@RequestParam("name") String name){
        List<String> movieList = new ArrayList<>();
        movieList.add("Jaguar");
        movieList.add("Range Rover");
        movieList.add("Mercedes Benz");
        movieList.add("BMW");
        movieList.add("Audi");
        movieList.add("Lamborghini");
        movieList.add("Ferrari");

        return new ResponseEntity<>(movieList, HttpStatus.OK);
    }
}
