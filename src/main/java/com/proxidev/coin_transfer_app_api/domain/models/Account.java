package com.proxidev.coin_transfer_app_api.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
    private UUID id;
    private Double amount;
    private String currency;
    private UUID userId;
}
