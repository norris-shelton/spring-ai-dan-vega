# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Spring Boot application demonstrating Spring AI integration with OpenAI. Uses Spring AI's `ChatClient` for interacting with OpenAI's chat models.

- **Java version:** 25
- **Spring Boot:** 3.5.11
- **Spring AI:** 1.1.2

## Build Commands

```bash
# Build the project
./mvnw clean install

# Run the application
./mvnw spring-boot:run

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=ChatControllerTest

# Run a single test method
./mvnw test -Dtest=ChatControllerTest#testGenerate
```

## Configuration

- API key is stored in `application-local.properties` (gitignored)
- To set up: create `src/main/resources/application-local.properties` with `spring.ai.openai.api-key=your-key`
- Default model: `gpt-4` (configurable in `application.properties`)
- Note: IntelliJ may not inherit shell environment variables; use `application-local.properties` instead

## Spring AI ChatClient Usage

The `ChatClient` uses a fluent API pattern:
```java
chatClient.prompt(message).call().content()
```

**Important patterns:**
- Inject `ChatClient.Builder`, not `ChatClient` directly - Spring AI auto-configures the builder
- Do not use `chatClient.call(message)` directly - this method doesn't exist

```java
public ChatController(ChatClient.Builder chatClientBuilder) {
    this.chatClient = chatClientBuilder.build();
}
```

## OpenAI API Notes

- Spring AI uses the `/v1/chat/completions` endpoint
- Valid models for this endpoint: `gpt-4`, `gpt-4-turbo`, `gpt-3.5-turbo`, `gpt-4o`
- Models like `gpt-4.1` or `gpt-5-nano` use the `/v1/responses` endpoint (not supported by Spring AI)

## Testing

- Integration tests use `@SpringBootTest` with `@AutoConfigureMockMvc`
- Tests call the real OpenAI API - avoid mocking `ChatClient` as it can mask real errors
- Requires valid API key in `application-local.properties` for tests to pass
