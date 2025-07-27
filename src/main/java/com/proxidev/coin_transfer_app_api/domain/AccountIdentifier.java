package com.proxidev.coin_transfer_app_api.domain;

import java.util.UUID;

public record AccountIdentifier(
		UUID accountId,
		String phone,
		String qrCode
) {

	public AccountIdentifier {
		if (accountId == null && (phone == null || qrCode == null)) {
			throw new IllegalArgumentException("Either accountId or both phone and qrCode must be provided");
		}
	}

	public String toString() {
		return "AccountIdentifier{" +
				"accountId=" + accountId +
				", phone='" + phone + '\'' +
				", qrCode='" + qrCode + '\'' +
				'}';
	}
}
