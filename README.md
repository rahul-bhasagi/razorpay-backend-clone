Razorpay Backend Clone

A scalable payment gateway backend clone inspired by Razorpay, built with Java 17, Spring Boot, PostgreSQL, and Apache Kafka.

📌 Project Overview

This repository houses the core backend services simulating an online payment gateway ecosystem. The project models real-world transactional workflows, including merchant authentication, order generation, payment processing, asynchronous event streaming via Kafka, and webhook notifications.

✨ Key Features & Architecture Milestones

• [x] Entity & Database Schema Design: Domain entities (Merchant, Order, Payment, Vault) and relational mappings in PostgreSQL.
• [x] Repository Layer: Spring Data JPA repositories with custom query methods.
• [x] Service Layer & Payment Orchestration:
	• Merchant sign-up, onboarding, and app user management.
	• Order creation logic with idempotency checks.
	• Payment processing and transaction state transition engine.
	• HMAC signature verification and validation rules.
• [x] Controller Layer & REST APIs: Secured REST endpoints for merchants, orders, and payments with global exception handling.
• [x] Event Streaming & Webhooks (Apache Kafka): Kafka producers and consumers for asynchronous transaction event publishing and webhook delivery.
• [x] Testing Suite: Unit and integration tests using JUnit 5, Mockito, MockMvc, and Testcontainers.

🛠️ Tech Stack

• Language: Java 17
• Framework: Spring Boot 3.x (Spring Web, Spring Data JPA, Spring Security)
• Database: PostgreSQL
• Messaging & Streaming: Apache Kafka
• Build Tool: Maven
• Security: JWT & Role-Based Access Control (RBAC)
• Testing: JUnit 5, Mockito, Testcontainers

🏗️ Project Architecture

Show Code
Download diagram SVG