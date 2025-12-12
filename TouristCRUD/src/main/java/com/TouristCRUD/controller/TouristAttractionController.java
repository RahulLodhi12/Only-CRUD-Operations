package com.TouristCRUD.controller;



import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TouristCRUD.model.TouristAttraction;
import com.TouristCRUD.service.TouristAttractionService;


    //TODO: Add the required annotations to make use of TouristAttractionController
@RestController
@RequestMapping("/tourist")
public class TouristAttractionController {

	@Autowired
    private TouristAttractionService service;


    @PostMapping("/add")
    public ResponseEntity<Object> postData(@RequestBody TouristAttraction touristAttraction)
    {
        return service.postData(touristAttraction);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> getData()
    {
        return service.getData();
    }

    @GetMapping("/search")
    public ResponseEntity<Object> searchAttractions(@RequestParam String query) {
        return service.searchAttractions(query);
    }

    @PutMapping("/batch-update-ratings")
    public ResponseEntity<Object> batchUpdateRatings(@RequestBody List<Map<String, Object>> requestList) {
        return service.batchUpdateRatings(requestList);
    }


}