package com.example.job.dto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReportsDTO {
    private Integer id;
    private String jobTitle;
    private Integer totalApplications;
    private Integer pending;
    private Integer reviewed;
    private Integer accepted;
    private Integer rejected;

}
