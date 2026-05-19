# Simulador de Triagem de Gates

Sistema assíncrono para processamento de payloads de scanners de terminais logísticos.

## 🚀 Tecnologias
- **Backend:** Java 22, Spring Boot 3.3.0
- **Mensageria:** Apache ActiveMQ (Filas e Tópicos)
- **Banco de Dados:** PostgreSQL 16
- **Migrações:** Liquibase
- **Infra:** Docker & Docker Compose

## 🛠️ Como Usar

### 1. Iniciar Infraestrutura
Na raiz do projeto, suba os containers do banco e do broker:
```powershell
docker-compose up -d
```

### 2. Iniciar Aplicação
Certifique-se de usar o JDK 22:
```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-22'
mvn spring-boot:run
```
*A aplicação iniciará na porta **8081**.*

---

## 🧪 Como Testar

### Cenário 1: Fluxo de Sucesso (Liberado)
Caminhão com agendamento e sem bloqueios:
```powershell
curl -X POST http://localhost:8081/api/v1/scanner/payload `
-H "Content-Type: application/json" `
-d '{"truckPlate": "ABC1D23", "containerNumber": "CONT12345", "scannerLocation": "GATE-01", "scanTimestamp": "2026-05-19T10:00:00"}'
```

### Cenário 2: Fluxo de Bloqueio
Caminhão com bloqueio fiscal no contêiner:
```powershell
curl -X POST http://localhost:8081/api/v1/scanner/payload `
-H "Content-Type: application/json" `
-d '{"truckPlate": "ABC1D23", "containerNumber": "CONT67890", "scannerLocation": "GATE-01", "scanTimestamp": "2026-05-19T10:05:00"}'
```

### Monitoramento
- **Logs:** Acompanhe no console a decisão (`LIBERADO`/`BLOQUEADO`) e a notificação do TOS.
- **ActiveMQ Console:** `http://localhost:8161` (admin/password)
- **PostgreSQL:** `localhost:5433` (scanner_db)
