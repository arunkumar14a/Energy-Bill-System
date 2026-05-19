package com.ebms.energy_bill_system.Repository;

import com.ebms.energy_bill_system.entity.Bill;
import com.ebms.energy_bill_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill,Long> {

    List<Bill> findByUser(User user);
    List<Bill> findByStatus(String status);
}
