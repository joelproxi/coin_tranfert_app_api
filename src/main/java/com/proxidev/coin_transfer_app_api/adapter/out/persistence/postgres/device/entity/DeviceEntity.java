package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "devices")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DeviceEntity {
	@Id
	@Column(nullable = false, unique = true, updatable = false)
	private String deviceId;

	@Column(nullable = false, unique = true, updatable = true)
	private String publicKey;

	private String deviceOs;

	@Column(nullable = false, updatable = false)
	private UUID userId;

	@Column(nullable = false, updatable = false)
	@CreationTimestamp
	private LocalDateTime registeredAt;

	@Column(nullable = false, updatable = true)
	@UpdateTimestamp
	private LocalDateTime lastSeenAt;

	@Column(nullable = false, updatable = true)
	@Builder.Default
	private Boolean isActive = true;
}
