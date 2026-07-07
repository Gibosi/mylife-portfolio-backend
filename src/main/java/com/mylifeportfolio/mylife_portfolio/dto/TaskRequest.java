package com.mylifeportfolio.mylife_portfolio.dto;

import com.mylifeportfolio.mylife_portfolio.entity.TaskStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {

    private String title;

    private String description;

    private String priority;

    private LocalDate startDate;

    private LocalDate dueDate;

    private TaskStatus status;

}