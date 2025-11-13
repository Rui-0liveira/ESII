# 🌍 Sistema de Cálculo de Emissões de Carbono no Transporte

## 📘 Descrição do Projeto

O **Sistema de Cálculo de Emissões de Carbono no Transporte** é uma aplicação desenvolvida no âmbito da unidade curricular **Engenharia de Software II (ESII)** do curso de **Licenciatura em Engenharia Informática (ESTG - IPP)**.

O sistema tem como objetivo **calcular e analisar as emissões de gases com efeito de estufa (GEE)** resultantes das **operações logísticas de transporte**, desde o **expedidor até ao destinatário**.
A solução permite avaliar o impacto ambiental das cadeias logísticas e apoiar decisões sustentáveis no planeamento de transportes.

---

## 🧩 Funcionalidades Principais

### 🧑‍💼 Utilizador (Responsável de Logística)

* Modelar a cadeia de transporte (TCE, TO e HO).
* Inserir dados **primários** (reais) ou **secundários** (médios).
* Calcular emissões (TTW, WTT, WTW) com base nos dados introduzidos.
* Gerar relatórios de emissões e intensidades por TCE, tipo de transporte ou cadeia completa.
* Importar e exportar dados em formato `.csv`.

### 🧮 Sistema

* Aplicar fórmulas de cálculo de emissões com base em fatores de emissão e consumo energético.
* Corrigir valores considerando **fatores de carga** e **regresso em vazio**.
* Apresentar indicadores agregados e normalizados para benchmarking.
* Permitir visualização gráfica dos resultados.

---

## 🧱 Arquitetura do Sistema

A aplicação segue uma **arquitetura modular em camadas**, promovendo separação de responsabilidades e testabilidade:

* **Frontend (UI):** Interface simples e intuitiva em JavaFX.
* **Backend:** Implementação do motor de cálculo e gestão de dados em **Java**.
* **Persistência:** Ficheiros CSV ou base de dados local (H2/SQLite).
* **Testes:** Desenvolvidos com **JUnit 5**, integrados com **Gradle** e relatórios **Jacoco**.
* **CI/CD:** Pipelines GitLab com execução automática de testes e análise estática (PMD + Checkstyle).

---

## 🧠 Tecnologias e Ferramentas

| Categoria         | Ferramentas / Tecnologias          |
| ----------------- | ---------------------------------- |
| Linguagem         | Java                               |
| IDE               | IntelliJ IDEA / Eclipse            |
| Build & CI        | Gradle + GitLab CI/CD              |
| Testes            | JUnit 5 + Jacoco                   |
| Análise de Código | PMD + Checkstyle                   |
| SCM / Repositório | Git + GitLab                       |
| Gestão Ágil       | GitLab Issues, Boards e Milestones |
| Documentação      | PlantUML, Markdown                 |
| Relatórios        | CSV + Dashboards exportáveis       |

---

## 📅 Estrutura das Milestones (SCRUM)

| Milestone               | Objetivo                               | Entregáveis Principais                                     |
| ----------------------- | -------------------------------------- | ---------------------------------------------------------- |
| **Pre-Game**            | Planeamento e configuração inicial     | SCM Plan, Arquitetura, Product Backlog                     |
| **Sprint 1**            | Modelação e primeiros cálculos         | Diagrama de Classes, Casos de Teste, Implementação Inicial |
| **Sprint 2**            | Cálculos avançados e dados secundários | Cálculo WTW, Integração de datasets, Testes e Métricas     |
| **Sprint 3**            | Visualização e relatórios              | Interface JavaFX, Filtros, Exportação CSV                  |
| **Sprint 4 / Pos-Game** | Refinação e entrega final              | Relatórios, Vídeo de Demonstração, Documentação Final      |

---

## 🚀 Organização no GitLab

* **Issues:** estruturadas como *user stories* e *tasks*, com labels (`backend`, `testing`, `docs`, `qa`, etc.).
* **Boards:** gestão ágil tipo *Kanban* — *Backlog → To Do → In Progress → Review → Done*.
* **Milestones:** mapeadas para sprints semanais (4 sprints + entrega final).
* **Merge Requests:** revisão obrigatória antes de integração no `main`.
* **Pipelines:** execução automática de builds, testes e relatórios PMD/Jacoco.

---

## 📂 Estrutura de Pastas

```
carbon-emissions/
│
├── src/
│   ├── main/java/...     # Código fonte da aplicação
│   ├── test/java/...     # Testes JUnit
│
├── docs/
│   ├── diagrams/         # Diagramas UML (PlantUML)
│   ├── reports/          # Relatórios e métricas
│
├── data/
│   ├── samples/          # Exemplos de CSVs e datasets
│
├── build.gradle
├── README.md
└── .gitlab-ci.yml
```

---

## 🎯 Objetivos de Aprendizagem

* Aplicar metodologias ágeis (SCRUM) ao desenvolvimento em equipa.
* Implementar práticas de **Test-Driven Development (TDD)**.
* Garantir a **qualidade do código** com métricas e ferramentas de inspeção.
* Compreender o **impacto ambiental da logística de transporte** e desenvolver um software que o quantifique.

---

## 📽️ Entrega Final

A entrega inclui:

* Código-fonte completo em Java.
* Testes unitários e relatórios de cobertura.
* Documentação técnica e vídeo de demonstração (≤ 2 minutos).
* Submissão via GitLab e Moodle (`ESII2526-GrupoXX-TP.zip`).

---