package com.proxidev.coin_transfer_app_api.application.port.out.device;

import com.proxidev.coin_transfer_app_api.domain.device.Device;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceRepository {
	/**
	 * Saves the device information.
	 *
	 * @param device the device information to save
	 * @return the saved device information
	 */
	Device save(Device device);

	/**
	 * Finds a device by its ID.
	 *
	 * @param id the ID of the device
	 * @return the found device, or an empty Optional if not found
	 */
	Optional<Device> findById(String id);

	/**
	 * Updates the device information.
	 *
	 * @param device the device information to update
	 * @return the updated device information
	 */
	Device update(Device device);

	List<Device> findByUserId(UUID userId);

	/**
	 * Deletes a device by its ID.
	 *
	 * @param id the ID of the device to delete
	 */
	void deleteById(String id);


	/**
	 * Finds a device by its public key.
	 *
	 * @param publicKey the public key of the device
	 * @return the found device, or an empty Optional if not found
	 */
	Optional<Device> findByPublicKey(String publicKey);


	/**
	 * Updates the last seen timestamp of a device.
	 *
	 * @param deviceId the ID of the device to update
	 */
	void updateLastSeenAt(String deviceId);

	/**
	 * Finds a device by user ID and device ID.
	 *
	 * @param userId the ID of the user
	 * @param deviceId the ID of the device
	 * @return the found device, or an empty Optional if not found
	 */
	Optional<Device> findByUserIdAndDeviceId(String userId, String deviceId);

	List<Device> findAll(int page, int size, UUID userId);
}
