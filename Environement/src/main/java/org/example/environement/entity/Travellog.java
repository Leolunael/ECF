package org.example.environement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.environement.dto.travellogs.TravellogDtoResponse;
import org.example.environement.entity.enums.TravelMode;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Travellog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "observation_id", nullable=false)
    private Observation observation;

    @Column(nullable = false)
    private double distanceKm;
    @Column(nullable = false)
    private TravelMode mode;
    @Column(nullable = false)
    private double estimatedCo2Kg;

    public TravellogDtoResponse entityToDto (){
        return TravellogDtoResponse.builder()
                .id(this.getId())
                .observation(this.getObservation().entityToDto())
                .distanceKm(this.getDistanceKm())
                .mode(this.getMode().toString())
                .estimatedCo2Kg(this.getEstimatedCo2Kg())
                .build();
    }

    public void calculateCO2() {

    }
}
