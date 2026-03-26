🏥 Sistema Hospitalar - CareSync

Sistema web simples para gerenciamento e chamada de pacientes em clínicas/hospitais, desenvolvido com Spring Boot + MySQL + HTML/CSS/JS.

📌 Funcionalidades
✅ Cadastro de pacientes via API
✅ Exibição do paciente atual na tela (painel)
✅ Atualização automática da chamada
✅ Alerta sonoro ao chamar novo paciente
✅ Interface separada:
👨‍⚕️ Painel do paciente (visualização)
🖥️ Painel admin (envio de requisições)
🛠️ Tecnologias utilizadas
☕ Java 24
🚀 Spring Boot
🗄️ MySQL / MariaDB
🌐 HTML, CSS e JavaScript
🔌 API REST
📦 Maven
📁 Estrutura do projeto
src/
 └── main/
     ├── java/
     │    └── sakurabudget/crud/
     │         ├── controller/
     │         ├── model/
     │         ├── repositories/
     │         └── CrudApplication.java
     │
     └── resources/
          ├── static/
          │     ├── index.html
          │     └── admin.html
          │
          └── application.properties
⚙️ Configuração do banco de dados

No MySQL/MariaDB:

CREATE DATABASE caresync;

USE caresync;

CREATE TABLE pacientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    operacao VARCHAR(10)
);
🔧 application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/caresync
spring.datasource.username=root
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
▶️ Como rodar o projeto
Clone o repositório:
git clone https://github.com/seu-usuario/sistema-de-hospital.git
Abra no IntelliJ
Rode a classe:
CrudApplication.java
🌐 Acesso
👨‍⚕️ Painel do paciente:
http://localhost:8080
🖥️ Painel admin:
http://localhost:8080/admin.html
📡 Exemplo de requisição (POST)

Endpoint:

POST /pacientes

JSON:

{
  "nome": "João Silva",
  "operacao": "A1"
}
🔔 Funcionamento
O admin envia uma requisição
O paciente aparece na tela principal
O sistema:
atualiza automaticamente
remove o anterior
toca som de alerta
🚀 Melhorias futuras
Autenticação de admin
Histórico de pacientes
Painel com fila de espera
Deploy online (Render / Railway)
Integração com banco em nuvem
👨‍💻 Autor

Projeto desenvolvido por Levi Abreu
