# MyMovieCatalog 🎬

Um catálogo de filmes moderno desenvolvido para Android, consumindo a API do [The Movie Database (TMDB)](https://www.themoviedb.org/).

## Funcionalidades

- **Listagem de Filmes**: Navegação entre filmes Populares, Em Exibição, Mais Avaliados e Próximos Lançamentos.
- **Detalhes do Filme**: Informações completas sobre cada título, incluindo:
    - Sinopse detalhada.
    - Avaliações e comentários de usuários.
    - Sugestões de filmes similares.
- **Interface Moderna**: UI responsiva utilizando Material Design 3, com suporte a temas e transições suaves.
- **Splash Screen**: Tela de abertura personalizada.

##  Tecnologias Utilizadas

- **Linguagem**: [Kotlin](https://kotlinlang.org/)
- **Arquitetura**: MVVM (Model-View-ViewModel) seguindo os princípios de Clean Architecture.
- **Injeção de Dependência**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Rede**: [Retrofit](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson)
- **Carregamento de Imagens**: [Glide](https://github.com/bumptech/glide) e [Coil](https://coil-kt.github.io/coil/)
- **Assincronismo**: [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & Flow
- **UI Components**: 
    - Mix de View System (XML) e [Jetpack Compose](https://developer.android.com/jetpack/compose).
    - ConstraintLayout, RecyclerView, NestedScrollView.
- **View Binding**: Para integração segura com layouts XML.

## Estrutura do Projeto

O projeto está organizado seguindo boas práticas de modularização por camadas:
- `data`: Implementação de repositórios, fontes de dados (API) e DTOs.
- `domain`: Modelos de domínio e definições de interfaces de repositório.
- `ui`: Activities, Fragments, ViewModels e componentes de UI (Compose/XML).
- `di`: Módulos de injeção de dependência do Hilt.

## Configuração

Para rodar o projeto, você precisará de uma chave da API do TMDB:

1. Crie uma conta em [themoviedb.org](https://www.themoviedb.org/).
2. Gere sua API Key nas configurações de perfil.
3. No arquivo `local.properties` (ou conforme configurado no seu `build.gradle`), adicione:
   ```properties
   TMDB_API_KEY=SUA_CHAVE_AQUI
   ```

## Joao Pedro
