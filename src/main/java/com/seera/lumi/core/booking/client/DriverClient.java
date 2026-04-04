package com.seera.lumi.core.booking.client;

import com.seera.lumi.core.booking.client.request.CreateDriverRequest;
import com.seera.lumi.core.booking.client.response.DriverResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;

@FeignClient(name = "driver-service", url = "${api.driver.baseUrl}")
public interface DriverClient {

    @GetMapping("/yaqeen/drivers/search/by/document-no")
    Set<String> findDriverUIdsByDocumentNumber(@RequestParam("documentNumber") String documentNumber);

    @PostMapping("/yaqeen/drivers")
    DriverResponse createDriver(@RequestBody CreateDriverRequest request);
}
