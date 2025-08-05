package org.example.environement.service;

import org.example.environement.dto.travellogs.TravellogDtoReceive;
import org.example.environement.dto.travellogs.TravellogDtoResponse;
import org.example.environement.dto.travellogs.TravellogDtoStat;
import org.example.environement.entity.Travellog;
import org.example.environement.exception.NotFoundException;
import org.example.environement.repository.ObservationRepository;
import org.example.environement.repository.TravellogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class TravellogsService {

    private final TravellogRepository travellogRepository;
    private final ObservationRepository observationRepository;

    public TravellogsService(TravellogRepository travellogRepository, ObservationRepository observationRepository) {
        this.travellogRepository = travellogRepository;
        this.observationRepository = observationRepository;
    }

    public TravellogDtoResponse create (TravellogDtoReceive travellogDtoReceive){
        return travellogRepository.save(travellogDtoReceive.dtoToEntity(observationRepository)).entityToDto() ;
    }

    public TravellogDtoResponse get (long id){
        return travellogRepository.findById(id).orElseThrow(NotFoundException::new).entityToDto();
    }

    public List<TravellogDtoResponse> getAllTravellog() {
        return convertToResponseList(observationRepository.findAll());
    }

    public List<TravellogDtoStat> getStatFromObservation(long id) {
        return converttoStatList(travellogRepository.findTravellogByObservation_Id(id));
    }

    private List<TravellogDtoResponse> convertToResponseList (List<Travellog> travellogs){
        return travellogs.stream().map(Travellog::entityToDto).collect(Collectors.toList());
    }

    private List<TravellogDtoStat> converttoStatList (List<Travellog> travellogs){
        return travellogs.stream().map(Travellog::entityToDto).collect(Collectors.toList());
    }

}



