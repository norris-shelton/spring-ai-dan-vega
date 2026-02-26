# Spring AI OpenAI Tutorial

A Spring Boot application demonstrating Spring AI integration with OpenAI, based on Dan Vega's tutorial.

## Prerequisites

- Java 25
- Maven
- OpenAI API key

## Setup

1. Create `src/main/resources/application-local.properties` with your API key:
   ```properties
   spring.ai.openai.api-key=your-openai-api-key
   ```

2. Build the project:
   ```bash
   ./mvnw clean install
   ```

3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

## Usage

The application exposes a single endpoint:

```
GET /dad-jokes?message={prompt}
```

Example:
```bash
curl "http://localhost:8080/dad-jokes"
curl "http://localhost:8080/dad-jokes?message=Tell%20me%20a%20programming%20joke"
```

## Configuration

Configuration is in `application.properties`:

| Property | Description | Default |
|----------|-------------|---------|
| `spring.ai.openai.api-key` | OpenAI API key | Required |
| `spring.ai.openai.chat.options.model` | Model to use | `gpt-4` |

## Tech Stack

- Spring Boot 3.5.11
- Spring AI 1.1.2
- OpenAI GPT-4
# spring-ai-dan-vega
