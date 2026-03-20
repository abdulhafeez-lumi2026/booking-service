package com.seera.lumi.core.booking.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "driver-service", url = "${api.driver.baseUrl}")
public interface DriverClient {
    // Placeholder - add methods as needed
}
