package com.proxidev.coin_transfer_app_api.application.port.in.device;

public interface UpdateDeviceUseCase {
	/**
	 * Updates the details of a device associated with a user's account.
	 *
	 * @param userId The ID of the user.
	 * @param deviceId The ID of the device to be updated.
	 * @return A boolean indicating whether the device was successfully updated.
	 */
	boolean updateLastSeenAt(String userId, String deviceId);

	/**
	 * Updates the details of a device associated with a user's account.
	 *
	 * @param userId The ID of the user.
	 * @param deviceId The ID of the device to be updated.
	 * @param publicKey The public key of the device to be updated.
	 * @return A boolean indicating whether the device was successfully updated.
	 */
	boolean updateDevice(String userId, String deviceId, String publicKey);

	boolean toggleActivate(String userId, String deviceId, boolean activate);

}
