CREATE TABLE transactions
(
    id                     UUID NOT NULL,
    sender_account_id      UUID,
    receiver_account_id    UUID,
    amount                 DECIMAL,
    currency               VARCHAR(255),
    transaction_type       VARCHAR(255),
    tran_status            VARCHAR(255),
    created_at             TIMESTAMP WITHOUT TIME ZONE,
    updated_at             TIMESTAMP WITHOUT TIME ZONE,
    offline                BOOLEAN,
    encrypted_payload      VARCHAR(255),
    initiator_signature    VARCHAR(255),
    counterparty_signature VARCHAR(255),
    initiator_device_id    VARCHAR(255),
    counterparty_device_id VARCHAR(255),
    CONSTRAINT pk_transactions PRIMARY KEY (id)
);