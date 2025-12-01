# Filmory 🎬

<div align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose">
  <img src="https://img.shields.io/badge/Supabase-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white" alt="Supabase">
</div>

<br>

<div align="center">
  <h3>🎥 Organize filmes e séries com amigos 🍿</h3>
  <p>Um aplicativo Android premium para gerenciar listas, sortear conteúdo e desafiar amigos</p>
</div>

---

## 📱 Sobre o Projeto

**Filmory** é um aplicativo Android moderno desenvolvido em **Kotlin** com **Jetpack Compose** que permite gerenciar suas listas de filmes e séries de forma intuitiva. Com design inspirado em plataformas de streaming premium, o app oferece uma experiência fluida e agradável.

### ✨ Funcionalidades

- 🎬 **Listas Personalizadas** - Crie e organize suas listas de filmes e séries
- 🎲 **Sorteio Inteligente** - Sorteie conteúdo com filtros por gênero, ano e duração
- ⭐ **Avaliações** - Avalie e comente sobre o que assistiu
- 🏆 **Desafios Semanais** - Complete desafios e ganhe pontos
- 📅 **Agenda** - Organize sessões de cinema com amigos
- 🔍 **Busca Avançada** - Integração com TMDB para acessar milhares de títulos
- 👤 **Perfil Social** - Siga amigos e veja o que estão assistindo

---

## 🎨 Design

Interface moderna com **Material Design 3**, utilizando paleta de cores inspirada em plataformas de streaming premium:

- **Dark Mode** - Tema escuro predominante para conforto visual
- **Animações Fluidas** - Transições suaves entre telas
- **Cards Interativos** - Interface intuitiva e responsiva
- **Ícones Personalizados** - Visual único e profissional

---

## 🏗️ Arquitetura

O projeto segue os princípios da **Clean Architecture** e **MVVM**:

```
app/
├── data/
│   ├── remote/        # APIs (TMDB)
│   ├── supabase/      # Backend (Supabase)
│   └── repository/    # Repositórios
├── domain/
│   ├── model/         # Modelos de domínio
│   └── usecase/       # Casos de uso
├── presentation/
│   ├── auth/          # Autenticação
│   ├── home/          # Tela principal
│   ├── list/          # Listas
│   ├── profile/       # Perfil
│   └── ...
└── ui/
    ├── components/    # Componentes reutilizáveis
    └── theme/         # Tema e cores
```

### 🔧 Tecnologias Utilizadas

#### Core
- **Kotlin** - Linguagem principal
- **Jetpack Compose** - UI moderna e declarativa
- **Material Design 3** - Design system

#### Arquitetura
- **MVVM** - Padrão de arquitetura
- **Hilt** - Injeção de dependências
- **Coroutines** - Programação assíncrona
- **Flow** - Streams de dados reativos

#### Backend & Database
- **Supabase** - Backend as a Service
  - Authentication (Email, OAuth)
  - PostgreSQL Database
  - Storage (imagens de perfil/banner)
  - Row Level Security (RLS)

#### APIs & Network
- **Retrofit** - Cliente HTTP
- **OkHttp** - Interceptors e logging
- **Gson** - Serialização JSON
- **TMDB API** - Dados de filmes e séries

#### UI & Assets
- **Coil** - Carregamento de imagens
- **Accompanist** - Bibliotecas complementares
- **Material Icons Extended** - Ícones

#### Local Storage
- **DataStore** - Preferências do usuário

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos

- Android Studio Hedgehog ou superior
- JDK 17
- Android SDK (mínimo API 24)
- Conta no [TMDB](https://www.themoviedb.org/settings/api) (API Key)
- Conta no [Supabase](https://supabase.com) (URL + Anon Key)

### Configuração

#### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/filmory.git
cd filmory
```

#### 2. Configure as API Keys

##### TMDB API (app/build.gradle.kts)
```kotlin
buildConfigField("String", "TMDB_API_KEY", "\"sua_api_key\"")
buildConfigField("String", "TMDB_ACCESS_TOKEN", "\"seu_token\"")
```

##### Supabase (app/src/main/java/com/filmory/data/supabase/SupabaseClient.kt)
```kotlin
private const val SUPABASE_URL = "https://seu-projeto.supabase.co"
private const val SUPABASE_KEY = "sua_anon_key"
```

> ⚠️ **Importante**: Nunca commite suas chaves de API no GitHub. Use variáveis de ambiente ou arquivos `.properties` ignorados pelo git.

#### 3. Configure o Supabase

##### Crie as tabelas no SQL Editor:

```sql
-- Tabela de Usuários
CREATE TABLE users (
  id UUID PRIMARY KEY DEFAULT auth.uid(),
  user_id TEXT UNIQUE NOT NULL,
  name TEXT NOT NULL,
  email TEXT NOT NULL,
  birth_date TEXT,
  bio TEXT DEFAULT '',
  location TEXT DEFAULT '',
  photo_url TEXT,
  banner_url TEXT,
  favorite_genres INTEGER[] DEFAULT '{}',
  total_points INTEGER DEFAULT 0,
  completed_challenges INTEGER DEFAULT 0,
  posts_count INTEGER DEFAULT 0,
  followers_count INTEGER DEFAULT 0,
  following_count INTEGER DEFAULT 0,
  created_at TIMESTAMPTZ DEFAULT NOW(),
  updated_at TIMESTAMPTZ DEFAULT NOW()
);

-- Tabela de Relacionamentos (Follows)
CREATE TABLE follows (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  follower_id UUID REFERENCES users(id) ON DELETE CASCADE,
  following_id UUID REFERENCES users(id) ON DELETE CASCADE,
  created_at TIMESTAMPTZ DEFAULT NOW(),
  UNIQUE(follower_id, following_id)
);

-- Habilite Row Level Security
ALTER TABLE users ENABLE ROW LEVEL SECURITY;
ALTER TABLE follows ENABLE ROW LEVEL SECURITY;

-- Políticas de Segurança
CREATE POLICY "Users can view all profiles"
  ON users FOR SELECT
  USING (true);

CREATE POLICY "Users can create their own profile"
  ON users FOR INSERT
  WITH CHECK (auth.uid() = id OR auth.uid()::text = user_id);

CREATE POLICY "Users can update their own profile"
  ON users FOR UPDATE
  USING (auth.uid() = id OR auth.uid()::text = user_id);
```

##### Configure Storage Buckets:
- Crie buckets: `profile-photos` e `banner-photos`
- Defina como públicos se desejar URLs públicas

##### (Opcional) Desabilite confirmação de email:
- Vá em Authentication > Settings > Email Auth
- Desmarque "Enable email confirmations" (apenas para desenvolvimento)

#### 4. Build e Run

```bash
./gradlew assembleDebug
```

Ou rode direto do Android Studio com `Run > Run 'app'`

---

## 📦 Estrutura do Banco de Dados

### Tabelas Principais

- **users** - Dados dos usuários
- **follows** - Relacionamentos entre usuários
- **lists** - Listas de filmes/séries (futuro)
- **watchlist** - Filmes/séries para assistir (futuro)
- **ratings** - Avaliações (futuro)
- **challenges** - Desafios semanais (futuro)

---

## 🔐 Segurança

- ✅ Row Level Security (RLS) habilitado
- ✅ Políticas de acesso configuradas
- ✅ Autenticação via Supabase Auth
- ✅ Tokens JWT seguros
- ⚠️ API Keys devem ser mantidas em variáveis de ambiente

---

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Fork o projeto
2. Crie uma branch (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

---

## 📝 Roadmap

- [ ] Sistema de listas colaborativas
- [ ] Chat entre usuários
- [ ] Notificações push
- [ ] Integração com mais APIs de streaming
- [ ] Sistema de achievements
- [ ] Modo offline
- [ ] Widget para home screen
- [ ] Suporte a tablets

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

## 👨‍💻 Autor

Desenvolvido com ❤️ por **Eduardo Martin**

---

## 🙏 Agradecimentos

- [TMDB](https://www.themoviedb.org/) - API de filmes e séries
- [Supabase](https://supabase.com/) - Backend as a Service
- [Material Design](https://m3.material.io/) - Design System
- [Jetpack Compose](https://developer.android.com/jetpack/compose) - UI Framework

---

<div align="center">
  <p>⭐ Se este projeto te ajudou, considere dar uma estrela!</p>
</div>
