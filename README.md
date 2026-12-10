# Pigeon
## Carrier pigeon - now with API

A self-hosted, channel-agnostic message broker designed to simplify message delivery across multiple communication platforms through a unified REST API.

The project provides a centralized gateway for applications, automated processes, and external systems to deliver messages without implementing platform-specific communication logic.

## Project Status

🚧 **Early development — not production-ready.**

The features described below represent the initial development scope and planned capabilities.

## Features

### Message Ingestion

- Unified REST API for incoming messages.
- Personalized API endpoints for registered users.
- Authentication and authorization of incoming requests.
- Configurable message routing.

### Communication Channels

Initial channel support:

- Telegram
- WhatsApp
- Email

The architecture is intended to support additional communication channels without requiring changes to the core message-processing logic.

### User Management

- Web-based user registration.
- Authentication and personal dashboard.
- Management of authorized senders.
- Management of authorized recipients and destinations.
- Generation and management of personal API endpoints.

### Message Filtering

User-configurable filtering policies, including:

- Media attachments.
- External links.
- Authorized message sources.
- Authorized destinations.

## Use Cases

- Personal notifications and reminders.
- System monitoring and infrastructure alerts.
- Automated application notifications.
- Newsletter distribution.
- Scheduled report delivery.
- Customer report distribution.
- Integration between independent systems and communication platforms.

## Architecture Overview

The system is designed around a modular architecture that separates message ingestion, authorization, filtering, routing, and delivery.

Communication channels are implemented as independent adapters, allowing new integrations to be introduced without tightly coupling the core application to external messaging providers.

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java 25 |
| Application Framework | Spring Boot |
| Database | MariaDB |
| Frontend | React |
| API | REST / JSON |
| WhatsApp Integration | Cobalt |
| Telegram Integration | Telegram Bot API |

## Design Principles

- Channel independence.
- Separation of concerns.
- Extensibility.
- Security by design.
- User-controlled routing and filtering policies.
- Minimal coupling to third-party communication providers.
- Self-hosting capability.

## Responsible Use

This project is intended for legitimate messaging, automation, and notification workflows.

Users are responsible for ensuring that recipients have provided the necessary consent and that their usage complies with applicable privacy, anti-spam, and platform-specific regulations.

## WhatsApp Integration Disclaimer

During the initial development phase, WhatsApp integration relies on **Cobalt**, an unofficial Java library for interacting with WhatsApp.

This integration is not affiliated with, endorsed by, or supported by WhatsApp or Meta.

Using an unofficial integration may violate WhatsApp's terms of service and may result in:

- Temporary or permanent account restrictions.
- Unexpected service interruptions.
- Compatibility issues following platform updates.
- Message delivery failures.

Users assume full responsibility for using this integration and for any resulting consequences.

The project architecture is intended to allow the unofficial integration to be replaced by an official WhatsApp API implementation in the future.

## License

This project is licensed under the Apache License 2.0.

Personal and commercial use, modification, and redistribution
are permitted under the terms of the license.

The software is provided AS IS, without warranty of any kind.
Users and operators assume responsibility for its use,
deployment, and compliance with third-party platform terms.

See [LICENSE](LICENSE) for details.

## Disclaimer and Limitation of Liability

This project is currently under active development and is not intended for production use at this stage.

The software is provided on an **"AS IS"** basis, without warranties or conditions of any kind, either express or implied.

Users, operators, and distributors are solely responsible for:

- Deployment, configuration, operation, and maintenance.
- Security, privacy, and protection of personal data.
- Compliance with applicable laws and third-party platform terms.
- Obtaining the necessary consent from message recipients.
- Any services provided to their own customers or other third parties.
- Any consequences arising from the use of unofficial third-party integrations, including Cobalt.

The project owner and contributors assume no responsibility for services operated by third parties using this software.

To the maximum extent permitted by applicable law, the project owner and contributors shall not be liable for any direct, indirect, incidental, special, or consequential damages arising from the use, distribution, or operation of this software.

Use at your own risk.
