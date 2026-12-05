package com.shehan.service.impl;

import com.shehan.mapper.InventoryMapper;
import com.shehan.model.Branch;
import com.shehan.model.Inventory;
import com.shehan.model.Product;
import com.shehan.payload.dto.InventoryDto;
import com.shehan.repository.BranchRepository;
import com.shehan.repository.InventoryRepository;
import com.shehan.repository.ProductRepository;
import com.shehan.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    @Override
    public InventoryDto createInventory(InventoryDto inventoryDto) throws Exception {

        Branch branch = branchRepository.findById(inventoryDto.getBranchId()).orElseThrow(
                () -> new Exception("branch not exist")
        );

        Product product = productRepository.findById(inventoryDto.getProductId()).orElseThrow(
                () -> new Exception("product not exist")
        );

        Inventory inventory = InventoryMapper.toEntity(inventoryDto, branch, product);
        Inventory savedInventory = inventoryRepository.save(inventory);
        return InventoryMapper.toDto(savedInventory);
    }

    @Override
    public InventoryDto updateInventory(Long id, InventoryDto inventoryDto) throws Exception {
        Inventory inventory = inventoryRepository.findById(id).orElseThrow(
                () -> new Exception("inventory not exist")
        );

        inventory.setQuantity(inventoryDto.getQuantity());
        Inventory updateInventory = inventoryRepository.save(inventory);
        return InventoryMapper.toDto(updateInventory);
    }

    @Override
    public void deleteInventory(Long id) throws Exception {
        Inventory inventory = inventoryRepository.findById(id).orElseThrow(
                () -> new Exception("inventory not exist")
        );

        inventoryRepository.delete(inventory);
    }

    @Override
    public InventoryDto getInventoryById(Long id) throws Exception {
        Inventory inventory = inventoryRepository.findById(id).orElseThrow(
                () -> new Exception("inventory not exist")
        );

        return InventoryMapper.toDto(inventory);
    }

    @Override
    public InventoryDto getInventoryByProductIdAndBranchId(Long productId, Long branchId) {
        Inventory inventory = inventoryRepository.findByProductIdAndBranchId(productId, branchId);

        return InventoryMapper.toDto(inventory);
    }

    @Override
    public List<InventoryDto> getAllInventoriesByBranchId(Long branchId) {
        List<Inventory> inventories = inventoryRepository.findByBranchId(branchId);

        return inventories.stream().map(
                InventoryMapper :: toDto
        ).collect(Collectors.toList());
    }
}




















