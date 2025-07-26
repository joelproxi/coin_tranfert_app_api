package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.entity.repository;

import com.proxidev.coin_transfer_app_api.domain.device.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceJpaRepository extends JpaRepository<Device, String> {
	Optional<Device> findByDeviceId(String deviceId);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId AND d.deviceId = :deviceId")
	Optional<Device> findByUserIdOrDeviceId(@Param("userId") String userId, @Param("deviceId") String deviceId);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId AND d.publicKey = :publicKey")
	Optional<Device> findByUserIdAndPublicKey(@Param("userId") String userId, @Param("publicKey") String publicKey);

	@Query("SELECT d FROM DeviceEntity d WHERE d.publicKey = :publicKey")
	Optional<Device> findByPublicKey(@Param("publicKey") String publicKey);

	@Query("SELECT d FROM DeviceEntity d WHERE d.userId = :userId")
	List<Device> findByUserId(String userId);
}
