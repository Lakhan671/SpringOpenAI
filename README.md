# OpenAI Integration with Spring Boot

This project demonstrates how to integrate OpenAI with a Spring Boot application using Spring AI. It exposes a simple REST API that sends user prompts to an OpenAI model and returns the generated response.

The project is designed as a simple starting point for developers who want to add AI capabilities to Spring Boot applications.

## Technologies

- Java 25
- Spring Boot 4.1.0
- Spring AI 2.0.0
- Spring Web MVC
- Gradle
- OpenAI API

## Prerequisites

Before running the project, ensure you have:

- Java 25
- Gradle
- An OpenAI API key

## Getting Started

### Clone the repository

```bash
git clone git@github.com:Lakhan671/SpringOpenAI.git
cd SpringOpenAI
```

### Configure the OpenAI API Key

Add your API key to `application.properties`:

```properties
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
```

Or use an environment variable:

```properties
spring.ai.openai.api-key=${OPENAI_API_KEY}
```

### Run the application

```bash
./gradlew bootRun
```

The application will start at:

```
http://localhost:8080
```

## Project Structure

```
src
├── main
│   ├── java
│   └── resources
└── test
```
