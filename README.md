# Padrões de Projeto com Java

Projeto de estudo do módulo **Explorando Padrões de Projetos na Prática com Java** (DIO / trilha Itaú Java com Inteligência Artificial).

## Padrões implementados

| Padrão | Pacote | O que demonstra |
|---|---|---|
| **Singleton** | `singleton` | Três formas: *lazy*, *eager* e *lazy holder* |
| **Strategy** | `strategy` | Um `Robo` que troca de `Comportamento` em tempo de execução |
| **Facade** | `facade` | Um único método (`migrarCliente`) escondendo `CepApi` + `CrmService` |

## Estrutura

```
src/main/java/me/dio/padroes/
├── Main.java
├── singleton/
├── strategy/
└── facade/
```

## Como executar

Requer JDK 11 ou superior.

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out me.dio.padroes.Main
```

No Windows (PowerShell):

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out me.dio.padroes.Main
```

## Próximos passos

- Padrões com Spring (API REST)
- Desafio de projeto do módulo
