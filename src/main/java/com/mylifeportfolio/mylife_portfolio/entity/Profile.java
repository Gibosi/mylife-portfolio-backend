package com.mylifeportfolio.mylife_portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "profiles")
@Data
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long profileId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String fullName;
    private String jobTitle;
    private String gender;
    private String dateOfBirth;
    private String phoneNumber;
    private String email;
    private String address;
    private String nationality;
    private String maritalStatus;
    private String nidaNumber;
    private String placeOfBirth;

    @Column(length = 2000)
    private String biography;

    @Column(length = 1000)
    private String careerObjective;

    @Column(length = 1000)
    private String abilities;

    @Column(length = 1000)
    private String hobbies;

    @Column(length = 500)
    private String languageProficiency;

    @Column(length = 1000)
    private String referees;

    @Column(name = "profile_photo")
    private String profilePhoto;
}
