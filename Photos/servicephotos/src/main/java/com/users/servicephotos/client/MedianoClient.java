package com.users.servicephotos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "SERVICEMEDIANOS",
        path = "/api/medianos"
)
public interface MedianoClient {
    @GetMapping("/exists/{id}")
    boolean existsById(@PathVariable String id);
}
