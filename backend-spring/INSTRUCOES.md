# 📋 INSTRUÇÕES - Spring Tools Suite

## 🚀 Como Importar no Spring Tools Suite

### 1. **Abrir Spring Tools Suite**
- Inicie o STS
- Escolha um workspace

### 2. **Importar Projeto Maven**
```
File → Import → Existing Maven Projects
Browse → Selecionar pasta: backend-spring
Finish
```

### 3. **Aguardar Download das Dependências**
- O Maven baixará automaticamente todas as dependências
- Aguarde a barra de progresso no canto inferior direito

### 4. **Configurar Banco de Dados**
```sql
-- No SQL Server Management Studio ou sqlcmd
CREATE DATABASE InvictusDB;
```

### 5. **Executar Aplicação**
```
Botão direito no projeto → Run As → Spring Boot App
OU
Executar ProjetoInvictusApiApplication.java
```

## 🔧 Configurações Importantes

### application.yml
```yaml
# Altere se necessário:
spring:
  datasource:
    password: SUA_SENHA_AQUI  # Padrão: 123456
```

### Variáveis de Ambiente (Opcional)
```
DB_PASSWORD=sua_senha_sql_server
JWT_SECRET=sua_chave_secreta_jwt
```

## 📡 Testando a API

### 1. **Aplicação Rodando**
```
Console deve mostrar:
"Started ProjetoInvictusApiApplication in X.XXX seconds"
```

### 2. **Testar Endpoints**
```bash
# Cadastro de usuário
POST http://localhost:8080/api/auth/register
{
  "nome": "Victor Toledo",
  "email": "victor@invictus.com",
  "senha": "123456",
  "telefone": "11999999999",
  "plano": "COMANDANTE"
}

# Login
POST http://localhost:8080/api/auth/login
{
  "email": "victor@invictus.com",
  "senha": "123456"
}

# Contato
POST http://localhost:8080/api/contato/enviar
{
  "nome": "João Silva",
  "email": "joao@email.com",
  "telefone": "11888888888",
  "mensagem": "Quero saber mais sobre os planos"
}
```

## 🛠️ Ferramentas Recomendadas

### Para Testar API:
- **Postman** - https://www.postman.com/
- **Insomnia** - https://insomnia.rest/
- **Thunder Client** (extensão VS Code)

### Para Banco:
- **SQL Server Management Studio (SSMS)**
- **Azure Data Studio**
- **DBeaver** (gratuito)

## 🚨 Troubleshooting

### Erro de Conexão com Banco:
```
1. Verificar se SQL Server está rodando
2. Conferir senha no application.yml
3. Verificar se banco InvictusDB existe
```

### Erro de Dependências:
```
1. Botão direito no projeto → Maven → Reload Projects
2. Project → Clean → Clean all projects
3. Verificar conexão com internet
```

### Porta 8080 em Uso:
```yaml
# Alterar porta no application.yml
server:
  port: 8081  # ou outra porta disponível
```

## 📁 Estrutura de Arquivos Criados

```
backend-spring/
├── pom.xml                           # Dependências Maven
├── src/main/
│   ├── java/com/invictus/api/
│   │   ├── ProjetoInvictusApiApplication.java  # Classe principal
│   │   ├── controller/               # Controllers REST
│   │   │   ├── AuthController.java
│   │   │   └── ContatoController.java
│   │   ├── model/                    # Entidades
│   │   │   ├── Usuario.java
│   │   │   ├── Consulta.java
│   │   │   ├── Treino.java
│   │   │   ├── Contato.java
│   │   │   ├── PlanoEnum.java
│   │   │   └── StatusEnum.java
│   │   ├── repository/               # Repositories
│   │   │   ├── UsuarioRepository.java
│   │   │   ├── ConsultaRepository.java
│   │   │   ├── TreinoRepository.java
│   │   │   └── ContatoRepository.java
│   │   ├── dto/                      # DTOs
│   │   │   ├── LoginRequest.java
│   │   │   ├── RegisterRequest.java
│   │   │   └── AuthResponse.java
│   │   ├── security/                 # Segurança
│   │   │   └── JwtUtil.java
│   │   └── config/                   # Configurações
│   │       └── SecurityConfig.java
│   └── resources/
│       └── application.yml           # Configurações
├── README.md                         # Documentação
└── INSTRUCOES.md                     # Este arquivo
```

## ✅ Checklist de Verificação

- [ ] Projeto importado no STS
- [ ] Dependências baixadas (sem erros no Maven)
- [ ] Banco InvictusDB criado
- [ ] Aplicação executando sem erros
- [ ] Endpoints respondendo (testar com Postman)
- [ ] Logs aparecendo no console

## 🎯 Próximos Passos

1. **Testar todos os endpoints**
2. **Integrar com o front-end**
3. **Adicionar mais funcionalidades**
4. **Implementar testes unitários**
5. **Preparar para deploy**

---

**Qualquer dúvida, consulte o README.md ou a documentação do Spring Boot!** 🚀