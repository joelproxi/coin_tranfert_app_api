package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.repository;

import java.util.Optional;
import java.util.UUID;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.account.entity.AccountEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountJpaRepository extends JpaRepository<AccountEntity, UUID> {
	@Query("SELECT a FROM AccountEntity a WHERE a.userId = :userId OR a.accountNumber = :query")
	Optional<AccountEntity> findByUserIdOrNumber(@Param("userId") UUID userId, @Param("query") String query);

	@Query("SELECT a FROM AccountEntity a WHERE a.userId = :userId OR a.accountNumber LIKE %:query%")
	Optional<AccountEntity> findByUserIdOrAccountNumberContaining(@Param("userId") UUID userId, @Param("query") String accountNumber);

	@Query("SELECT a FROM  AccountEntity a WHERE a.isActive = :active")
	Page<AccountEntity> findByIsActive(Pageable pageable, Boolean active);

	@Query("SELECT a FROM AccountEntity a WHERE a.isLocked =: locked")
	Page<AccountEntity> findByLocked(Pageable pageable, boolean locked);
}
