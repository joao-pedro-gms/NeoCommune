# Plataforma Social NeoCommune

Bem-vindo ao repositório do Projeto Integrador — **Plataforma Social NeoCommune** (Projeto Integrador - Módulo Web) da PUC Goiás (2026/1).

## 👥 Equipe
Este projeto acadêmico foi construído por:
- João Alberto
- João Pedro Guimarães
- Rafael Rainer
- Tiago Godinho

## 🎯 Sobre o Projeto
A ideia central do projeto trata-se de uma plataforma social de comunidades temáticas com personalização de perfil/comunidade e comunicação em tempo real entre membros. A premissa consiste em resgatar de maneira semiótica e anedótica a estética da internet dos anos 2000, como a **Frutiger Aero** e um fluxo dinâmico nostálgico similar ao Orkut e Reddit.

## 🛠 Tech Stack
- **Backend Frontal**: Spring Boot 3 + Java 21
- **Arquitetura**: Hexagonal (Ports & Adapters) baseada em DDD (Domain-Driven Design)
- **Frontend**: React + Vite + TypeScript (SPA)
- **Mensageria/Broker**: RabbitMQ
- **Streaming/Tempo Real**: WebSocket + STOMP
- **Banco de Dados**: PostgreSQL
- **Cache de Sessão**: Redis
- **Infraestrutura**: Docker & Docker Compose

## 🚀 Como Executar

### 1. Iniciar Infraestrutura
Na raiz deste projeto, suba os containers locais (é necessário ter o Docker instalado):
```bash
docker compose up -d
```
> Isso iniciará o PostgreSQL (porta 5432), o RabbitMQ (porta 5672 para mensagens e 15672 para o painel) e o Redis (porta 6379).

### 2. Iniciar o Backend
Abra um terminal no diretório `backend` e inicie a API do Spring Boot.
```bash
cd backend
./mvnw spring-boot:run
```
*(O backend ficará escutando na porta 8080)*

### 3. Iniciar o Frontend
Em um novo terminal, abra a pasta do frontend, instale as dependências e rode o servidor de dev (Vite):
```bash
cd frontend
npm install
npm run dev
```
*(O frontend rodará em uma porta especificada pelo Vite, geralmente 5173).*

---
> **Nota do Módulo N1**: A versão atual compreende o "Hello World" ponta-a-ponta, em que um usuário realiza uma postagem do *React* enviando por requisição *HTTP REST* para a camada controladora *Spring Boot* implementada através da Arquitetura Hexagonal, salva no base *PostgreSQL*, repassa via adapter ao *RabbitMQ*, que por intermédio das filas repassa os eventos aos *WebSockets* já conectados no próprio React para atualizações do Feed **em Tempo Real**.
