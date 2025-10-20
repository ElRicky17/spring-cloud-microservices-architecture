package com.users.servicemedianos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedianoDTO {
    private String id;
    private String name;
    private long height;
    private String email;
}
