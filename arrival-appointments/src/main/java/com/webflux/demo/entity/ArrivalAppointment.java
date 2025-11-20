package com.webflux.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "arrivals")
public class ArrivalAppointment {
    @Id
    private Integer id;
    private String dateTime;
    private Integer userId;
}
