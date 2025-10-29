package com.algoconnect.backend.service;

import com.algoconnect.backend.algorithms.Algorithm;
import com.algoconnect.backend.algorithms.BubbleSort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AlgorithmService {

    // simple registry - we will map algorithm name -> instance
    private Map<String, Algorithm> registry = new HashMap<>();

    public AlgorithmService() {
        // register algorithms here
        registry.put("bubble-sort", new BubbleSort());
        // registry.put("quick-sort", new QuickSort()); // later
    }

    public Object run(String algorithmName, Object input) {
        Algorithm alg = registry.get(algorithmName);
        if (alg == null) {
            throw new IllegalArgumentException("Algorithm not found: " + algorithmName);
        }
        return alg.execute(input);
    }
}
