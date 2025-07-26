package com.proxidev.coin_transfer_app_api.adapter.in.rest.device;

import com.proxidev.coin_transfer_app_api.adapter.in.rest.device.dto.DeviceRequest;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.mapper.DeviceMapper;
import com.proxidev.coin_transfer_app_api.application.port.in.device.AddDeviceUseCase;
import com.proxidev.coin_transfer_app_api.domain.device.Device;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/devices")
public class DeviceController {

	private final AddDeviceUseCase addDeviceUseCase;
	private final DeviceMapper deviceMapper;

	public DeviceController(AddDeviceUseCase addDeviceUseCase, DeviceMapper deviceMapper) {
		this.addDeviceUseCase = addDeviceUseCase;
		this.deviceMapper = deviceMapper;
	}

	// Define your endpoints here, for example:
	@PostMapping
	public ResponseEntity<String> addDevice(@RequestBody DeviceRequest device) {
		// Here you would typically call the addDeviceUseCase to add a device
		// For example:
		// Device device = new Device(...);
		// boolean result = addDeviceUseCase.addDevice(device);

		var req = deviceMapper.fromRequest(device);
		var result = addDeviceUseCase.addDevice(req);
		var msg = result ? "Device added successfully" : "Failed to add device";
		return new ResponseEntity<>(msg, HttpStatus.CREATED);
	}
}
