package org.example.environement.dto.travellogs;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.environement.dto.observation.ObservationDtoResponse;
import org.example.environement.dto.specie.SpecieDtoResponse;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TravellogDtoResponse {
    private long id;
    private ObservationDtoResponse observation;
    private double distanceKm;
    private String mode;
    private double estimatedCo2Kg;
}
