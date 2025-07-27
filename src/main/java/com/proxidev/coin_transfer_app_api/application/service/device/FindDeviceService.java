package com.proxidev.coin_transfer_app_api.application.service.device;

import com.proxidev.coin_transfer_app_api.application.port.in.device.FindDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;
import com.proxidev.coin_transfer_app_api.domain.device.Device;
import org.webjars.NotFoundException;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class FindDeviceService implements FindDeviceUseCase {
	private final DeviceRepository deviceRepository;

	public FindDeviceService(DeviceRepository deviceRepository) {
		this.deviceRepository = deviceRepository;
	}

	@Override
	public Optional<Device> findDeviceByPublicKey(String userId, String publicKey) {
		Objects.requireNonNull(userId, "User ID must not be null");
		Objects.requireNonNull(publicKey, "Public Key must not be null");
		var device = deviceRepository.findByPublicKey(publicKey).orElseThrow(
				() -> new NotFoundException("Device not found with Public Key: " + publicKey)
		);
		return Optional.of(device);
	}

	@Override
	public Optional<Device> findDeviceByUserId(String userId) {
		return Optional.empty();
	}

	@Override
	public Optional<Device> findDeviceById(String deviceId) {
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		var device = deviceRepository.findById(deviceId)
				.orElseThrow(() -> new NotFoundException("Device not found with ID: " + deviceId));;
		return Optional.of(device);
	}

	@Override
	public List<Device> findAllDevice(int page, int size, UUID userId) {
		Objects.requireNonNull(userId, "User ID must not be null");

		var devices = deviceRepository.findAll(page, size, userId);
		return List.of();
	}
}
