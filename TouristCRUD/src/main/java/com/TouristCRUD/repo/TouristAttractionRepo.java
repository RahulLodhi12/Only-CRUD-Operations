package com.TouristCRUD.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TouristCRUD.model.TouristAttraction;



    //TODO: Add the required annotations to make use of TouristAttractionRepo

public interface TouristAttractionRepo extends JpaRepository<TouristAttraction, Integer> {
	
//	List<TouristAttraction> findByNameIgnoringCaseOrDescriptionIgnoringCaseOrLocationIgnoringCase(String query, String query2, String query3);
	
	List<TouristAttraction> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrLocationContainingIgnoreCase(String query, String query2, String query3);
	
}