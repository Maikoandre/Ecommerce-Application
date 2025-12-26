# Ecommerce Application

Esta é uma aplicação de e-commerce (API REST) desenvolvida com o framework **Spring Boot** e persistência em **PostgreSQL**.

## 🛠 Tecnologias e Versões
* **Java:** 25.
* **Spring Boot:** 4.0.0.
* **Banco de Dados:** PostgreSQL.
* **Gerenciador de Dependências:** Maven.
* **Biblioteca Auxiliar:** Lombok (para redução de boilerplate).

## 🚀 Funcionalidades Principais
* **Gestão de Usuários:** Cadastro e atualização de perfis (Customer/Admin) com suporte a endereços vinculados.
* **Catálogo de Produtos:** Operações de CRUD, busca por palavras-chave e controle de estoque.
* **Carrinho de Compras:** Adição/remoção de itens e cálculo automático de preços com base na quantidade e estoque disponível.
* **Sistema de Pedidos:** Processamento de pedidos a partir do carrinho, com geração de histórico e status (Pending, Confirmed, etc.).

## ⚙️ Configuração do Ambiente
O projeto utiliza o arquivo `application.yaml` para configurações de infraestrutura:
* **Banco de Dados:** Conecta-se por padrão ao banco `ecodb` no `localhost:5432`.
* **Hibernate:** Configurado como `update` para criação/ajuste automático das tabelas.
* **Monitoramento:** Endpoints do Spring Actuator (como `/health`) estão habilitados.

## 📁 Estrutura de Endpoints (API)
* `GET /api/users`: Lista todos os usuários.
* `GET /api/products`: Retorna produtos ativos.
* `POST /api/cart`: Adiciona itens ao carrinho (requer header `X-User-ID`).
* `POST /api/orders`: Finaliza a compra e gera um pedido.