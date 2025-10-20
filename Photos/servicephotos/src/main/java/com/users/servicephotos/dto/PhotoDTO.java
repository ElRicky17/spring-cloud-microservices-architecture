package com.users.servicephotos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PhotoDTO {
    private int id;
    private String path;
    private String description;
    private LocalDate created;
    private String medianoId;
}
