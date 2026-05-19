package com.ebms.energy_bill_system.Controller;


import com.ebms.energy_bill_system.Repository.BillRepository;
import com.ebms.energy_bill_system.Service.BillCalculationService;
import com.ebms.energy_bill_system.Service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {


    @Autowired
    private BillService billService;

    @Autowired
    private BillCalculationService CalculationService;

    public ResponseEntity<Map<String, Object>> calculateBill(@RequestParam int units){

        double amount = CalculationService.calculateBill(units);
        double lateFee = CalculationService.calculateLateFee(amount, CalculationService.calculateDueDate());

        Map<String, Object> response = new HashMap<>();
        response.put("units", units);
        response.put("amount", amount);
        response.put("dueDate", CalculationService.calculateDueDate());
        response.put("lateFee", lateFee);
        response.put("toatalPayable", amount + lateFee);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/tariff")
    public ResponseEntity<Map<String, String>> getTariff(){
        Map<String, String> tariff = new HashMap<>();
        tariff.put("0-100 units", "₹3 per unit");
        tariff.put("101-300 units", "₹5 per unit");
        tariff.put("300+ units", "₹7 per unit");
        tariff.put("late fee", "10% after due date");

        return ResponseEntity.ok(tariff);
    }
}
