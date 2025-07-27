package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.repository;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.mapper.DeviceMapper;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;
import com.proxidev.coin_transfer_app_api.domain.device.Device;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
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
		Objects.requireNonNull(id, "Device ID must not be null");
		return deviceJpaRepository.findById(id)
				.map(deviceMapper::toDomain)
				.or(Optional::empty);
	}

	@Override
	public Device update(Device device) {
		return null;
	}

	@Override
	public List<Device> findByUserId(UUID userId) {
		Objects.requireNonNull(userId, "Device ID must not be null");
		return deviceJpaRepository.findByUserId(userId)
				.stream().map(deviceMapper::toDomain).toList();
	}

	@Override
	public void deleteById(String id) {
		Objects.requireNonNull(id, "Device ID must not be null");
		if (!deviceJpaRepository.existsById(id)) {
			throw new IllegalArgumentException("Device not found with ID: " + id);
		}
		deviceJpaRepository.deleteById(id);

	}

	@Override
	public Optional<Device> findByPublicKey(String publicKey) {
		Objects.requireNonNull(publicKey, "Public Key must not be null");
		return deviceJpaRepository.findByPublicKey(publicKey)
				.map(deviceMapper::toDomain)
				.or(Optional::empty);
	}

	@Override
	public void updateLastSeenAt(String deviceId) {
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		var device = deviceJpaRepository.findById(deviceId)
				.orElseThrow(() -> new IllegalArgumentException("Device not found with ID: " + deviceId));
		device.setLastSeenAt(LocalDateTime.now());
		deviceJpaRepository.save(device);
	}

	@Override
	public Optional<Device> findByUserIdAndDeviceId(String userId, String deviceId) {
		Objects.requireNonNull(userId, "Device ID must not be null");
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		return deviceJpaRepository.findByUserIdAndDeviceId(userId, deviceId)
				.map(deviceMapper::toDomain)
				.or(Optional::empty);
	}

	@Override
	public List<Device> findAll(int page, int size, UUID userId) {
		Objects.requireNonNull(userId, "Device ID must not be null");
		Pageable pageable = PageRequest.of(page, size);
		var devices = deviceJpaRepository.findAllByUserId(userId, pageable);
		return devices.stream().map(deviceMapper::toDomain).toList();
	}
}
