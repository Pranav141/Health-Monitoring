# Health Monitoring of APIs

## Overview
This project is a Spring Boot application for monitoring the health of APIs. APIs can be dynamically added with their method, headers, and body, and are stored in the API Master table. The application periodically checks the health of all registered APIs using multi-threading for concurrent execution, and logs the results in an audit table. Failed API responses can trigger Slack alerts (feature-ready for integration).

## Features
- **Dynamic API Registration**: Add APIs with custom method, headers, and body.
- **API Master Table**: Stores all registered APIs.
- **Health Check Endpoint**: `/get-health-score` triggers health checks for all APIs at once.
- **Multi-threaded Execution**: APIs are checked concurrently for faster and more accurate monitoring.
- **Audit Table**: Records response code, timestamp, and latency for each API call.
- **Scheduled Health Checks**: Uses `@Scheduled` annotation to run health checks every 30 minutes automatically.
- **Slack Alerts**: (Feature-ready) Sends alerts when an API fails to respond.

## Installation Guide

### Prerequisites
- Java 8 or higher
- Maven
- (Optional) Slack webhook URL for alert integration

### Steps
1. **Clone the repository**
   ```sh
   git clone <your-repo-url>
   cd healthMonioring
   ```
2. **Configure application properties**
   - Edit `src/main/resources/application.properties` as needed (database, Slack webhook, etc).
3. **Build the project**
   ```sh
   mvn clean install
   ```
4. **Run the application**
   ```sh
   mvn spring-boot:run
   ```
5. **Access Endpoints**
   - Register APIs: `POST /api/register`
   - Trigger health check: `GET /get-health-score`

## Notes
- Multi-threading is used for concurrent API health checks.
- Audit logs are stored for every API call.
- Scheduled health checks run every 30 minutes by default.
- Slack alert integration is available for failed API responses.

## Contributing
Feel free to fork and contribute new features or improvements!

## License
MIT License
