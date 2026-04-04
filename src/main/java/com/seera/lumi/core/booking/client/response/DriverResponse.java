package com.seera.lumi.core.booking.client.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverResponse {

    private String driverUId;
    private String driverCode;
    private String firstName;
    private String lastName;
    private String email;
}
