package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.SkillRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Skill;
import com.mylifeportfolio.mylife_portfolio.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService service;

    @PostMapping
    public String addSkill(@RequestBody SkillRequest request) {
        return service.addSkill(request);
    }

    @GetMapping
    public List<Skill> getMySkills() {
        return service.getMySkills();
    }

    @PutMapping("/{id}")
    public String updateSkill(@PathVariable Long id, @RequestBody SkillRequest request) {
        return service.updateSkill(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteSkill(@PathVariable Long id) {
        return service.deleteSkill(id);
    }
}
