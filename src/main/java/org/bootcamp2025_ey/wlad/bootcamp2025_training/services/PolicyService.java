package org.bootcamp2025_ey.wlad.bootcamp2025_training.services;

import org.bootcamp2025_ey.wlad.bootcamp2025_training.model.Policy;
import org.bootcamp2025_ey.wlad.bootcamp2025_training.repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {
    private final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public List<Policy> findAll(){ return policyRepository.findAll();}
    public Policy save(Policy policy) {return policyRepository.save(policy);}
    public Policy findById(Long id){ return policyRepository.findById(id).orElse(null);}

    public List<Policy> findPoliciesByCity(String city){
        return policyRepository.findAllByInsuredCity(city);
    }
}
