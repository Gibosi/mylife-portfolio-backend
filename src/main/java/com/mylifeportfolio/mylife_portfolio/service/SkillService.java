package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.SkillRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Skill;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository repository;
    private final UserService userService;

    // ============================
    // CREATE
    // ============================

    public String addSkill(SkillRequest request){

        User user = userService.getCurrentUser();

        Skill skill = new Skill();

        skill.setUser(user);
        skill.setSkillName(request.getSkillName());
        skill.setCategory(request.getCategory());
        skill.setProficiency(request.getProficiency());
        skill.setYearsOfExperience(request.getYearsOfExperience());

        repository.save(skill);

        return "Skill added successfully.";
    }

    // ============================
    // READ
    // ============================

    public List<Skill> getMySkills(){

        User user = userService.getCurrentUser();

        return repository.findByUserUserId(user.getUserId());

    }

    // ============================
    // UPDATE
    // ============================

    public String updateSkill(Long id,
                              SkillRequest request){

        User user = userService.getCurrentUser();

        Skill skill = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Skill not found."));

        if(!skill.getUser().getUserId()
                .equals(user.getUserId())){

            throw new RuntimeException("Access denied.");

        }

        skill.setSkillName(request.getSkillName());
        skill.setCategory(request.getCategory());
        skill.setProficiency(request.getProficiency());
        skill.setYearsOfExperience(request.getYearsOfExperience());

        repository.save(skill);

        return "Skill updated successfully.";

    }

    // ============================
    // DELETE
    // ============================

    public String deleteSkill(Long id){

        User user = userService.getCurrentUser();

        Skill skill = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Skill not found."));

        if(!skill.getUser().getUserId()
                .equals(user.getUserId())){

            throw new RuntimeException("Access denied.");

        }

        repository.delete(skill);

        return "Skill deleted successfully.";

    }

}