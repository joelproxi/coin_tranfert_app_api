package com.proxidev.coin_transfer_app_api.application.service.device;

import com.proxidev.coin_transfer_app_api.application.port.in.account.CreateAccountUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.device.AddDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;
import com.proxidev.coin_transfer_app_api.domain.device.Device;
import lombok.extern.slf4j.Slf4j;

import java.util.Objects;

@Slf4j
public class AddDeviceService implements AddDeviceUseCase {
	private final DeviceRepository deviceRepository;

	public AddDeviceService(DeviceRepository deviceRepository) {
		this.deviceRepository = deviceRepository;
	}

	@Override
	public boolean addDevice(Device device) {
		Objects.requireNonNull(device.getUserId(), "User ID must not be null");
		Objects.requireNonNull(device.getDeviceId(), "Device ID must not be null");
		Objects.requireNonNull(device.getPublicKey(), "Device PublicKey must not be null");

		try {
			var res = deviceRepository.save(device);
			log.info("Device added successfully: <Device id:{} - userId:{}>", device.getDeviceId(), device.getUserId());
			log.info("Device added successfully: <Device id:{} - userId:{}>", res.getDeviceId(), res.getUserId());
			return true;
		} catch (Exception e) {
			// Log the exception if necessary
			log.error("Failed to add device: {}", e.getMessage(), e);
			return false;
		}
	}
}
