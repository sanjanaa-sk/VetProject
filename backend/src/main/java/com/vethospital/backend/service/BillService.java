package com.vethospital.backend.service;

import com.vethospital.backend.entity.Bill;
import com.vethospital.backend.repository.BillRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BillService {

    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Bill not found"));
    }

    public Bill saveBill(Bill bill) {
        return billRepository.save(bill);
    }

    public Bill updateBill(Long id, Bill updatedBill) {
        Bill bill = getBillById(id);

        bill.setOwnerName(updatedBill.getOwnerName());
        bill.setAnimalName(updatedBill.getAnimalName());
        bill.setConsultationFee(updatedBill.getConsultationFee());
        bill.setMedicineFee(updatedBill.getMedicineFee());
        bill.setTotalAmount(updatedBill.getTotalAmount());
        bill.setPaymentStatus(updatedBill.getPaymentStatus());
        bill.setBillDate(updatedBill.getBillDate());

        return billRepository.save(bill);
    }

    public void deleteBill(Long id) {
        Bill bill = getBillById(id);
        billRepository.delete(bill);
    }
}