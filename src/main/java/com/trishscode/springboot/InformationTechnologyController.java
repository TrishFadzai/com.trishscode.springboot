package com.trishscode.springboot;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/informationtechnologies")

public class InformationTechnologyController {
    private final InformationTechnologyService informationTechnologyService;

    public InformationTechnologyController(InformationTechnologyService informationTechnologyService) {
        this.informationTechnologyService = informationTechnologyService;
    }

    @GetMapping

    public List<InformationTechnology> getTechnologies () {
        return informationTechnologyService.getAllInformationTechnologies();
    }

    @GetMapping("{id}")
    public InformationTechnology getTechnologyById (
            @PathVariable Integer id
    ) {
        return informationTechnologyService.getInformationTechnologyById(id);
    }
    @PostMapping
    public void addNewInformationTechnology(
            @RequestBody InformationTechnology informationTechnology
    ) {
        informationTechnologyService.insertInformationTechnology (informationTechnology);
    }

}
