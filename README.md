

<h1 align="center">📝 FórumHub API - Challenge Back End</h1>

<p align="center">
  <strong>Projeto desenvolvido como desafio Back End da Alura</strong>
</p>

---

## 🎯 Sobre o projeto

Durante este desafio, construí uma **API REST** para gerenciamento de tópicos de fórum, replicando a lógica de um fórum real, onde alunos podem criar, visualizar, atualizar e deletar tópicos.  

O projeto permitiu entender melhor como funciona o **back end de um fórum**, incluindo:

- 💾 Armazenamento de informações no banco de dados  
- 🔗 Relacionamento entre tópicos, respostas e usuários  
- 🔒 Autenticação e autorização com JWT para proteger os dados  

---

## 🚀 Funcionalidades

- ✅ Criar um novo tópico  
- ✅ Listar todos os tópicos  
- ✅ Consultar um tópico específico  
- ✅ Atualizar um tópico  
- ✅ Deletar um tópico  
- 🔐 Autenticação e autorização JWT  
- 📦 Persistência com banco relacional (MySQL)  
- 🛡️ Validações conforme regras de negócio  

---

## 🛠 Tecnologias utilizadas

[![Java](https://img.shields.io/badge/Java-17-blue?style=for-the-badge&logo=java)](https://www.java.com/)  
[![Spring Boot](https://img.shields.io/badge/SpringBoot-3.0-green?style=for-the-badge&logo=spring)](https://spring.io/projects/spring-boot)  
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)](https://www.mysql.com/)  
[![Maven](https://img.shields.io/badge/Maven-3.8-red?style=for-the-badge&logo=apachemaven)](https://maven.apache.org/)  
[![JWT](https://img.shields.io/badge/JWT-auth-orange?style=for-the-badge)](https://jwt.io/)  

---

## 💾 Banco de dados

### Tabela de usuários

sql
CREATE TABLE usuarios (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  login VARCHAR(50) NOT NULL UNIQUE,
  senha VARCHAR(255) NOT NULL
);

INSERT INTO usuarios (login, senha) VALUES
('admin', '$2a$10$uw/F2iFJ19CQxa3kHIQ/ROj6AI9tGQQTAH02VojQt7GBrHCbCqzpe');

Senha: 123456 (criptografada com BCrypt)

2️⃣ Tabela de tópicos

Crie conforme a entidade Topico da aplicação.

🔑 Configuração do JWT

No application.properties:

jwt.secret=MINHA_CHAVE_SECRETA
jwt.expiration=2


jwt.secret → chave secreta para gerar tokens JWT

jwt.expiration → tempo de expiração do token em horas

⚡ Executando a aplicação

Compile e execute:

mvn clean install
mvn spring-boot:run


A API estará disponível em:

http://localhost:8080

🧪 Testando a API (Insomnia/Postman)
1️⃣ Login para gerar token

Método: POST

URL: http://localhost:8080/login

Body (JSON):

{
  "login": "admin",
  "senha": "123456"
}


Resposta esperada:

{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}

2️⃣ Listar todos os tópicos

Método: GET

URL: http://localhost:8080/topicos

Header:

Authorization: Bearer <TOKEN_RECEBIDO_NO_LOGIN>


Resposta esperada: lista de tópicos ou JSON vazio

3️⃣ Consultar um tópico específico

Método: GET

URL: http://localhost:8080/topicos/{id}

Header: Authorization com Bearer token

4️⃣ Criar um novo tópico

Método: POST

URL: http://localhost:8080/topicos

Header: Authorization + Content-Type JSON

{
  "titulo": "Novo Tópico Teste",
  "mensagem": "Mensagem de teste",
  "autor": "admin",
  "curso": "CIENCIADACOMPUTACAO"
}


Resposta esperada: 201 Created

5️⃣ Atualizar um tópico

Método: PUT

URL: http://localhost:8080/topicos/{id}

Header: Authorization + Content-Type JSON

Body (JSON): dados atualizados

6️⃣ Excluir um tópico

Método: DELETE

URL: http://localhost:8080/topicos/{id}

Header: Authorization

Resposta esperada: 204 No Content

⚠️ Observações

Todos os endpoints de /topicos exigem JWT válido.

/login é público.

Token inválido ou ausente retorna 403 Forbidden.


<hr/>


<div align="center"> Desenvolvido como projeto de portfólio 💻 | Alura Challenge Back End<br/> Projeto desenvolvido pela aluna <strong>Poliana Fonseca</strong> </div>
