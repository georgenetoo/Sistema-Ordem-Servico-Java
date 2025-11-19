# Sistema de Gestão de Ordens de Serviço (Java)

Sistema desktop desenvolvido em Java para o gerenciamento de clientes e equipamentos em uma assistência técnica de informática. O projeto foca na aplicação de boas práticas de Orientação a Objetos, Arquitetura em Camadas e Testes Automatizados.

## 🚀 Funcionalidades

* **Gestão de Clientes:** Cadastro, busca, alteração e exclusão de clientes (Pessoa Física e Jurídica).
* **Gestão de Equipamentos:** Controle de Notebooks e Desktops com atributos específicos.
* **Validações Robustas:** Verificação automática de CPF/CNPJ, formatos de e-mail, telefone e regras de negócio (ex: datas retroativas).
* **Interface Gráfica:** Telas funcionais construídas com Java Swing.

## 🛠️ Tecnologias e Arquitetura

* **Linguagem:** Java
* **Interface:** Java Swing
* **Testes:** JUnit 5 (60 testes unitários com 100% de aprovação)
* **Persistência:** Armazenamento em arquivos (Serialização)

### Padrões de Projeto Utilizados
O sistema foi construído seguindo uma arquitetura robusta em camadas:

* **DAO (Data Access Object):** Para abstração da persistência de dados.
* **Mediator:** Centraliza as regras de negócio e validações complexas, desacoplando as telas dos dados.
* **Singleton:** Garante instância única para os gerenciadores (Mediators).
* **Factory/Strategy (implícito):** Na generalização dos DAOs e tratamento de tipos de equipamentos.

## 🧪 Qualidade de Código

O projeto conta com uma suíte de testes rigorosa cobrindo:
* Validação de entradas (Strings, nulos, vazios).
* Lógica de validação de documentos (CPF/CNPJ).
* Regras de negócio para inclusão e alteração de registros.
* Integridade dos dados persistidos.

## 📷 Screenshots

<img width="858" height="543" alt="{99549730-42EA-48DD-8731-C4A05AE2C476}" src="https://github.com/user-attachments/assets/c5074b0c-f921-4204-8ec6-a03050f93913" />

<img width="858" height="676" alt="{23099853-A016-423B-B828-E82DE9C1FA19}" src="https://github.com/user-attachments/assets/d694008d-1160-4c12-bd19-f8bc099d80de" />

