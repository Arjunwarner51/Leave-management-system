package com.example.leave_management.repository;

import com.example.leave_management.Entity.LeaveRequest;
import com.example.leave_management.Entity.LeaveStatus;
import com.example.leave_management.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<LeaveRequest,Long> {
    List<LeaveRequest> findByUser(User user);
    List<LeaveRequest> findByStatus(LeaveStatus status);
    List<LeaveRequest> findByUserEmail(String email);

}
