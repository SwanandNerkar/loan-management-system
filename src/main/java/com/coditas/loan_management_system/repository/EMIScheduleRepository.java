package com.coditas.loan_management_system.repository;

import com.coditas.loan_management_system.constants.EMIStatus;
import com.coditas.loan_management_system.model.EMISchedule;
import com.coditas.loan_management_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface EMIScheduleRepository extends JpaRepository<EMISchedule, Long> {

    Optional<EMISchedule> findByUser(User user);

    Optional<List<EMISchedule>> findALLByUser(User user);

    List<EMISchedule> findByEmiStatusNotAndDueDateLessThan(EMIStatus emiStatus, LocalDateTime now);

    List<EMISchedule> findByEmiStatusNotAndDueDateLessThanAndIsFined(EMIStatus emiStatus, LocalDateTime now, boolean b);
}
