package com.seera.lumi.core.booking.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "pricing-service", url = "${api.pricing.baseUrl}")
public interface PricingClient {
    // Placeholder - add methods as needed
}
