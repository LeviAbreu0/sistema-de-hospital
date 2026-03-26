<h1 align="center">🏥 Sistema Hospitalar - CareSync</h1>

<p align="center">
Sistema web para gerenciamento e chamada de pacientes em clínicas e hospitais.
</p>

<hr>

<h2>📌 Funcionalidades</h2>
<ul>
  <li>Cadastro de pacientes via API</li>
  <li>Exibição do paciente atual na tela</li>
  <li>Atualização automática da chamada</li>
  <li>Alerta sonoro ao chamar novo paciente</li>
  <li>Painel separado para admin e pacientes</li>
</ul>

<hr>

<h2>🛠️ Tecnologias utilizadas</h2>
<ul>
  <li>Java 24</li>
  <li>Spring Boot</li>
  <li>MySQL / MariaDB</li>
  <li>HTML, CSS e JavaScript</li>
  <li>API REST</li>
  <li>Maven</li>
</ul>

<hr>

<h2>📁 Estrutura do projeto</h2>

<pre>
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
</pre>

<hr>

<h2>⚙️ Configuração do banco de dados</h2>

<pre><code>
CREATE DATABASE caresync;

USE caresync;

CREATE TABLE pacientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    operacao VARCHAR(10)
);
</code></pre>

<hr>

<h2>🔧 application.properties</h2>

<pre><code>
spring.datasource.url=jdbc:mysql://localhost:3306/caresync
spring.datasource.username=root
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
</code></pre>

<hr>

<h2>▶️ Como rodar o projeto</h2>

<ol>
  <li>Clone o repositório:</li>
</ol>

<pre><code>git clone https://github.com/seu-usuario/sistema-de-hospital.git</code></pre>

<ol start="2">
  <li>Abra no IntelliJ</li>
  <li>Execute a classe <strong>CrudApplication.java</strong></li>
</ol>

<hr>

<h2>🌐 Acesso</h2>

<ul>
  <li><strong>Painel do paciente:</strong><br>
  http://localhost:8080</li>

  <li><strong>Painel admin:</strong><br>
  http://localhost:8080/admin.html</li>
</ul>

<hr>

<h2>📡 Exemplo de requisição</h2>

<p><strong>POST /pacientes</strong></p>

<pre><code>{
  "nome": "João Silva",
  "operacao": "A1"
}</code></pre>

<hr>

<h2>🔔 Funcionamento</h2>

<ul>
  <li>O admin envia uma requisição</li>
  <li>O paciente aparece na tela</li>
  <li>O sistema atualiza automaticamente</li>
  <li>Toca um som ao chamar novo paciente</li>
</ul>

<hr>

<h2>🚀 Melhorias futuras</h2>

<ul>
  <li>Autenticação de admin</li>
  <li>Fila de pacientes</li>
  <li>Histórico de chamadas</li>
  <li>Deploy online</li>
</ul>

<hr>

<h2>👨‍💻 Autor</h2>

<p align="center">
<strong>Levi Abreu</strong>
</p>

<hr>

<p align="center">
🚀 Projeto em desenvolvimento
</p>
