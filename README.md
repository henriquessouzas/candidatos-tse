# Candidatos TSE

![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?logo=thymeleaf&logoColor=white)

Consulta dos candidatos de Minas Gerais nas eleições de 2026, feita com os dados abertos do TSE. Prova da disciplina de DIAW, na PUC Minas.

![Lista de candidatos com filtros](docs/telas/candidatos.png)

## Funcionalidades

- Busca por nome, nome de urna ou número
- Filtros por cargo e partido, combináveis com a busca
- Cards com número, cargo, partido, idade, ocupação e escolaridade

> **Limitação conhecida:** os cards mostram "Sem foto". As imagens estão no repositório, mas em uma pasta e com nomes diferentes dos que a tela procura.

## Como rodar

Requer JDK 25.

```bash
git clone https://github.com/henriquessouzas/candidatos-tse.git
cd candidatos-tse
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`. Depois abra http://localhost:8080.

Os filtros também funcionam pela URL, com os parâmetros opcionais `cargo`, `partido` e `texto`.

## Como funciona

1. Ao iniciar, `CandidatosTseService` lê o CSV do TSE uma única vez e guarda os candidatos em memória, ordenados por nome de urna.
2. `CandidaosTseController` recebe os filtros em `GET /` e consulta o serviço.
3. O Thymeleaf monta a página `index.html` com o resultado.

O CSV usa `;` como separador e codificação `ISO-8859-1`; a leitura é feita com [opencsv](https://opencsv.sourceforge.net/).

## Fonte dos dados

[Dados Abertos do TSE: Candidatos 2026](https://dadosabertos.tse.jus.br/dataset/candidatos-2026)
