# 🤖 Mirza's-AI — Intelligent RAG Chat Assistant

### Spring AI Powered | Secure Authentication | Retrieval-Augmented Generation | Microservices Architecture

**Mirza's-AI** is an intelligent AI-powered chat application built using Java 21, Spring Boot, and Spring AI. It provides an interactive conversational experience where authenticated users can communicate with an AI assistant, maintain their conversation history, and work towards document-based knowledge retrieval through Retrieval-Augmented Generation (RAG).

The application integrates Groq's LLM API for AI-powered conversations, Ollama for local embedding generation, PostgreSQL with pgvector for vector storage, and Apache Kafka for asynchronous communication with the Notification Service.

Our goal is to build an extensible AI assistant that combines conversational intelligence, secure user management, persistent chat history, and personalized document-based knowledge retrieval.

---

## ✨ Key Features

### 🔐 1. Secure Authentication & Authorization

- User registration and login.
- JWT-based authentication and authorization.
- Secure password handling.
- Email-based OTP verification during user registration.
- OTP-based email verification workflow.
- Forgot-password and password recovery workflow.
- Google OAuth2 authentication integration.

### 💬 2. Intelligent AI Chat Assistant

- Interactive conversations with Mirza's-AI.
- AI-powered responses using Spring AI.
- Groq API integration for LLM-based text generation.
- Natural language-based user interaction.
- Chat prompt processing.
- Streaming AI responses for a responsive conversational experience.

### 📚 3. Retrieval-Augmented Generation (RAG)

The application includes the foundational RAG configuration to support document-based AI conversations.

Current RAG technology foundation:

- Spring AI integration.
- Ollama-based local embedding generation.
- `nomic-embed-text` embedding model.
- PostgreSQL with pgvector extension.
- Vector storage configuration.
- Similarity-based document retrieval foundation.

**Future RAG Development:**

The RAG module is designed to evolve into a complete document intelligence system.

Planned capabilities include:

- [ ] PDF document ingestion and extraction.
- [ ] Word document ingestion.
- [ ] Document chunking and text preprocessing.
- [ ] Embedding generation and vector indexing.
- [ ] Semantic similarity search.
- [ ] Metadata-based document filtering.
- [ ] Context-aware AI responses.
- [ ] Document-specific conversational retrieval.
- [ ] Multi-document knowledge management.
- [ ] Source references and document citations.
- [ ] User-specific document collections.

### 🗂️ 4. Persistent Chat History

- Maintain individual user conversation history.
- Persist conversations in PostgreSQL.
- Retrieve previous chat messages.
- Support multiple independent conversations per user.
- Associate conversation data with authenticated users.
- Build a ChatGPT-like conversational experience.

### 📨 5. Kafka Producer Integration

The application integrates Apache Kafka for asynchronous communication with the Notification Service.

Current integration:

- Kafka producer configuration.
- OTP notification event publishing.
- `OtpNotificationDto` message exchange.
- Decoupled communication between AuthChat and Notification Service.

This architecture allows notification processing to remain independent of the core authentication workflow.

---

## 🏗️ System Architecture

Mirza's-AI follows a microservices-oriented architecture with independent authentication/chat and notification responsibilities.

```mermaid
flowchart TD
    A[Angular Frontend] --> B[AuthChat Service]

    B --> C[JWT Authentication]
    B --> D[Spring AI ChatClient]

    D --> E[Groq LLM API]

    B --> F[RAG Module]
    F --> G[Ollama Embeddings]
    G --> H[(PostgreSQL + pgvector)]

    B --> I[(PostgreSQL)]
    I --> J[Chat History]

    B -->|Kafka Producer| K[Apache Kafka]
    K -->|OTP Event| L[Notification Service]
    L --> M[Email Delivery]
```

### Architecture Responsibilities

| Component | Responsibility |
|---|---|
| Angular Frontend | User interface and AI chat interaction |
| AuthChat Service | Authentication, AI conversations and RAG |
| Spring Security | Authentication and authorization |
| JWT | Secure API access |
| Spring AI | AI model and RAG integration |
| Groq API | LLM-based response generation |
| Ollama | Local embedding generation |
| PostgreSQL | Persistent application data |
| pgvector | Vector storage and similarity search |
| Apache Kafka | Asynchronous event communication |
| Notification Service | OTP email notifications |

---

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Backend development |
| Spring Boot | Application framework |
| Spring AI | AI and RAG integration |
| Spring Security | Authentication and authorization |
| JWT | Stateless authentication |
| Google OAuth2 | Social authentication |
| Spring Data JPA | Database persistence |
| PostgreSQL | Relational database |
| pgvector | Vector database capabilities |
| Groq API | LLM inference |
| Ollama | Local embedding model |
| Nomic Embed Text | Text embedding generation |
| Apache Kafka | Event-driven communication |
| Maven | Dependency management |
| Angular | Frontend development |
| Git & GitHub | Version control |

---

## 📂 Project Structure

```text
mirzas-ai-rag-chat-model/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       └── MySpringAi/
│   │   │           │
│   │   │           ├── config/
│   │   │           │   ├── SecurityConfig.java
│   │   │           │   ├── JwtConfig.java
│   │   │           │   └── KafkaProducerConfig.java
│   │   │           │
│   │   │           ├── controller/
│   │   │           │   ├── AuthController.java
│   │   │           │   └── ChatController.java
│   │   │           │
│   │   │           ├── service/
│   │   │           │   ├── AuthService.java
│   │   │           │   ├── JwtService.java
│   │   │           │   └── ChatService.java
│   │   │           │
│   │   │           ├── model/
│   │   │           ├── repository/
│   │   │           ├── dto/
│   │   │           ├── kafka/
│   │   │           └── rag/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

*Note: This is a suggested logical structure. Adapt package and class names to match the actual implementation.*

---

## ⚙️ Prerequisites

Before running the application, ensure you have:

- Java JDK 21.
- Apache Maven or Maven Wrapper.
- PostgreSQL 18 or a compatible PostgreSQL version.
- pgvector PostgreSQL extension.
- Ollama installed locally.
- Apache Kafka 4.x.
- Groq API account and API key.
- Google OAuth2 credentials (if using Google login).
- IntelliJ IDEA or another Java IDE.

---

## 🔧 Application Configuration

The application uses Spring Boot externalized configuration to keep sensitive credentials separate from source code.

### Environment Variables

Configure the following variables in your local development environment:

| Variable | Description |
|---|---|
| `SERVER_APPLICATION_NAME` | Spring Boot application name |
| `SERVER_PORT` | Application server port |
| `DB_URL` | PostgreSQL connection URL |
| `DB_USERNAME` | Database username |
| `DB_PASSWORD` | Database password |
| `GROQ_API_KEY` | Groq API authentication key |
| `GROQ_MODEL` | Groq chat model |
| `GOOGLE_CLIENT_ID` | Google OAuth2 client ID |
| `GOOGLE_CLIENT_SECRET` | Google OAuth2 client secret |
| `JWT_SECRET` | JWT signing secret |
| `KAFKA_BOOTSTRAP_SERVERS` | Kafka broker address |
| `OLLAMA_BASE_URL` | Local Ollama server URL |

### Example application.properties

```properties
spring.application.name=${SERVER_APPLICATION_NAME:authChat-service}
server.port=${SERVER_PORT:8080}

# PostgreSQL
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

# Groq LLM
spring.ai.openai.base-url=https://api.groq.com/openai
spring.ai.openai.api-key=${GROQ_API_KEY}
spring.ai.openai.chat.options.model=${GROQ_MODEL}

# Ollama Embeddings
spring.ai.ollama.base-url=${OLLAMA_BASE_URL:http://localhost:11434}
spring.ai.ollama.embedding.options.model=nomic-embed-text

# Kafka
spring.kafka.bootstrap-servers=${KAFKA_BOOTSTRAP_SERVERS:localhost:9092}
```

*Keep your existing JWT, OAuth2, pgvector, JPA, multipart and other Spring AI configuration properties as required by your implementation.*

**Security:** Never commit actual credentials or secret configuration files to GitHub.

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/mirzas-ai-rag-chat-model.git
```

### 2. Navigate to the project

```bash
cd mirzas-ai-rag-chat-model
```

### 3. Configure PostgreSQL

Create the database:

```sql
CREATE DATABASE mirzas_ai;
```

Enable pgvector:

```sql
CREATE EXTENSION IF NOT EXISTS vector;
```

Configure the database credentials using environment variables.

### 4. Configure Ollama

Install Ollama and download the embedding model:

```bash
ollama pull nomic-embed-text
```

Start the Ollama service:

```bash
ollama serve
```

### 5. Configure Apache Kafka

Start your Kafka broker and ensure that the configured bootstrap server is accessible.

Example:

```properties
KAFKA_BOOTSTRAP_SERVERS=localhost:9092
```

### 6. Configure Groq API

Generate an API key through the Groq developer platform and configure:

```properties
GROQ_API_KEY=your_groq_api_key
GROQ_MODEL=your_model_name
```

### 7. Configure environment variables

Set all required database, JWT, Groq, OAuth2 and Kafka variables before running the application.

### 8. Build the application

For Windows:

```powershell
.\mvnw.cmd clean install
```

For Linux/macOS:

```bash
./mvnw clean install
```

### 9. Run the application

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

For Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application will start on the configured server port.

---

## 🔑 Authentication Workflow

Mirza's-AI uses Spring Security and JWT to secure application endpoints.

### User Registration

1. User submits registration details.
2. An OTP verification request is initiated.
3. AuthChat Service publishes an OTP notification event to Kafka.
4. Notification Service consumes the event and sends the verification email.
5. User submits the received OTP.
6. The verification process validates the OTP.
7. The user account is created after successful verification.

### User Login

1. User submits login credentials.
2. Spring Security validates the credentials.
3. JWT is generated after successful authentication.
4. The client uses the JWT to access protected endpoints.

### Forgot Password

1. User requests password recovery.
2. OTP is generated and delivered through the notification workflow.
3. User verifies the OTP.
4. Password recovery is processed after successful verification.

---

## 🤖 AI Chat Workflow

1. Authenticated user submits a message.
2. The request reaches the Chat API.
3. Spring AI ChatClient processes the prompt.
4. Groq LLM generates an AI response.
5. The response is streamed or returned to the frontend, depending on the endpoint.
6. Conversation messages are persisted in PostgreSQL.
7. Users can retrieve their previous conversations.

---

## 📚 RAG Development Roadmap

The current implementation establishes the initial RAG infrastructure. Future development will focus on making Mirza's-AI a document-aware personal knowledge assistant.

| Feature | Status |
|---|---|
| Spring AI integration | Foundation configured |
| Groq chat model | Integrated |
| Ollama embedding model | Configured |
| PostgreSQL pgvector | Configured |
| Document upload | Planned |
| PDF and Word parsing | Planned |
| Text chunking | Planned |
| Vector indexing pipeline | Planned |
| Semantic retrieval | Planned |
| Context-aware document chat | Planned |
| Multi-document RAG | Planned |
| Source citations | Planned |

---

## 🔒 Security Best Practices

- JWT-based authentication for protected endpoints.
- Secure password storage.
- Email OTP verification.
- Externalized application credentials.
- No API keys or database passwords in Git.
- Environment-based configuration.
- User-specific conversation access.
- Secure Kafka communication for production deployments.

---

## 🔮 Future Enhancements

Our vision is to evolve Mirza's-AI into a complete intelligent assistant.

- [ ] Complete end-to-end RAG pipeline.
- [ ] Multi-format document processing.
- [ ] User-specific document knowledge bases.
- [ ] Advanced semantic search.
- [ ] Hybrid search using vector and keyword retrieval.
- [ ] Reranking and contextual retrieval.
- [ ] Document citations and source references.
- [ ] Conversation context management.
- [ ] Advanced AI agents and tool calling.
- [ ] Redis caching and performance optimization.
- [ ] Docker-based microservice deployment.
- [ ] Centralized monitoring and observability.

---

## 🤝 Microservices Ecosystem

Mirza's-AI is designed around independently deployable services.

| Microservice | Responsibility |
|---|---|
| AuthChat Service | Authentication, JWT, AI chat, RAG and Kafka producer |
| Notification Service | Kafka consumer, OTP processing and email notifications |

The services communicate asynchronously through Apache Kafka, helping separate notification responsibilities from core application logic.

---

## 👨‍💻 About the Project

**Mirza's-AI** is an ongoing AI application project focused on combining modern Java microservices architecture with Generative AI and Retrieval-Augmented Generation.

Built with a strong focus on modularity, scalability, security and extensibility.

### Project Vision

**"Building an intelligent assistant that understands conversations and eventually answers from your own knowledge base."**

---

## 📄 License

This project is maintained as part of the Mirza's-AI application. Licensing terms will be defined separately.

---

<p align="center">
  <b>Mirza's-AI</b><br/>
  Intelligent Coding Assistant<br/>
  <i>Powered by Spring AI · Groq · Ollama · PostgreSQL · Apache Kafka</i>
</p>
