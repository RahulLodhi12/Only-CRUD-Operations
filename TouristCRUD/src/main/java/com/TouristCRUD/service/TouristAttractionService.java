package com.TouristCRUD.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.TouristCRUD.model.TouristAttraction;
import com.TouristCRUD.repo.TouristAttractionRepo;

//TODO: Implement the business logic to manage the TouristAttraction Data
@Service
public class TouristAttractionService {
	@Autowired
	private TouristAttractionRepo repo;

	// CREATE
	public ResponseEntity<Object> postData(TouristAttraction attraction) {
//		return null;
		
		TouristAttraction savedAttraction = repo.save(attraction);
		
		if(savedAttraction==null) {
			return ResponseEntity.status(400).body("not posted");
		}
		
		return ResponseEntity.status(201).body(savedAttraction);
	}

	// GET the Data
	public ResponseEntity<Object> getData() {
//		return null;
		
		List<TouristAttraction> list = repo.findAll();
		
		if(list.isEmpty()) {
			return ResponseEntity.status(400).body("No data");
		}
		
		return ResponseEntity.status(200).body(list);
	}

	// GET the data through query search
	public ResponseEntity<Object> searchAttractions(String query) {
//		return null;
		
		List<TouristAttraction> list = repo.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrLocationContainingIgnoreCase(query,query,query);
		
		if(list.isEmpty()) {
			return ResponseEntity.status(400).body("No matching tourist attraction spots found.");
		}
		
		return ResponseEntity.status(200).body(list);
	}

	// Update the rating of multiple objects at once using attractionId
	public ResponseEntity<Object> batchUpdateRatings(List<Map<String, Object>> ratings) {
//		return null;
		
		List<TouristAttraction> list = new ArrayList<>();
		for(Map<String,Object> mp: ratings) {
			Object attractionId = mp.get("attractionId");
			Object newRating = mp.get("newRating");
			
			Optional<TouristAttraction> Tour = repo.findById((Integer) attractionId);
			if(Tour.isEmpty()) {
				return ResponseEntity.status(400).body("not found");
			}
			
			Tour.get().setOverallRating((Integer)newRating);
			
			TouristAttraction updateTour = repo.save(Tour.get());
			
			list.add(updateTour);
			
		}
		
		return ResponseEntity.status(200).body(list);
	}

}
