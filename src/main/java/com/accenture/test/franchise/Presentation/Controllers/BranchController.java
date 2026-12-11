package com.accenture.test.franchise.Presentation.Controllers;

import com.accenture.test.franchise.Application.Dtos.BranchResponse;
import com.accenture.test.franchise.Application.Dtos.CreateBranchRequest;
import com.accenture.test.franchise.Application.Dtos.UpdateNameRequest;
import com.accenture.test.franchise.Application.Services.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/franchises")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;

    @PostMapping("/{franchiseId}/branches")
    public Mono<ResponseEntity<BranchResponse>> addBranch(
            @PathVariable Long franchiseId,
            @Valid @RequestBody CreateBranchRequest request
    ) {
        return branchService.addBranch(franchiseId, request.name())
                .map(BranchResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @PatchMapping("/{franchiseId}/branche/{branchId}")
    public Mono<ResponseEntity<BranchResponse>> updateBranchName(
            @PathVariable Long franchiseId,
            @PathVariable Long branchId,
            @Valid @RequestBody UpdateNameRequest request
    ) {
        return branchService.updateBranchName(branchId, franchiseId, request.name())
                .map(BranchResponse::from)
                .map(ResponseEntity::ok);
    }
}
