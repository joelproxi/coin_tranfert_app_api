package com.proxidev.coin_transfer_app_api.infrastructure.config;

import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.mapper.DeviceMapper;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.repository.DeviceJpaRepository;
import com.proxidev.coin_transfer_app_api.adapter.out.persistence.postgres.device.repository.DeviceRepositoryImpl;
import com.proxidev.coin_transfer_app_api.application.port.in.device.AddDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.device.FindDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.in.device.UpdateDeviceUseCase;
import com.proxidev.coin_transfer_app_api.application.port.out.device.DeviceRepository;
import com.proxidev.coin_transfer_app_api.application.service.device.AddDeviceService;
import com.proxidev.coin_transfer_app_api.application.service.device.FindDeviceService;
import com.proxidev.coin_transfer_app_api.application.service.device.UpdateDeviceService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeviceConfig {

	@Bean
	public DeviceRepository deviceRepository(DeviceJpaRepository deviceJpaRepository, DeviceMapper deviceMapper) {
		return new DeviceRepositoryImpl(deviceJpaRepository, deviceMapper); // Replace with actual implementation
	}

	@Bean
	public AddDeviceUseCase addDeviceUseCase(DeviceRepository deviceRepository) {
		return new AddDeviceService(deviceRepository); // Replace with actual implementation
	}

	@Bean
	public UpdateDeviceUseCase updateDeviceUseCase(DeviceRepository deviceRepository) {
		return new UpdateDeviceService(deviceRepository); // Replace with actual implementation
	}

	@Bean
	public FindDeviceUseCase findDeviceUseCase(DeviceRepository deviceRepository) {
		return new FindDeviceService(deviceRepository); // Replace with actual implementation
	}
}
