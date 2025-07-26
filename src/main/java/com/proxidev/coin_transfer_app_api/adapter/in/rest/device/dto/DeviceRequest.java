package com.proxidev.coin_transfer_app_api.adapter.in.rest.device.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record DeviceRequest(
		@NotNull(message = "User cannot be null") UUID userId,
		@NotNull(message = "DeviceId is required") String deviceId,
		String deviceOS,
		@NotNull(message = "PublicKey is required") String publicKey)
 {
}
