package com.proxidev.coin_transfer_app_api.application.port.out.transaction;

import com.proxidev.coin_transfer_app_api.domain.transaction.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {
	/**
	 * Saves a transaction to the repository.
	 *
	 * @param transaction The transaction to be saved.
	 * @return The saved transaction.
	 */
	Transaction save(Transaction transaction);

	/**
	 * Finds a transaction by its ID.
	 *
	 * @param id The ID of the transaction.
	 * @return The found transaction, or null if not found.
	 */
	Transaction findById(UUID id);

	/**
	 * Deletes a transaction by its ID.
	 *
	 * @param id The ID of the transaction to be deleted.
	 */
	void deleteById(UUID id);

	/**
	 * Updates a transaction in the repository.
	 *
	 * @param transaction The transaction to be updated.
	 * @return The updated transaction.
	 */
	Transaction update(Transaction transaction);

	/**
	 * Checks if a transaction exists by its ID.
	 *
	 * @param id The ID of the transaction.
	 * @return True if the transaction exists, false otherwise.
	 */
	boolean existsById(UUID id);

	List<Transaction> findBySender(UUID senderId);

	/**
	 * Finds a transaction by sender and receiver IDs.
	 *
	 * @param senderId The ID of the sender.
	 * @param receiverId The ID of the receiver.
	 * @return A List containing the transaction if found, or empty if not found.
	 */
	List<Transaction> findByReceiver(UUID senderId, UUID receiverId);

	/**
	 * Finds all transactions associated with a user.
	 *
	 * @param page The page number for pagination.
	 * @param size The number of transactions per page.
	 * @param userId The ID of the user whose transactions are to be found.
	 * @return A list of transactions associated with the user.
	 */
	List<Transaction> findAllByUser(int page, int size, UUID userId);

	List<Transaction> findAllByCountry(int page, int size, String countryCode);

	List<Transaction> unsyncedList();


}
