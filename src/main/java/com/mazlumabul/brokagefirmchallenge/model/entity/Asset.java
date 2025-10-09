package com.mazlumabul.brokagefirmchallenge.model.entity;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "assets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;

    private String assetName;

    private Double size;
    private Double usableSize;
}
