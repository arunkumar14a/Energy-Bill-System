package com.ebms.energy_bill_system.Service;


import com.ebms.energy_bill_system.Repository.BillRepository;
import com.ebms.energy_bill_system.entity.Bill;
import com.ebms.energy_bill_system.entity.MeterReading;
import com.ebms.energy_bill_system.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {


    @Autowired
    private BillRepository billRepository;

    @Autowired
    private BillCalculationService CalculationService;

    public Bill generateBill(User user, MeterReading meterReading) {

        Bill bill = new Bill();
        bill.setUser(user);
        bill.setUnits(meterReading.getUnitsConsumed());
        bill.setAmount(CalculationService.calculateBill(meterReading.getUnitsConsumed()));
        bill.setDueDate(CalculationService.calculateDueDate());
        bill.setStatus("PENDING");
        return billRepository.save(bill);
    }
    public List<Bill> getUserBills(User user) {
        return billRepository.findByUser(user);
    }

    public double getTotalPendingAmount(User user){
        return billRepository.findByUser(user).stream().filter(bill -> "PENDING".equals(bill.getStatus())).mapToDouble(Bill::getAmount).sum();
    }
}
