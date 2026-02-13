package com.trishscode.springboot;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class InformationTechnologyService {

    private final InformationTechnologyRepository informationTechnologyRepository;

    public InformationTechnologyService(
            InformationTechnologyRepository informationTechnologyRepository
    ) {
        this.informationTechnologyRepository = informationTechnologyRepository;
    }
    public List<InformationTechnology> getAllInformationTechnologies () {
        return informationTechnologyRepository.findAll();
    }

    public void insertInformationTechnology(
            InformationTechnology informationTechnology) {
        informationTechnologyRepository.save (informationTechnology);
    }

    public InformationTechnology getInformationTechnologyById(
        Integer id) {
        return informationTechnologyRepository.findById(id)
                .orElseThrow(  () -> new IllegalStateException( id + "not found"));
    }


}
