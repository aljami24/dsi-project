package com.dsiproject.byaljami.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "mumtahins")
public class Mumtahin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String mName;
    private String fatherName;
    private String motherName;
    @Column(unique = false)
    private String email;
    private String address;
    @Column(length = 11)
    private String phone;
    private String gender;

    @ManyToOne
    private Board board;
}