package org.example.environement.controller;


import org.example.environement.dto.observation.ObservationDtoReceive;
import org.example.environement.dto.observation.ObservationDtoResponse;
import org.example.environement.service.ObservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("api/observation")
public class ObservationController {

    private final ObservationService observationService;

    public ObservationController(ObservationService observationService) {
        this.observationService = observationService;
    }

    @PostMapping
    public ResponseEntity<ObservationDtoResponse> createObservation (@RequestBody ObservationDtoReceive observationDtoReceive){
        return ResponseEntity.status(HttpStatus.CREATED).body(observationService.create(observationDtoReceive));
    }

    @GetMapping
    public ResponseEntity<List<ObservationDtoResponse>> getAllObservations (@RequestParam int pageSize, @RequestParam int pageNumber){
        return ResponseEntity.ok(Collections.singletonList(observationService.get(pageSize,pageNumber)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObservationDtoResponse> getObservationById (@PathVariable long id){
        return ResponseEntity.ok(observationService.get(id));
    }

    @GetMapping("/by-location?location=Paris")
    public ResponseEntity<ObservationDtoResponse> getObservationByLocationIsLike(@PathVariable("by-location") String location){
        return ResponseEntity.ok(observationService.getByLocation(location));
    }

    @GetMapping("/by-species/{specieId}")
    public ResponseEntity<ObservationDtoResponse> getObservationBySpecieId(@PathVariable("by-species") long id){
        return ResponseEntity.ok(observationService.getBySpecie(id));
    }

}
