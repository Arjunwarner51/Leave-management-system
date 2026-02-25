package com.example.leave_management.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "leave_request")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LeaveRequest {

    @Id
    @GeneratedValue
    private Long id;
    @NonNull
    private LocalDate startDate;
    @NonNull
    private LocalDate endDate;

    private String reason;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable=false)
    private User user;

}
