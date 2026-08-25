# API de Jogos

Uma API REST simples desenvolvida em Spring Boot para fornecer dados sobre jogos, criada como projeto acadêmico.

## 🚀 Como executar o projeto

Você pode executar o projeto rodando a classe principal Aula1SpringBootApplication diretamente na sua IDE (IntelliJ), ou utilizando o Maven Wrapper pelo terminal na raiz do projeto:

./mvnw spring-boot:run


Windows (CMD/PowerShell):

.\mvnw.cmd spring-boot:run


A aplicação foi configurada para rodar na porta 8081. Portanto, a base da URL será:

http://localhost:8081

## 🛣️ Rotas da API

A aplicação expõe três endpoints principais:

### GET /boas-vindas

Retorna uma mensagem em formato String apresentando a API:

API de Jogos do Sandro — no ar!

### GET /jogos-destaque

Retorna um objeto no formato JSON contendo os dados de um jogo específico, com os seguintes campos:
nome
faixaEtaria
genero

### GET /lista-jogos

Retorna uma lista em formato JSON contendo pelo menos 4 jogos cadastrados.

## 📸 Prints de Funcionamento no Navegador

Abaixo estão as evidências de cada rota respondendo com sucesso:

### 1. Rota /boas-vindas

<img width="1356" height="587" alt="Screenshot 2026-08-25 153913" src="https://github.com/user-attachments/assets/346d9176-d2dd-4a25-8ad1-c52fde82c9f0" />

### 2. Rota /jogos-destaque

<img width="1356" height="590" alt="Screenshot 2026-08-25 154201" src="https://github.com/user-attachments/assets/ee0149be-878a-43a3-8eba-0d5f7a3b7a81" />

### 3. Rota /lista-jogos

<img width="1356" height="587" alt="Screenshot 2026-08-25 154216" src="https://github.com/user-attachments/assets/47c5e2b3-ec99-4873-818c-b39711731b12" />

## 🎯 Objetivo do Projeto

O projeto tem como objetivo demonstrar a criação de uma API REST utilizando Spring Boot, apresentando conceitos básicos de criação de rotas, retorno de dados em formato JSON e disponibilização de informações através de requisições HTTP.

## Respostas do Desafio
1. Em nenhum lugar do seu projeto existe new jogosController(). Então quem criou esse objeto, e quando?

Quem cria e gerencia a instância desse objeto é o próprio Spring, por meio de um mecanismo chamado Inversão de Controle (IoC). Isso acontece no momento em que iniciamos a aplicação. Ao usarmos a anotação @RestController em nossa classe, delegamos ao Spring a responsabilidade de instanciá-la e gerenciá-la (transformando-a no que chamamos de Bean). Portanto, não precisamos usar o new manualmente.

2. Você não escreveu uma linha convertendo objeto em JSON. Como o Spring soube fazer isso sozinho?

O Spring realiza essa conversão automaticamente por baixo dos panos graças a uma biblioteca chamada Jackson, que já vem incluída dentro da dependência Spring Web. Quando utilizamos a anotação @RestController, o Spring entende que as respostas dos nossos métodos (como objetos e listas) devem ser tratadas como dados puros. Assim, o Jackson intercepta o retorno Java e o serializa (traduz) para o formato JSON antes de enviar a resposta HTTP de volta ao cliente.
