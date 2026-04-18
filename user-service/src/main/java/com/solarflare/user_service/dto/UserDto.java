package com.solarflare.user_service.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private long id;
    private String name;
    private String surname;
    private String email;
    private String address;
    private boolean alertingEnabled;
    private double energyAlertingThreshold;


}
