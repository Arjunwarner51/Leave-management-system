package com.example.leave_management.service;

import com.example.leave_management.Entity.LeaveStatus;
import com.example.leave_management.Entity.LeaveRequest;
import com.example.leave_management.Entity.LeaveStatus;
import com.example.leave_management.Entity.User;
import com.example.leave_management.repository.LeaveRepository;
import com.example.leave_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class LeaveService {

    private final LeaveRepository leaveRepository;
    private final UserRepository userRepository;

    public String applyLeave(String email, LeaveRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        request.setUser(user);
        request.setStatus(LeaveStatus.PENDING);

        leaveRepository.save(request);
        return "Leave applied successfully";
    }

    public List<LeaveRequest> getPendingLeaves() {
        return leaveRepository.findByStatus(LeaveStatus.PENDING);
    }
    public List<LeaveRequest> getLeavesByUser(String email) {
        return leaveRepository.findByUserEmail(email);
    }


    public String approveLeave(Long id) {
        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.APPROVED);
        leaveRepository.save(leave);

        return "Leave approved successfully";
    }

    public String rejectLeave(Long id) {
        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.REJECTED);
        leaveRepository.save(leave);

        return "Leave rejected successfully";
    }
}
