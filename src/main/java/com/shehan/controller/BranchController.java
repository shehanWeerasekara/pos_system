package com.shehan.controller;

import com.shehan.exceptions.UserException;
import com.shehan.payload.dto.BranchDto;
import com.shehan.payload.response.ApiResponse;
import com.shehan.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        BranchDto getBranch = branchService.getBranchById(id);
        return ResponseEntity.ok(getBranch);
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<BranchDto>> getAllBranchesByStoreId(
            @PathVariable
            Long storeId
    ) throws Exception {
        List<BranchDto> getAllBranches = branchService.getAllBranchesByStoreId(storeId);
        return ResponseEntity.ok(getAllBranches);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BranchDto> updateBranch(
            @PathVariable
            Long id,
            @RequestBody
            BranchDto branchDto
    ) throws Exception {
        BranchDto updateBranch = branchService.updateBranch(id, branchDto);
        return ResponseEntity.ok(updateBranch);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBranch(
            @PathVariable
            Long id
    ) throws Exception {
        branchService.deleteBranch(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("branch deleted successfully");
        return ResponseEntity.ok(apiResponse);
    }
}