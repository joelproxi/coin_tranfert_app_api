package com.proxidev.coin_transfer_app_api.domain.device;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents a device registered in the system.
 * Each device is associated with a user and has a unique identifier.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Device {
	private UUID id;
	private UUID userId;
	private String deviceId;
	private String publicKey;
	private String deviceOs;
	private LocalDateTime registeredAt;
	private LocalDateTime lastSeenAt;
	private boolean isActive;
}
