package com.shehan.service;

import com.shehan.payload.dto.InventoryDto;

import java.util.List;

public interface InventoryService {

    InventoryDto createInventory(InventoryDto inventoryDto) throws Exception;
    InventoryDto updateInventory(InventoryDto inventoryDto);
    void deleteInventory(Long id);
    InventoryDto getInventoryById(Long id);
    InventoryDto getInventoryByProductIdAndBranchId(Long productId, Long branchId);
    List<InventoryDto> getAllInventoriesByBranchId(Long branchId);
}
