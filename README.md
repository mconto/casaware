# Card payments microservice

## Introduction
You are creating card payment processing microservice. Your current task is to finish implementation of saving payment 
data into Couchbase and communication with account service using HTTP REST calls. Each card has a connected bank account, 
which should be updated every time a payment is being processed. Payments are made with single currency within the service,
therefore the transaction amount is provided as integer.

## Problem statement
Implement `processPayment` method in the `PaymentService` class which should:
1. Save received payment into Couchbase with `PROCESSING` status
2. Send HTTP request to account microservice updating funds available on account connected with the card:
```
URL: {{MICROSERVICE_URL}}/{{CARD_ACCOUNT_NUMBER}} i.e. http://mock-accounts/1234567890
Method: PUT
Body: BalanceUpdateRequestDto
```
3. Interpret the response based on returned status code:
- `200` - Update payment status to `APPROVED` and return its identifier
- `422` - Update payment status to `REJECTED` and throw NotEnoughFundsException
- Other - throw PaymentProcessingException

---
Implement `getAccountPayments` method in `PaymentService` class which should return all payments connected with provided
account number. If account number is not found in Couchbase return empty list.

---
Add required annotations to `Payment` class which would allow it to be persisted in Couchbase.

---
Implement all required methods in `PaymentRepository` class.

---
Return HTTP status 201 (Created) from `processPayment` method in `PaymentController` class when it finishes successfully.

## Hints
- The order of payments in `getAccountPayments` is not important
- Use strong consistency to be sure that always latest data is retrieved
- You are not allowed to modify existing tests, but you are free to add new ones
- To run the tests Couchbase database is required. Therefore, you can push the code to the platform and observe the 
  results there or start `docker-compose.yml` file available in main directory to set up database locally. If you have 
  Docker installed just run `docker compose up`. Remember to set connection string in `CouchbaseConfig` class to 
  `couchbase://localhost` during local tests execution. If you encounter a problem with memory consumption, please make
  sure Docker has at least 2048MB of memory available.