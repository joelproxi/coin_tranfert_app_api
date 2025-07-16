package com.proxidev.coin_transfer_app_api.core.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
    private UUID id;
    private Double balance;
    private String currency;
    private UUID userId;
}
