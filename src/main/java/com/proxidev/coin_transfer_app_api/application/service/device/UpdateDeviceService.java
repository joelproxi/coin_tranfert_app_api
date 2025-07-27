package com.proxidev.coin_transfer_app_api.application.service.device;

import com.proxidev.coin_transfer_app_api.application.port.in.device.UpdateDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;

import java.time.LocalDateTime;
import java.util.Objects;

public class UpdateDeviceService implements UpdateDeviceUseCase {
	private final DeviceRepository deviceRepository;

	public UpdateDeviceService(DeviceRepository deviceRepository) {
		this.deviceRepository = deviceRepository;
	}

	@Override
	public boolean updateLastSeenAt(String userId, String deviceId) {
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		Objects.requireNonNull(userId, "User ID must not be null");
		var device = deviceRepository.findByUserIdAndDeviceId(userId, deviceId).orElseThrow(
				() -> new IllegalArgumentException("Device not found with ID: " + deviceId + " for User ID: " + userId)
		);
		device.setLastSeenAt(LocalDateTime.now());
		deviceRepository.save(device);
		return Boolean.TRUE;
	}

	@Override
	public boolean updateDevice(String userId, String deviceId, String publicKey) {
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		Objects.requireNonNull(userId, "User ID must not be null");
		Objects.requireNonNull(publicKey, "Public Key must not be null");
		var device = deviceRepository.findByUserIdAndDeviceId(userId, deviceId).orElseThrow(
				() -> new IllegalArgumentException("Device not found with ID: " + deviceId + " for User ID: " + userId)
		);
		device.setPublicKey(publicKey);
		deviceRepository.save(device);
		return Boolean.TRUE;
	}

	@Override
	public boolean toggleActivate(String userId, String deviceId, boolean activate) {
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		Objects.requireNonNull(userId, "User ID must not be null");
		var device = deviceRepository.findByUserIdAndDeviceId(userId, deviceId).orElseThrow(
				() -> new IllegalArgumentException("Device not found with ID: " + deviceId + " for User ID: " + userId)
		);
		device.setActive(activate);
		deviceRepository.save(device);
		return Boolean.TRUE;
	}
}
