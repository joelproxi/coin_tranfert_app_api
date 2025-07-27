package com.proxidev.coin_transfer_app_api.application.service.device;

import com.proxidev.coin_transfer_app_api.application.port.in.device.DeleteDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;

import java.util.Objects;

public class DeleteDeviceService implements DeleteDeviceUseCase {
	private final DeviceRepository deviceRepository;

	public DeleteDeviceService(DeviceRepository deviceRepository) {
		this.deviceRepository = deviceRepository;
	}

	@Override
	public boolean deleteDevice(String userId, String deviceId) {
		// Validate input parameters
		Objects.requireNonNull(deviceId, "Device ID must not be null");
		deviceRepository.findByUserIdAndDeviceId(userId, deviceId)
				.orElseThrow(() -> new IllegalArgumentException("Device not found with ID: " + deviceId + " for User ID: " + userId));
		deviceRepository.deleteById(userId);
		return Boolean.TRUE;
	}
}
