package com.shehan.service;

import com.shehan.exceptions.UserException;
import com.shehan.model.Refund;
import com.shehan.payload.dto.RefundDto;

import java.time.LocalDateTime;
import java.util.List;

public interface RefundService {

    RefundDto createRefund(RefundDto refund) throws Exception;
    List<RefundDto> getAllRefunds();
    List<RefundDto> getRefundByCashier(Long cashierId);
    List<RefundDto> getRefundByShiftReport(Long shiftReportId);
    List<RefundDto> getRefundByCashierAndDateRange(
            Long cashierId,
            LocalDateTime startData,
            LocalDateTime endDate
    );
    List<RefundDto> getRefundByBranch(Long branchId);
    RefundDto getRefundById(Long refundId) throws Exception;
    void deleteRefund(Long refundId) throws Exception;
}
