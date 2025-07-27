package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.repository;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.entity.DeviceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface DeviceJpaRepository extends JpaRepository<DeviceEntity, String> {
	Optional<DeviceEntity> findByDeviceId(String deviceId);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId AND d.deviceId = :deviceId")
	Optional<DeviceEntity> findByUserIdOrDeviceId(@Param("userId") String userId, @Param("deviceId") String deviceId);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId AND d.publicKey = :publicKey")
	Optional<DeviceEntity> findByUserIdAndPublicKey(@Param("userId") String userId, @Param("publicKey") String publicKey);

	@Query("SELECT d FROM DeviceEntity d WHERE d.publicKey = :publicKey")
	Optional<DeviceEntity> findByPublicKey(@Param("publicKey") String publicKey);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId")
	List<DeviceEntity> findByUserId(@Param("userId") UUID userId);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId AND d.deviceId = :deviceId")
	Optional<DeviceEntity> findByUserIdAndDeviceId(@Param("userId") String userId, @Param("userID") String deviceId);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId")
	Page<DeviceEntity> findAllByUserId(@Param("userId") UUID userId, Pageable pageable);
}
