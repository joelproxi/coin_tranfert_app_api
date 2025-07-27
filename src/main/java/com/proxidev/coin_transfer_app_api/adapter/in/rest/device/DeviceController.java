package com.proxidev.coin_transfer_app_api.adapter.in.rest.device;

import com.proxidev.coin_transfer_app_api.adapter.in.rest.device.dto.DeviceRequest;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.mapper.DeviceMapper;
import com.proxidev.coin_transfer_app_api.application.port.in.device.AddDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.device.FindDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.device.UpdateDeviceUseCase;
import com.proxidev.coin_transfer_app_api.domain.device.Device;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/devices")
public class DeviceController {

	private final AddDeviceUseCase addDeviceUseCase;
	private final DeviceMapper deviceMapper;
	private final FindDeviceUseCase findDeviceUseCase;
	private final UpdateDeviceUseCase updateDeviceUseCase;

	public DeviceController(AddDeviceUseCase addDeviceUseCase, DeviceMapper deviceMapper,
	                        FindDeviceUseCase findDeviceUseCase, UpdateDeviceUseCase updateDeviceUseCase) {
		this.addDeviceUseCase = addDeviceUseCase;
		this.deviceMapper = deviceMapper;
		this.findDeviceUseCase = findDeviceUseCase;
		this.updateDeviceUseCase = updateDeviceUseCase;
	}

	// Define your endpoints here, for example:
	@PostMapping
	public ResponseEntity<String> addDevice(@RequestBody DeviceRequest device) {
		var req = deviceMapper.fromRequest(device);
		var result = addDeviceUseCase.addDevice(req);
		var msg = result ? "Device added successfully" : "Failed to add device";
		return new ResponseEntity<>(msg, HttpStatus.CREATED);
	}


}
