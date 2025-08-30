package com.dsiproject.byaljami.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class mumtahinDTO {
    private Long id;
    private String mName;
    private String fatherName;
    private String motherName;
    private String email;
    private String address;
    private String phone;
    private String gender;
    private Long boardId;
}
