# Sistema Estética Lia

**Status do Projeto:** 🟡 Em Desenvolvimento (UC15 - PI)

## 📌 Objetivo do Software
Aplicação desktop desenvolvida em Java para automação e gestão operacional/financeira de clínicas de estética. Centraliza agendamentos, clientes, profissionais, comissões e fluxo de caixa.

## 🔑 Credenciais para Acesso e Testes

Para realizar os testes e navegação no sistema, utilize as credenciais abaixo:

| Perfil | Usuário | Senha | Permissões |
| :--- | :--- | :--- | :--- |
| **Administradora** | Lia | 123 | Acesso total a todas as funcionalidades do sistema. |
| **Funcionário** | Funcionario | 123 | Acesso restrito às rotinas operacionais básicas. |

---

## 🛠️ Tecnologias Aplicadas
* **Linguagem:** Java (JDK 17+)
* **Interface:** Java Swing
* **Build:** Apache Maven
* **Banco de Dados:** MySQL Server (JDBC / Padrão DAO)
* **IDE:** Apache NetBeans

## 👥 Desenvolvedor
* **Daniel Britto Vallada** - *Curso Técnico em Desenvolvimento de Sistemas*

---

## ⚙️ Funcionalidades Mapeadas
* **RF01:** Gestão de Clientes.
* **RF02:** Gestão de Profissionais e Comissões.
* **RF03:** Agendamentos Integrados.
* **RF04:** Registro Automático de Agendamentos.

---

## 📋 Histórico de Versões e Melhorias

### Versão 2.0 (Atividade 5)
* **Gestão de Profissionais:** Implementação do cadastro, busca em tempo real, edição de comissão e alteração de status.
* **Refatoração de Código:** Remoção de comentários redundantes e limpeza de código em views e DAOs.
* **Validações do Sistema:** Implementação de regras contra duplicidade de CPF/E-mail e validação para campos numéricos.
* **Padronização Visual:** Ajustes de layout nas tabelas, formulários e componentes Swing.

---

## 🚀 Como Executar o Projeto

1. Importe o script do banco de dados MySQL contido no projeto.
2. Certifique-se de configurar as credenciais de acesso ao MySQL no arquivo Conexao.java.
3. Abra o projeto no Apache NetBeans e execute a classe Login.java.
