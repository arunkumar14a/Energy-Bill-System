package com.ebms.energy_bill_system.Repository;

import com.ebms.energy_bill_system.entity.MeterReading;
import com.ebms.energy_bill_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeterReadingRepository extends JpaRepository<MeterReading,Long> {

    List<MeterReading> findByUser(User user);
}
