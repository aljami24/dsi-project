package com.dsiproject.byaljami.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class boardDTO {
    private Long id;
    private String bordName;
    private String address;
    private String Contact;
    private List<mumtahinDTO> mumtahinList = new ArrayList<>();
}
