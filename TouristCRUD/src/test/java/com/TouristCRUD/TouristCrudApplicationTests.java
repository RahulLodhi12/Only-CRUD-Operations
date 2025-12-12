package com.TouristCRUD;

import net.minidev.json.JSONArray;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import net.minidev.json.JSONObject;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@AutoConfigureMockMvc
class TouristCrudApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @Order(1)
    public void getNullData() throws Exception {
        mockMvc.perform(get("/tourist/list")
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().is(400));
    }

    @Test
    @Order(2)
    public void postData() throws Exception {

        mockMvc.perform((post("/tourist/add")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(getTouristAttractionDetails("Eiffel Tower","Paris","An iconic wrought-iron lattice tower in Paris",5,100.0,"09:00 - 23:00").toJSONString())))
                .andExpect(status().is(201));

        mockMvc.perform(post("/tourist/add")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(getTouristAttractionDetails("Statue of Liberty","New York","A colossal neoclassical sculpture on Liberty Island in New York City",4,80.0,"09:00 - 17:00").toJSONString()))
                .andExpect(status().is(201));

    }


    public JSONObject getTouristAttractionDetails(String name, String location, String description, int overallRating, double entryFee, String openingHours) {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("description", description);
        map.put("overallRating", overallRating);
        map.put("location", location);
        map.put("entryFee", entryFee);
        map.put("openingHours", openingHours);
        return new JSONObject(map);
    }

    @Test
    @Order(3)
    public void getData() throws Exception {
        mockMvc.perform(get("/tourist/list")
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().is(200))

                .andExpect(jsonPath("$.[0].name", containsStringIgnoringCase("Eiffel Tower")))
                .andExpect(jsonPath("$.[0].location", containsStringIgnoringCase("Paris")))
                .andExpect(jsonPath("$.[0].description", containsStringIgnoringCase("An iconic wrought-iron lattice tower in Paris")))
                .andExpect(jsonPath("$.[0].overallRating", Matchers.is(5)))
                .andExpect(jsonPath("$.[0].entryFee", Matchers.is(100.0)))
                .andExpect(jsonPath("$.[0].openingHours", containsStringIgnoringCase("09:00 - 23:00")))

                .andExpect(jsonPath("$.[1].name", Matchers.is("Statue of Liberty")))
                .andExpect(jsonPath("$.[1].location", containsStringIgnoringCase("New York")))
                .andExpect(jsonPath("$.[1].description", containsStringIgnoringCase("A colossal neoclassical sculpture on Liberty Island in New York City")))
                .andExpect(jsonPath("$.[1].overallRating", Matchers.is(4)))
                .andExpect(jsonPath("$.[1].entryFee", Matchers.is(80.0)))
                .andExpect(jsonPath("$.[1].openingHours", containsStringIgnoringCase("09:00 - 17:00")));
    }


    @Test
    @Order(4)
    void searchAttractions_returnsMatchingAttractions() throws Exception {

        mockMvc.perform(get("/tourist/search")
                        .param("query", "tower")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())

                .andExpect(jsonPath("$.[0].name", Matchers.is("Eiffel Tower")))
                .andExpect(jsonPath("$.[0].location", containsStringIgnoringCase("Paris")))
                .andExpect(jsonPath("$.[0].description", containsStringIgnoringCase("An iconic wrought-iron lattice tower in Paris")))
                .andExpect(jsonPath("$.[0].overallRating", Matchers.is(5)))
                .andExpect(jsonPath("$.[0].entryFee", Matchers.is(100.0)))
                .andExpect(jsonPath("$.[0].openingHours", containsStringIgnoringCase("09:00 - 23:00")));
    }

    @Test
    @Order(5)
    public void searchAttractions_BadRequest() throws Exception {
        mockMvc.perform(get("/tourist/search")
                        .param("query", "UnknownValue")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is(400))
                .andExpect(content().string("No matching tourist attraction spots found."));

    }

    public JSONArray batchUpdateRatingsBody(int id1, int rating1, int id2, int rating2) {
        Map<String, Object> m1 = new HashMap<>();
        m1.put("attractionId", id1);
        m1.put("newRating", rating1);

        Map<String, Object> m2 = new HashMap<>();
        m2.put("attractionId", id2);
        m2.put("newRating", rating2);

        JSONArray array = new JSONArray();
        array.add(new JSONObject(m1));
        array.add(new JSONObject(m2));

        return array;
    }

    @Test
    @Order(6)
    public void batchUpdateRatings_Success() throws Exception {
        mockMvc.perform(put("/tourist/batch-update-ratings")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(batchUpdateRatingsBody(1, 4, 2, 5).toJSONString()))
                .andExpect(status().isOk());
    }

    @Test
    @Order(7)
    public void batchUpdateRatings_BadRequest() throws Exception {
        mockMvc.perform(put("/tourist/batch-update-ratings")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(batchUpdateRatingsBody(99, 5, 100, 4).toJSONString()))
                .andExpect(status().is(400));
    }

}