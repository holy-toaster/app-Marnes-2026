<div align="center">

<img src="docs/design/icone-readme.png" width="112" alt="Ícone do app Estante">

# Estante

**Organize o que você lê. Descubra o que vale a pena ler.**

App Android para montar a sua estante de livros, acompanhar a leitura e encontrar novos títulos na Open Library.

![Kotlin](https://img.shields.io/badge/Kotlin-2.4.10-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Room](https://img.shields.io/badge/Room-2.8.5-3DDC84?logo=android&logoColor=white)
![Ktor](https://img.shields.io/badge/Ktor-3.6.1-087CFA?logo=ktor&logoColor=white)
![Android](https://img.shields.io/badge/Android-7.0%2B-E3A03A?logo=android&logoColor=white)

[Funcionalidades](#funcionalidades) · [Telas](#telas) · [Como executar](#como-executar) · [Arquitetura](#arquitetura) · [Tecnologias](#tecnologias)

</div>

---

## Telas

<div align="center">

| Estante | Pesquisa | Detalhes | Mais Avaliados |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/home.png" width="190"> | <img src="docs/screenshots/pesquisa.png" width="190"> | <img src="docs/screenshots/detalhes.png" width="190"> | <img src="docs/screenshots/ranking.png" width="190"> |

</div>

## Funcionalidades

| | |
|---|---|
| **Estante** | Todos os seus livros em um lugar, com filtros *Quero ler*, *Lendo* e *Lidos* e a barra de progresso de cada um. Funciona sem internet. |
| **Pesquisa** | Busca por título na Open Library, com capa e autor. Um toque adiciona o livro, e os que já estão salvos aparecem como *Na estante*. |
| **Detalhes** | Sinopse, progresso de 0 a 100% (o status muda sozinho: 0% Quero ler, 1–99% Lendo, 100% Lido), avaliação com estrelas, anotação pessoal e opção de remover. |
| **Mais Avaliados** | Ranking de 10 livros pela nota dos leitores ou dos críticos, com resenhas curtas. |

> [!NOTE]
> As notas e resenhas da tela **Mais Avaliados** são **dados de exemplo, fictícios**, guardados num arquivo do próprio app. Não representam avaliações reais.

Também foram tratados os casos de erro: sem internet, tempo esgotado e busca vazia mostram mensagens claras com a opção *Tentar de novo*, sem fechar o app. Ao girar o celular, a navegação vai para a lateral e a tela de Detalhes passa a ter duas colunas, sem perder o que estava aberto.

## Como executar

**Pelo Android Studio**

1. Clone o repositório:
   ```bash
   git clone https://github.com/holy-toaster/app-Marnes-2026.git
   ```
2. Abra a pasta no Android Studio e aguarde a sincronização do Gradle.
3. Escolha um emulador ou um celular com depuração USB e clique em **Run**.

**Pelo APK**

Instale o `app-release.apk` assinado, entregue no AVA, num celular com Android 7.0 ou superior.

### Requisitos

- Android Studio recente, compatível com o Android Gradle Plugin 9.3.3 (Gradle 9.5.0).
- JDK que acompanha o Android Studio (o código usa compatibilidade Java 11).
- `minSdk` 24 (Android 7.0) · `targetSdk` 37.
- Internet apenas para a busca e a sinopse.

## Arquitetura

O app segue **MVVM**: cada tela observa o estado do seu ViewModel, que acessa os dados só pelos repositórios. As telas não conhecem o banco nem a rede.

```mermaid
flowchart LR
    UI["Telas<br/>(Jetpack Compose)"] -->|ações| VM["ViewModels<br/>(StateFlow)"]
    VM -->|estado| UI
    VM --> REPO["Repositórios"]
    REPO --> ROOM[("Room<br/>estante local")]
    REPO --> API["Ktor<br/>Open Library"]
    REPO --> JSON["JSON local<br/>notas de exemplo"]
```

```
com.gabriel.estante
├── ui
│   ├── estante      tela Estante + ViewModel
│   ├── busca        tela Pesquisa + ViewModel
│   ├── detalhe      tela Detalhes + ViewModel
│   ├── ranking      tela Mais Avaliados + ViewModel
│   ├── navigation   rotas, barra inferior e menu lateral
│   └── theme        cores, tipografia e tema
└── data
    ├── local        Room: entidade, DAO e banco
    ├── remote       cliente Ktor da Open Library
    └── repository   repositórios usados pelos ViewModels
```

## Tecnologias

| Para quê | Biblioteca | Versão |
|---|---|---|
| Linguagem | Kotlin | 2.4.10 |
| Interface | Jetpack Compose (BOM) + Material 3 | 2026.02.01 |
| Navegação | Navigation Compose | 2.10.2 |
| Estado (MVVM) | Lifecycle ViewModel | 2.11.0 |
| Banco local | Room (com KSP 2.3.14) | 2.8.5 |
| Rede | Ktor Client + corrotinas | 3.6.1 |
| JSON | kotlinx.serialization | 1.13.0 |
| Imagens | Coil | 3.6.3 |
| Dados de livros | [Open Library API](https://openlibrary.org/developers/api) | — |

## Documentação

- [Diário de IA](docs/diario-ia.md): registro de como a IA foi usada em cada etapa.
- Ícone em alta resolução: [`docs/design/icone.png`](docs/design/icone.png).

## Autores

Gabriel Botelho · Isaque Rocha · Kaio Vinicyus · Lucas Colombo

<sub>Programação Mobile · Prof. Msc. Marnes Cassule · UNASP-SP · 2026/2</sub>
