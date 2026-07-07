package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.WorkExperienceRequest;
import com.mylifeportfolio.mylife_portfolio.entity.WorkExperience;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkExperienceService {

    private final WorkExperienceRepository repository;

    private final UserService userService;

    // ======================
    // CREATE
    // ======================

    public String addExperience(WorkExperienceRequest request){

        User user = userService.getCurrentUser();

        WorkExperience experience = new WorkExperience();

        experience.setUser(user);
        experience.setCompany(request.getCompany());
        experience.setJobTitle(request.getJobTitle());
        experience.setEmploymentType(request.getEmploymentType());
        experience.setLocation(request.getLocation());
        experience.setStartDate(request.getStartDate());
        experience.setEndDate(request.getEndDate());
        experience.setCurrentlyWorking(request.getCurrentlyWorking());
        experience.setResponsibilities(request.getResponsibilities());

        repository.save(experience);

        return "Work experience added successfully.";

    }

    // ======================
    // READ
    // ======================

    public List<WorkExperience> getMyExperience(){

        User user = userService.getCurrentUser();

        return repository.findByUserUserId(user.getUserId());

    }

    // ======================
    // UPDATE
    // ======================

    public String updateExperience(Long id,
                                   WorkExperienceRequest request){

        User user = userService.getCurrentUser();

        WorkExperience experience =
                repository.findById(id)

                        .orElseThrow(() ->
                                new RuntimeException("Experience not found."));

        if(!experience.getUser().getUserId()
                .equals(user.getUserId())){

            throw new RuntimeException("Access denied.");

        }

        experience.setCompany(request.getCompany());
        experience.setJobTitle(request.getJobTitle());
        experience.setEmploymentType(request.getEmploymentType());
        experience.setLocation(request.getLocation());
        experience.setStartDate(request.getStartDate());
        experience.setEndDate(request.getEndDate());
        experience.setCurrentlyWorking(request.getCurrentlyWorking());
        experience.setResponsibilities(request.getResponsibilities());

        repository.save(experience);

        return "Work experience updated successfully.";

    }

    // ======================
    // DELETE
    // ======================

    public String deleteExperience(Long id){

        User user = userService.getCurrentUser();

        WorkExperience experience =
                repository.findById(id)

                        .orElseThrow(() ->
                                new RuntimeException("Experience not found."));

        if(!experience.getUser().getUserId()
                .equals(user.getUserId())){

            throw new RuntimeException("Access denied.");

        }

        repository.delete(experience);

        return "Work experience deleted successfully.";

    }

}