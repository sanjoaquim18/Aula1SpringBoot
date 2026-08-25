# API de Jogos

Uma API REST simples desenvolvida em Spring Boot para fornecer dados sobre jogos, criada como projeto acadêmico.

## 🚀 Como executar o projeto

Você pode executar o projeto rodando a classe principal `Aula1SpringBootApplication` diretamente na sua IDE (IntelliJ), ou utilizando o Maven Wrapper pelo terminal na raiz do projeto:

```bash
./mvnw spring-boot:run

Ps: Se estiver no Windows usando o CMD/PowerShell, o comando é .\mvnw.cmd spring-boot:run)
Ps: A aplicação foi configurada para rodar na porta 8081. Portanto, a base da URL será http://localhost:8081.

## 🛣️Rotas da API
A aplicação expõe três endpoints (rotas) principais:

GET /boas-vindas

Devolve: Um texto em String apresentando a API ("API de Jogos do Sandro — no ar!").

GET /jogos-destaque

Devolve: Um objeto no formato JSON contendo os dados de um jogo específico (campos: nome, faixaEtaria e genero).

GET /lista-jogos

Devolve: Uma lista (array JSON) contendo pelo menos 4 itens (jogos) cadastrados.

📸 Prints de Funcionamento no Navegador
Abaixo estão as evidências de cada rota respondendo com sucesso:

1. Rota /boas-vindas:

2. Rota /jogos-destaque:

3. Rota /lista-jogos:
