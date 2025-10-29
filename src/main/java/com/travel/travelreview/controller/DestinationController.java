package com.travel.travelreview.controller;

import com.travel.travelreview.model.Destination;
import com.travel.travelreview.repository.DestinationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/destinations")
public class DestinationController {

    @Autowired
    private DestinationRepository repo;

    @GetMapping("/all")
    public List<Destination> getAllDestinations() {
        return repo.findAll();
    }
}
