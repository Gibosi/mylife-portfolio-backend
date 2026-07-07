package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.EducationRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Education;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.EducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationService {

    private final EducationRepository repository;

    private final UserService userService;

    // =============================
    // CREATE
    // =============================

    public String addEducation(EducationRequest request){

        User user = userService.getCurrentUser();

        Education education = new Education();

        education.setUser(user);

        education.setInstitution(request.getInstitution());

        education.setLevel(request.getLevel());

        education.setProgram(request.getProgram());

        education.setStartYear(request.getStartYear());

        education.setEndYear(request.getEndYear());

        education.setGrade(request.getGrade());

        education.setReference(request.getReference());

        repository.save(education);

        return "Education added successfully.";

    }

    // =============================
    // READ
    // =============================

    public List<Education> getMyEducation(){

        User user = userService.getCurrentUser();

        return repository.findByUserUserId(user.getUserId());

    }

    // =============================
    // UPDATE
    // =============================

    public String updateEducation(Long id,
                                  EducationRequest request){

        User user = userService.getCurrentUser();

        Education education = repository.findById(id)

                .orElseThrow(() ->
                        new RuntimeException("Education not found."));

        if(!education.getUser().getUserId()
                .equals(user.getUserId())){

            throw new RuntimeException("Access denied.");

        }
        education.setInstitution(request.getInstitution());

        education.setLevel(request.getLevel());

        education.setProgram(request.getProgram());

        education.setStartYear(request.getStartYear());

        education.setEndYear(request.getEndYear());

        education.setGrade(request.getGrade());

        education.setReference(request.getReference());

        repository.save(education);

        return "Education updated successfully.";

    }

    // =============================
    // DELETE
    // =============================

    public String deleteEducation(Long id){

        User user = userService.getCurrentUser();

        Education education = repository.findById(id)

                .orElseThrow(() ->
                        new RuntimeException("Education not found."));

        if(!education.getUser().getUserId()
                .equals(user.getUserId())){

            throw new RuntimeException("Access denied.");

        }

        repository.delete(education);

        return "Education deleted successfully.";

    }

}