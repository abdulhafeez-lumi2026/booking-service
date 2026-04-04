package com.seera.lumi.core.booking.client.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateDriverRequest {

    private String firstName;
    private String lastName;
    private String email;
    private Integer countryCode;
    private String mobileNumber;
    private List<DocumentRequest> documents;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DocumentRequest {
        private String type;
        private String documentNo;
    }
}
