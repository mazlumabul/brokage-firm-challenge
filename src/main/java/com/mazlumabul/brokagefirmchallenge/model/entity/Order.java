package com.mazlumabul.brokagefirmchallenge.model.entity;

import com.mazlumabul.brokagefirmchallenge.model.enums.OrderStatus;
import com.mazlumabul.brokagefirmchallenge.model.enums.Side;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String assetName;

    @Enumerated(EnumType.STRING)
    private Side orderSide;

    private Double size;
    private Double price;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
