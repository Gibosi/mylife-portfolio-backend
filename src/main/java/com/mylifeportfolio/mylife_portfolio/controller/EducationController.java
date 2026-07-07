package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.EducationRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Education;
import com.mylifeportfolio.mylife_portfolio.service.EducationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/education")
@RequiredArgsConstructor
public class EducationController {

    private final EducationService service;

    // CREATE

    @PostMapping

    public String addEducation(
            @RequestBody EducationRequest request){

        return service.addEducation(request);

    }

    // READ

    @GetMapping

    public List<Education> getEducation(){

        return service.getMyEducation();

    }

    // UPDATE

    @PutMapping("/{id}")

    public String updateEducation(

            @PathVariable Long id,

            @RequestBody EducationRequest request){

        return service.updateEducation(id,request);

    }

    // DELETE

    @DeleteMapping("/{id}")

    public String deleteEducation(

            @PathVariable Long id){

        return service.deleteEducation(id);

    }

}