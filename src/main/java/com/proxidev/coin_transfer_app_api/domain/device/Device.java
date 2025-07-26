package com.proxidev.coin_transfer_app_api.domain.device;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents a device registered in the system.
 * Each device is associated with a user and has a unique identifier.
 */
public class Device {
	private String id;
	private UUID userId;
	private String publicKey;
	private LocalDateTime registeredAt;
	private LocalDateTime lastSeenAt;
	private boolean isActive;
}
