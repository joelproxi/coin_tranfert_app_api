package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.repository;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.mapper.DeviceMapper;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;
import com.proxidev.coin_transfer_app_api.domain.device.Device;

import java.util.Optional;
import java.util.UUID;

public class DeviceRepositoryImpl implements DeviceRepository {
	private final DeviceJpaRepository deviceJpaRepository;
	private final DeviceMapper deviceMapper;

	public DeviceRepositoryImpl(DeviceJpaRepository deviceJpaRepository, DeviceMapper deviceMapper) {
		this.deviceJpaRepository = deviceJpaRepository;
		this.deviceMapper = deviceMapper;
	}

	@Override
	public Device save(Device device) {
		if (device == null) {
			throw new IllegalArgumentException("Device cannot be null");
		}
		var entity = deviceMapper.toEntity(device);
		var savedEntity = deviceJpaRepository.save(entity);
		return deviceMapper.toDomain(savedEntity);
	}

	@Override
	public Optional<Device> findById(String id) {
		return Optional.empty();
	}

	@Override
	public Device update(Device device) {
		return null;
	}

	@Override
	public Optional<Device> findByUserId(UUID userId) {
		return Optional.empty();
	}

	@Override
	public void deleteById(String id) {

	}

	@Override
	public Optional<Device> findByPublicKey(String publicKey) {
		return Optional.empty();
	}

	@Override
	public void updateLastSeenAt(String deviceId) {

	}

	@Override
	public Optional<Device> findByUserIdAndDeviceId(String userId, String deviceId) {
		return Optional.empty();
	}
}
