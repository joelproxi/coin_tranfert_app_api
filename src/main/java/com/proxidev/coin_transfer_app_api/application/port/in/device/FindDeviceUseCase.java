package com.proxidev.coin_transfer_app_api.application.port.in.device;

import com.proxidev.coin_transfer_app_api.domain.device.Device;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FindDeviceUseCase {

	/**
	 * Finds a device by its public key.
	 *
	 * @param userId The ID of the user.
	 * @param publicKey The public key of the device to be found.
	 * @return A Optional Device indicating whether the device was found.
	 */
	Optional<Device> findDeviceByPublicKey(String userId, String publicKey);

	/**
	 * Finds a device by its user ID.
	 *
	 * @param userId The ID of the user.
	 * @return A Optional Device indicating whether the device was found.
	 */
	Optional<Device> findDeviceByUserId(String userId);

	/**
	 * Finds a device by its ID.
	 *
	 * @param deviceId The ID of the device to be found.
	 * @return A Optional Device indicating whether the device was found.
	 */
	Optional<Device> findDeviceById(String deviceId);

	/**
	 * Finds all devices associated with a user.
	 *
	 * @param page The page number for pagination.
	 * @param size The number of devices per page.
	 * @param userId The ID of the user whose devices are to be found.
	 * @return A list of devices associated with the user.
	 */
	List<Device> findAllDevice(int page, int size, UUID userId);
}
