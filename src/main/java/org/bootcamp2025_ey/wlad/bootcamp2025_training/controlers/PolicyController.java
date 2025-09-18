package org.bootcamp2025_ey.wlad.bootcamp2025_training.controlers;

import org.bootcamp2025_ey.wlad.bootcamp2025_training.model.Policy;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.services.PolicyService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Policy> allPolicies() { return service.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Policy createPolicy(@RequestBody Policy policy) {
        return service.save(policy);
    }

    @GetMapping("/{id}")
    public Policy getPolicy(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/city/{city}")
    public List<Policy> getPoliciesByCity(@PathVariable String city){
        return service.findPoliciesByCity(city);
    }
}