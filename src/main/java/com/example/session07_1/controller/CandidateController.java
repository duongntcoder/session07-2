package com.example.session07_1.controller;
import com.example.session07_1.response.ApiResponse;

import com.example.session07_1.dto.CandidateCreateDTO;
import com.example.session07_1.entity.Candidate;
import com.example.session07_1.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public ApiResponse<Candidate> create(
            @Valid @RequestBody CandidateCreateDTO dto) {

        Candidate candidate = candidateService.create(dto);

        return new ApiResponse<>(
                "SUCCESS",
                "Candidate created successfully",
                candidate
        );
    }
}