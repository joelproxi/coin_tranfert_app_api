package com.proxidev.coin_transfer_app_api.application.port.in.device;

public interface DeleteDeviceUseCase {
	/**
	 * Deletes a device from the user's account.
	 *
	 * @param userId The ID of the user.
	 * @param deviceId The ID of the device to be deleted.
	 * @return A boolean indicating whether the device was successfully deleted.
	 */
	boolean deleteDevice(String userId, String deviceId);
}
