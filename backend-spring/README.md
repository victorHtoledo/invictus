# 🚀 Projeto Invictus - Backend Spring Boot

API REST para o Projeto Invictus - Sistema de Consultoria Fitness

## 📋 Pré-requisitos

- Java 17+
- Maven 3.6+
- SQL Server (LocalDB ou Express)
- Spring Tools Suite (STS) ou IntelliJ IDEA

## 🛠️ Como Executar

### 1. Configurar Banco de Dados
```sql
-- Criar banco no SQL Server
CREATE DATABASE InvictusDB;
```

### 2. Configurar Variáveis de Ambiente
```bash
# Opcional - usar valores padrão do application.yml
DB_PASSWORD=123456
JWT_SECRET=invictus-secret-key-muito-segura-para-producao
```

### 3. Executar Aplicação
```bash
# Via Maven
mvn spring-boot:run

# Via IDE
# Executar ProjetoInvictusApiApplication.java
```

### 4. Testar API
```bash
# Aplicação rodará em: http://localhost:8080/api
# Swagger UI: http://localhost:8080/api/swagger-ui.html
```

## 📡 Endpoints Principais

### Autenticação
- `POST /api/auth/register` - Cadastro de usuário
- `POST /api/auth/login` - Login

### Contato
- `POST /api/contato/enviar` - Enviar formulário de contato

## 🗂️ Estrutura do Projeto

```
src/main/java/com/invictus/api/
├── controller/          # Controllers REST
├── model/              # Entidades JPA
├── repository/         # Repositories
├── dto/               # Data Transfer Objects
├── security/          # Configurações JWT
├── config/            # Configurações Spring
└── service/           # Regras de negócio
```

## 🔧 Configurações

### application.yml
- Configuração do banco SQL Server
- Configurações JWT
- CORS habilitado
- Logs de debug

### Planos Disponíveis
- **RECRUTA**: R$ 197,00
- **SOLDADO**: R$ 397,00  
- **COMANDANTE**: R$ 697,00

## 🚀 Deploy

### Produção
1. Configurar variáveis de ambiente
2. Usar perfil `prod`
3. Configurar SSL/HTTPS
4. Configurar banco de produção

### Docker (Opcional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 📝 Próximos Passos

1. Implementar endpoints de usuário
2. Adicionar sistema de treinos
3. Implementar consultas/agendamentos
4. Adicionar testes unitários
5. Configurar CI/CD

## 🔒 Segurança

- Autenticação JWT
- Senhas criptografadas (BCrypt)
- CORS configurado
- Validação de dados

---

**Desenvolvido para o Projeto Invictus** 💪