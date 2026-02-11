package com.trishscode.springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/informationtechnologies")

public class InformationTechnologyController {
    @GetMapping

    public List<InformationTechnology> getTechnologies () {
        return List.of(
                new InformationTechnology(
                        1,
                        "Trish",
                        "js, node, react, tailwindcss"
                ),
                new InformationTechnology(
                        2,
                        "Mike",
                        "java, spring, springboot"

        )
        );
    }
}
