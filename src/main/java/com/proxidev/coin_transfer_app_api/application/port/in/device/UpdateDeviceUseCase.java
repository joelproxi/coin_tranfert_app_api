package com.proxidev.coin_transfer_app_api.application.port.in.device;

public interface UpdateDeviceUseCase {
	/**
	 * Updates the details of a device associated with a user's account.
	 *
	 * @param userId The ID of the user.
	 * @param deviceId The ID of the device to be updated.
	 * @param deviceDetails The new details for the device.
	 * @return A boolean indicating whether the device was successfully updated.
	 */
	boolean updateDevice(String userId, String deviceId, String deviceDetails);
}
