package com.ebms.energy_bill_system.Service;


import com.ebms.energy_bill_system.entity.Bill;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BillCalculationService {

    public double calculateBill(int units){
        double amount = 0;

        if(units < 100){
            amount = units * 3.0;
        } else if(units <= 300){
            amount = (100 * 3.0) + (units - 100) * 5.0;
        } else {
            amount = (100 * 3.0) + (200 * 5.0) + (units - 300) * 7.0;
        }

        return amount;

    }
    public LocalDate calculateDueDate(){
        return LocalDate.now().plusDays(15);
    }
    public double calculateLateFee(double amount, LocalDate dueDate){
        if(LocalDate.now().isAfter(dueDate)){
            return amount * 0.10;
        }
        return 0;
    }
}
