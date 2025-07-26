package com.proxidev.coin_transfer_app_api.adapter.in.rest.account;

import com.proxidev.coin_transfer_app_api.application.port.in.account.CreateAccountUseCase;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
public class CreateProductController {
	private final CreateAccountUseCase createAccountUseCase;

	public CreateProductController(CreateAccountUseCase createAccountUseCase) {
		this.createAccountUseCase = createAccountUseCase;
	}


}
