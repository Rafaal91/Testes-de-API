📌 Projeto de Testes Automatizados em API
📖 Descrição

Este projeto tem como objetivo validar os endpoints da API dummyjson.com
 por meio de testes automatizados.
Utiliza Maven, Hamcrest, RestAssured e ExtentReports para garantir a qualidade, estabilidade e confiabilidade da aplicação, além de gerar relatórios HTML detalhados automaticamente.

🛠️ Tecnologias Utilizadas

Linguagem: Java

Framework de Testes: JUnit 4.13

Biblioteca de Requisições: RestAssured

Gerenciador de Dependências: Maven

Ferramentas Extras: Git, Hamcrest, ExtentReports

📂 Estrutura do Projeto


⚙️ Configuração
Pré-requisitos

Java 8+

Maven

Git instalado

Instalação

Clone o repositório:

git clone https://gitlab.com/rafaalv91-group/testesicredi
cd testeapi


Instale as dependências:

mvn clean install

▶️ Execução dos Testes

Rodar todos os testes:

mvn test


Rodar testes de um endpoint específico:

mvn -Dtest=ProductsTest test

📊 Relatórios com ExtentReports

O projeto já está integrado com ExtentReports, que gera relatórios HTML detalhados automaticamente.

Após a execução dos testes, o arquivo report.html será gerado na raiz do projeto.

Abra o arquivo no navegador para visualizar o status de cada teste, logs e detalhes das requisições:

report.html

✅ Boas Práticas

Organizar testes por endpoint.

Centralizar configurações em BaseTest, incluindo ExtentReports.

Criar métodos reutilizáveis em utils.

Manter cenários independentes.

Registrar logs e relatórios de execução.

📌 Contato

📧 Email: rafaalv91@gmail.com

🔗 GitLab: @rafaalv91

🐙 GitHub: @rafaalv91