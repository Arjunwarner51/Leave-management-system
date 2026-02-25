package com.example.leave_management.controller;

import org.springframework.http.ResponseEntity;

import com.example.leave_management.Entity.LeaveRequest;
import com.example.leave_management.Entity.LeaveStatus;
import com.example.leave_management.service.LeaveService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping("/apply")
    public ResponseEntity<String> applyLeave(
            @RequestBody LeaveRequest request,
            Authentication authentication) {

        String email = authentication.getName();
        return ResponseEntity.ok(leaveService.applyLeave(email, request));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<LeaveRequest>> getPendingLeaves() {
        return ResponseEntity.ok(leaveService.getPendingLeaves());
    }

    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approveLeave(@PathVariable Long id) {
        return ResponseEntity.ok(leaveService.approveLeave(id));
    }

    @PutMapping("/reject/{id}")
    public ResponseEntity<String> rejectLeave(@PathVariable Long id) {
        return ResponseEntity.ok(leaveService.rejectLeave(id));
    }
    @GetMapping("/my")
    public ResponseEntity<List<LeaveRequest>> getMyLeaves(Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(leaveService.getLeavesByUser(email));
    }

}
