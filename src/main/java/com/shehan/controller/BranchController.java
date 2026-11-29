package com.shehan.controller;

import com.shehan.exceptions.UserException;
import com.shehan.payload.dto.BranchDto;
import com.shehan.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/branches")
public class BranchController {

    private final BranchService branchService;

    @PostMapping
    public ResponseEntity<BranchDto> createBranch(
            @RequestBody
            BranchDto branchDto
    ) throws UserException {
        BranchDto createdBranch = branchService.createBranch(branchDto);
        return ResponseEntity.ok(createdBranch);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchDto> getBranchById(
            @PathVariable
            Long id
    ) throws Exception {
        BranchDto createdBranch = branchService.getBranchById(id);
        return ResponseEntity.ok(createdBranch);
    }
}
