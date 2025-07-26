package com.proxidev.coin_transfer_app_api.application.port.in.device;

public interface AddDeviceUseCase {
	/**
	 * Adds a device to the user's account.
	 *
	 * @param userId The ID of the user.
	 * @param deviceId The ID of the device to be added.
	 * @return A boolean indicating whether the device was successfully added.
	 */
	boolean addDevice(String userId, String deviceId);
}
