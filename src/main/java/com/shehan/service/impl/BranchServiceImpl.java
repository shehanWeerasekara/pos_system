package com.shehan.service.impl;

import com.shehan.exceptions.UserException;
import com.shehan.mapper.BranchMapper;
import com.shehan.model.Branch;
import com.shehan.model.Store;
import com.shehan.model.User;
import com.shehan.payload.dto.BranchDto;
import com.shehan.repository.BranchRepository;
import com.shehan.repository.StoreRepository;
import com.shehan.service.BranchService;
import com.shehan.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final StoreRepository storeRepository;
    private UserService userService;

    @Override
    public BranchDto createBranch(BranchDto branchDto, User user) throws UserException {

        User currentUser = userService.getCurrentUser();
        Store store = storeRepository.findByStoreAdminId(currentUser.getId());

        Branch branch = BranchMapper.toEntity(branchDto, store);
        Branch saveBranch = branchRepository.save(branch);

        return BranchMapper.toDto(saveBranch);
    }

    @Override
    public BranchDto updateBranch(Long id, BranchDto branchDto, User user) throws Exception {

        Branch existing = branchRepository.findById(id).orElseThrow(
                () -> new Exception("branch not exist")
        );
        existing.setName(branchDto.getName());
        existing.setWorkingDays(branchDto.getWorkingDays());
        existing.setEmail(branchDto.getEmail());
        existing.setPhone(branchDto.getPhone());
        existing.setAddress(branchDto.getAddress());
        existing.setOpenTime(branchDto.getOpenTime());
        existing.setCloseTime(branchDto.getCloseTime());
        existing.setUpdatedAt(LocalDateTime.now());

        Branch updatedBranch = branchRepository.save(existing);
        return BranchMapper.toDto(updatedBranch);
    }

    @Override
    public void deleteBranch(Long id) throws Exception {
        Branch existing = branchRepository.findById(id).orElseThrow(
                () -> new Exception("branch not exist")
        );

        branchRepository.delete(existing);
    }

    @Override
    public List<BranchDto> getAllBranchesByStoreId(Long storeId) {

        List<Branch> branches = branchRepository.findByStoreId(storeId);

        return branches.stream().map(BranchMapper :: toDto).collect(Collectors.toList());
    }

    @Override
    public BranchDto getBranchById(Long id) throws Exception {
        Branch existing = branchRepository.findById(id).orElseThrow(
                () -> new Exception("branch not exist")
        );

        return BranchMapper.toDto(existing);
    }
}
