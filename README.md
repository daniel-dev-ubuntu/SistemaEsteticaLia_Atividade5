# Sistema Estética Lia

**Status do Projeto:** 🟡 Em Desenvolvimento (UC15 - PI)

## 📌 Objetivo do Software
Aplicação desktop desenvolvida em Java para automação e gestão operacional e financeira de clínicas de estética. Centraliza o cadastro de clientes, gestão de profissionais e comissões, agendamentos integrados e controle de fluxo de caixa, com controle de acesso por perfil de usuário.

## 🔑 Credenciais para Acesso e Testes
Para realizar os testes e navegação no sistema, utilize as credenciais abaixo:

| Perfil | Usuário | Senha | Permissões |
| :--- | :--- | :--- | :--- |
| **Administradora** | `Lia` | `123` | Acesso total a todas as funcionalidades do sistema (Agendamentos, Profissionais e Caixa). |
| **Funcionário** | `funcionario` | `123` | Acesso restrito às rotinas operacionais de Agendamentos. |

> *Nota: O campo de usuário aceita tanto letras maiúsculas quanto minúsculas (ex.: `Lia` ou `lia`).*

## 🛠️ Tecnologias Aplicadas
* **Linguagem:** Java (JDK 17+)
* **Interface Gráfica:** Java Swing
* **Gerenciamento e Build:** Apache Maven
* **Banco de Dados:** MySQL (integração via JDBC e padrão DAO)
* **Versionamento:** Git e GitHub
* **IDE:** Apache NetBeans

## 👥 Time de Desenvolvedores
* **Daniel Britto Vallada** — Curso Técnico em Desenvolvimento de Sistemas (Senac)

## ⚙️ Funcionalidades do Sistema (Requisitos)
* **RF01 — Autenticação e Controle de Acesso:** Login com diferenciação de permissões entre perfil Administrativo e Operacional.
* **RF02 — Gestão de Clientes:** Cadastro, consulta e validação de dados de clientes (incluindo verificação de CPF e e-mail).
* **RF03 — Gestão de Profissionais e Comissões:** Cadastro, busca em tempo real, edição de percentual de comissão e controle de status (*Ativa*, *Férias*, *Inativa*).
* **RF04 — Agendamentos Integrados:** Registro, listagem, atualização e cancelamento de atendimentos vinculando cliente, serviço e profissional.
* **RF05 — Gestão Financeira (Fluxo de Caixa):** Controle de entradas, saídas e cálculo automático de saldo, com registro financeiro integrado aos atendimentos.

## 📋 Histórico de Versões e Melhorias
### Versão 2.1 — Integração MySQL (DAO) e Versionamento (Etapas 4 e 5)
* **Persistência em Banco de Dados (DAO/JDBC):** Integração completa das telas Java Swing com o banco de dados MySQL (`estetica_lia`), substituindo dados provisórios por operações reais de consulta, inserção, atualização e exclusão.
* **Gestão de Profissionais e Caixa:** Consolidação das rotinas de busca em tempo real, cálculo de comissões e movimentação financeira do caixa.
* **Validações e Refatoração:** Regras contra duplicidade de CPF/e-mail, validação de campos numéricos e limpeza de código redundante nas camadas `view` e `dao`.
* **Segurança e Versionamento:** Parametrização da classe `Conexao.java` com placeholder de senha para uso seguro em repositório remoto no GitHub.

## 🚀 Como Executar o Projeto
1. Certifique-se de ter o servidor **MySQL** ativo e o banco de dados `estetica_lia` criado com suas tabelas.
2. Abra o arquivo `src/main/java/br/com/esteticalia/dao/Conexao.java` e configure o `USUARIO` e a `SENHA` de acordo com o seu ambiente MySQL local.
3. Abra o projeto no **Apache NetBeans**, aguarde o carregamento das dependências do **Maven** e execute a classe principal `SistemaEsteticaLia.java`.
