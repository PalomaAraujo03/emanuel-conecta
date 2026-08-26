# 05 - Arquitetura do Sistema

## 1. Visão Geral

O **Emanuel Conecta** é um sistema desenvolvido para centralizar informações e facilitar a comunicação entre a Igreja Batista Emanuel e seus membros.

A solução será composta por um **backend responsável pelas regras de negócio e acesso ao banco de dados**, permitindo futuramente a integração com uma aplicação web ou mobile.

---

## 2. Arquitetura da Solução

A arquitetura inicial do sistema será organizada em camadas:

```text
Usuário
   ↓
Aplicação Web / Mobile
   ↓
API REST
   ↓
Backend Java + Spring Boot
   ↓
PostgreSQL
```

### Camadas

**Aplicação Web/Mobile**

Interface utilizada pelos usuários para acessar as funcionalidades do sistema.

**API REST**

Responsável pela comunicação entre a aplicação e o backend.

**Backend**

Desenvolvido em Java com Spring Boot, será responsável pelas regras de negócio, autenticação, autorização e processamento das informações.

**Banco de Dados**

O PostgreSQL será responsável pelo armazenamento persistente dos dados do sistema.

---

## 3. Tecnologias

As principais tecnologias planejadas para o projeto são:

* Java
* Spring Boot
* PostgreSQL 18
* pgAdmin 4
* API REST
* Git
* GitHub

---

## 4. Banco de Dados

O banco de dados utilizado no projeto é:

`emanuel_conecta`

O banco foi desenvolvido utilizando PostgreSQL 18.

### Entidades

O banco possui as seguintes entidades:

* Usuário
* Aviso
* Pedido de Oração
* Evento
* Grupo de Jovens

---

## 5. Modelo de Dados

O modelo de dados representa as entidades e os relacionamentos utilizados pelo sistema.

![DER do Emanuel Conecta](DER.png)

### Relacionamentos

* Um usuário pode cadastrar vários avisos.
* Um usuário pode cadastrar vários eventos.
* Um usuário pode realizar vários pedidos de oração.
* O grupo de jovens disponibiliza um link de acesso ao grupo do WhatsApp.

---

## 6. Estrutura das Tabelas

### Usuário

Tabela responsável pelo cadastro dos usuários do sistema.

Principais informações:

* Identificação
* Nome
* E-mail
* Senha
* Telefone
* Data de nascimento
* Perfil
* Status do cadastro
* Situação da conta
* Data de cadastro

### Aviso

Armazena os avisos e comunicados disponibilizados aos usuários.

Possui relacionamento com a tabela `usuario`.

### Pedido de Oração

Armazena os pedidos de oração realizados pelos usuários.

Possui relacionamento com a tabela `usuario`.

### Evento

Armazena os eventos da igreja, incluindo informações como data, horário, local e descrição.

Possui relacionamento com a tabela `usuario`.

### Grupo de Jovens

Armazena as informações do grupo de jovens e o link para acesso ao grupo do WhatsApp.

---

## 7. Integridade dos Dados

O banco utiliza **chaves primárias (PK)** para identificar unicamente cada registro.

Também são utilizadas **chaves estrangeiras (FK)** para garantir a integridade dos relacionamentos entre as tabelas.

Por exemplo:

```text
usuario.id_usuario
        ↓
aviso.id_usuario
```

Dessa forma, um aviso não pode ser associado a um usuário que não exista no banco.

---

## 8. Segurança

As senhas dos usuários não deverão ser armazenadas em texto puro.

Durante a implementação do backend, será utilizado um mecanismo de hash seguro, como **BCrypt**, para proteger as credenciais dos usuários.

Também serão implementados mecanismos de autenticação e autorização para controlar o acesso às funcionalidades do sistema.

---

## 9. Estrutura do Projeto

A documentação e os arquivos relacionados à arquitetura estão organizados da seguinte forma:

```text
emanuel-conecta/
│
├── docs/
│   ├── 01-visao-geral.md
│   ├── 02-requisitos.md
│   ├── 03-casos-de-uso.md
│   ├── 04-diagrama-casos-de-uso.md
│   ├── 05-arquitetura.md
│   ├── DER.png
│   └── uml-casos-de-uso.png
│
├── .gitignore
├── LICENSE
└── README.md
```

---

## 10. Próxima Etapa

Com a arquitetura e a estrutura do banco de dados definidas, a próxima etapa será iniciar a implementação do backend.

O backend será desenvolvido utilizando:

**Java + Spring Boot + PostgreSQL**

A implementação deverá contemplar as regras de negócio, persistência de dados, API REST, autenticação e autorização.
