package com.proxidev.coin_transfer_app_api.application.port.in.device;

import com.proxidev.coin_transfer_app_api.domain.device.Device;

public interface AddDeviceUseCase {
	/**
	 * Adds a device to the user's account.
	 *
	 * @param device The ID of the user.
	 * @return A boolean indicating whether the device was successfully added.
	 */
	boolean addDevice(Device device);
}
