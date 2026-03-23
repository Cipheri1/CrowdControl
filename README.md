# CrowdControl
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-00758F?style=for-the-badge&logo=mysql&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=for-the-badge&logo=java&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)

## 📌 Status do Projeto
🚧 Em desenvolvimento

## 🎓 Contexto Acadêmico
Este projeto foi desenvolvido como parte do **Projeto Integrador (PI)** do curso de **Análise e Desenvolvimento de Sistemas (ADS)** do **Senac**.

O objetivo é aplicar, na prática, conceitos de desenvolvimento de software, arquitetura de sistemas e integração com banco de dados.

---

## 💻 Tecnologias Utilizadas
- Java (Swing)
- MySQL
- JDBC
- NetBeans
- Git e GitHub

---

## 👨‍💻 Time de Desenvolvedores
- Matheus (desenvolvedor principal)

---

## 🎯 Objetivo do Software
O sistema **CrowdControl** tem como objetivo gerenciar usuários, ordens de serviço e chamados técnicos em um ambiente corporativo.

A aplicação permite organizar, acompanhar e controlar atividades operacionais, contribuindo para maior eficiência na gestão de demandas internas.

---

## ⚙️ Funcionalidades do Sistema

### 👤 Gestão de Usuários
- Cadastro de usuários
- Edição de dados dos usuários
- Exclusão de usuários
- Listagem de usuários
- Autenticação (login no sistema)

---

### 🛠️ Gestão de Ordens de Serviço
- Criação de ordens de serviço
- Atualização de ordens
- Exclusão de ordens
- Filtro por status (Pendente, Em Andamento, Concluída, Finalizada)
- Definição de prioridade (baixa, média, alta, crítica)
- Atribuição de responsáveis
- Controle de local e prazo

---

### 📞 Gestão de Chamados Técnicos
- Registro de chamados
- Atualização de chamados
- Exclusão de chamados
- Controle por status (Aberto, Em Andamento, Resolvido)

---

### 📊 Dashboard
- Quantidade de usuários cadastrados e ativos
- Total de ordens de serviço
- Ordens em andamento
- Ordens concluídas
- Indicadores visuais de desempenho

---

## 🧠 Arquitetura do Sistema
O projeto segue uma arquitetura em camadas inspirada no padrão **MVC (Model-View-Controller)**, contendo:

- **Model:** Representação das entidades do sistema  
- **Repository:** Acesso aos dados (JDBC/MySQL)  
- **Service:** Regras de negócio  
- **Controller:** Intermediação entre interface e lógica  
- **View:** Interface gráfica com Java Swing  

---

## 🗄️ Banco de Dados
O sistema utiliza **MySQL** para persistência dos dados.

O script de criação do banco está disponível no repositório:
