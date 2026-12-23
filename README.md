# Artist List

Projeto do desafio de 30 dias da Escola Nova Era Tech para aprender Jetpack Compose na prática.

O app mostra uma lista de artistas com foto, tempo da última vez online e uma imagem da obra. A interface é feita só com Compose: lista preguiçosa, cards, tema Material 3 e preview no Android Studio.

<img width="260" alt="Screenshot_20261001_095049" src="https://github.com/user-attachments/assets/6333efde-4463-4b65-87e8-2e74f607c732" />
<img width="260" alt="Screenshot_20261001_095058" src="https://github.com/user-attachments/assets/b914df36-ea07-42d2-93d4-0131023421ca" />


## Tecnologias

| Tecnologia | Versão |
| --- | --- |
| Kotlin | 2.2.10 |
| Kotlin Compose Compiler Plugin | 2.2.10 |
| Android Gradle Plugin | 9.4.1 |
| Jetpack Compose BOM | 2026.02.01 |
| Compose UI | via BOM |
| Material 3 | via BOM |
| Compose UI Tooling (Preview) | via BOM |
| AndroidX Activity Compose | 1.13.0 |
| AndroidX Core KTX | 1.19.1 |
| AndroidX Lifecycle Runtime | 2.11.0 |
| JUnit | 4.13.2 |
| AndroidX JUnit | 1.3.0 |
| Espresso | 3.7.0 |
| Compose UI Test | via BOM |

SDK do app:

- `minSdk` 24
- `compileSdk` 37
- `targetSdk` 37

## Como rodar

1. Abra o projeto no Android Studio.
2. Sincronize o Gradle.
3. Rode a configuração `app` em um emulador ou dispositivo com Android 7.0 (API 24) ou mais recente.

O preview de `ArtistCardRowPreview` fica em `app/src/main/java/br/com/escolanovaeratech/artistlist/MainActivity.kt`. Use o modo Split e atualize o painel depois de sincronizar o projeto.
