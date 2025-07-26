package com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.UUID;

@Entity
@Table(name = "devices")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DeviceEntity {
	@Id
	@Column(nullable = false, unique = true, updatable = false)
	private UUID deviceId;

	@Column(nullable = false, unique = true, updatable = true)
	private String publicKey;

	private String deviceOs;

	@Column(nullable = false, updatable = false)
	private UUID userId;

	@Column(nullable = false, updatable = true)
	private Boolean isActive = true;

	@Column(nullable = false, updatable = false)
	@CreationTimestamp
	private String registeredAt;

	@Column(nullable = false, updatable = true)
	@UpdateTimestamp
	private String lastSeenAt;
}
