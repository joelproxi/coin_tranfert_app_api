package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.transaction.entity.TransactionEntity;


public interface TransactionJpaRepository extends JpaRepository<TransactionEntity, UUID> {
}
