package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.mapper;

import com.proxidev.coin_transfer_app_api.adapter.in.rest.device.dto.DeviceRequest;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.entity.DeviceEntity;
import com.proxidev.coin_transfer_app_api.domain.device.Device;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DeviceMapper {

	public Device toDomain(DeviceEntity entity) {
		if (entity == null) {
			return null;
		}
		return new Device(
				entity.getUserId(),
				entity.getDeviceId(),
				entity.getPublicKey(),
				entity.getDeviceOs(),
				entity.getRegisteredAt(),
				entity.getLastSeenAt(),
				entity.getIsActive()
		);
	}

	public DeviceEntity toEntity(Device device) {
		if (device == null) {
			return null;
		}
		return DeviceEntity.builder()
				.deviceId(device.getDeviceId())
				.publicKey(device.getPublicKey())
				.deviceOs(device.getDeviceOs())
				.userId(device.getUserId())
				.registeredAt(device.getRegisteredAt())
				.lastSeenAt(device.getLastSeenAt())
				.isActive(device.isActive())
				.build();
	}

	public Device fromRequest(DeviceRequest request) {
		if (request == null) {
			return null;
		}
		// Assuming DeviceRequest has the necessary fields to create a Device
		return new  Device(
				request.userId(),
				request.deviceId(),
				request.publicKey(),
				request.deviceOS(),
				LocalDateTime.now(),
				LocalDateTime.now(),
				true
		);
	}
}
