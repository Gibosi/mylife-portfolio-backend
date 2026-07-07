package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.WorkExperienceRequest;
import com.mylifeportfolio.mylife_portfolio.entity.WorkExperience;
import com.mylifeportfolio.mylife_portfolio.service.WorkExperienceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experience")
@RequiredArgsConstructor
public class WorkExperienceController {

    private final WorkExperienceService service;

    // CREATE

    @PostMapping
    public String addExperience(
            @RequestBody WorkExperienceRequest request){

        return service.addExperience(request);

    }

    // READ

    @GetMapping
    public List<WorkExperience> getMyExperience(){

        return service.getMyExperience();

    }

    // UPDATE

    @PutMapping("/{id}")
    public String updateExperience(
            @PathVariable Long id,
            @RequestBody WorkExperienceRequest request){

        return service.updateExperience(id,request);

    }

    // DELETE

    @DeleteMapping("/{id}")
    public String deleteExperience(
            @PathVariable Long id){

        return service.deleteExperience(id);

    }

}