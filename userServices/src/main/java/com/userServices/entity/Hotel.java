package com.userServices.entity;

import lombok.*;

import javax.persistence.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {
    private Integer id;
    private String name;
    private String location;
    private String about;
}
