<div align="center">

<br/>

```
███╗   ██╗███████╗██╗  ██╗██╗   ██╗ █████╗ ██╗   ██╗██╗  ████████╗
████╗  ██║██╔════╝╚██╗██╔╝██║   ██║██╔══██╗██║   ██║██║  ╚══██╔══╝
██╔██╗ ██║█████╗   ╚███╔╝ ██║   ██║███████║██║   ██║██║     ██║   
██║╚██╗██║██╔══╝   ██╔██╗ ╚██╗ ██╔╝██╔══██║██║   ██║██║     ██║   
██║ ╚████║███████╗██╔╝ ██╗ ╚████╔╝ ██║  ██║╚██████╔╝███████╗██║   
╚═╝  ╚═══╝╚══════╝╚═╝  ╚═╝  ╚═══╝  ╚═╝  ╚═╝ ╚═════╝ ╚══════╝╚═╝   
```

<br/>

**🗄️ Plataforma inteligente de armazenamento digital**  
*Encontre, compare e avalie os melhores produtos de memória com precisão binária*

<br/>

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.5-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)](https://www.thymeleaf.org/)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)

<br/>

</div>

---

## 📖 Sobre o Projeto

**NexVault** (anteriormente ByteFit) é uma plataforma web completa para **descoberta, publicação e avaliação de produtos de armazenamento digital** — SSDs, HDs, pendrives, cartões de memória e muito mais.

A ideia central é simples mas poderosa: você diz **quanto de espaço precisa** e **quanto quer gastar**, e o sistema encontra o produto mais próximo do seu perfil — calculando tudo em nível binário, de *bytes* até *yottabytes*.

> *"Technology Designed for the Future"* — o lema da plataforma, que reflete a proposta de levar precisão técnica com design moderno.

---

## ✨ Funcionalidades

### 👤 Para Usuários Comuns
| Funcionalidade | Descrição |
|---|---|
| 🔍 **Busca inteligente** | Informe capacidade + orçamento e receba sugestões otimizadas |
| ⭐ **Favoritos** | Salve produtos para consultar depois |
| 💬 **Comentários** | Deixe opiniões nos produtos que quiser |
| 👍 **Avaliações** | Curta ou não-curta publicações |
| 📦 **Destaques** | Veja os produtos mais curtidos da plataforma |
| 🧪 **Experiências** | Explore relatos e reviews da comunidade |
| ❓ **FAQ** | Dúvidas frequentes respondidas |
| 👁️ **Filtro por publicante** | Veja todos os produtos de um vendedor específico |

### 🏪 Para Publicantes (Vendedores)
| Funcionalidade | Descrição |
|---|---|
| 📝 **Criar publicação** | Cadastre produtos com fotos, especificações e preço |
| ✏️ **Editar publicação** | Atualize informações dos seus produtos |
| 🗑️ **Excluir publicação** | Remova produtos do catálogo |
| 📊 **Painel pessoal** | Acompanhe suas publicações e métricas |
| 🖼️ **Upload de múltiplas imagens** | Até `100MB` por requisição, `20MB` por arquivo |
| 👤 **Perfil público** | Página com todos os seus produtos |

### 🔐 Para Administradores
| Funcionalidade | Descrição |
|---|---|
| 👥 **Gestão de usuários** | Visualize, edite e exclua contas |
| 📋 **Moderação de publicações** | Remova postagens inadequadas |
| ⚙️ **Painel admin** | Dashboard completo de controle |
| 🔑 **Alterar credenciais** | Edite nome, email, senha e foto do admin |
| 🛒 **Área de produtos** | Visão administrativa do catálogo |

---

## 🧠 O Motor de Busca — Como Funciona

O coração do NexVault é o algoritmo de busca por **capacidade + orçamento**, que usa matemática binária real para encontrar o produto ideal.

```
Usuário informa:
  ┌─────────────────────┐
  │  Capacidade: 500    │
  │  Unidade: GB        │
  │  Orçamento: R$ 200  │
  └─────────────────────┘
           │
           ▼
  ┌──────────────────────────────────────────┐
  │ 1. Para cada produto:                    │
  │    diferença = |cap_produto - 500 GB|    │
  │                                          │
  │ 2. Filtra produtos com menor diferença   │
  │    de capacidade (os mais próximos)      │
  │                                          │
  │ 3. Dentre esses, filtra os com menor     │
  │    diferença de preço (≈ R$ 200)         │
  └──────────────────────────────────────────┘
           │
           ▼
  ┌─────────────────────┐
  │  Produto ideal! ✅  │
  └─────────────────────┘
```

**Unidades suportadas:** `bytes → KB → MB → GB → TB → PB → EB → ZB → YB`

Cada produto armazena sua capacidade pré-convertida em **todas as unidades**, permitindo comparações instantâneas sem cálculo em tempo real.

---

## 🏗️ Arquitetura

```
bytefit/
├── 📁 controller/          → Rotas e lógica HTTP (55+ controllers)
│   ├── index.java          → Página inicial com produto destaque
│   ├── calculo.java        → 🧠 Motor de busca inteligente
│   ├── publicacao_postar.java → Upload e cadastro de produtos
│   ├── admin.java          → Painel administrativo
│   ├── favoritar.java      → Sistema de favoritos
│   ├── avaliacao.java      → Curtidas e avaliações
│   └── ...
│
├── 📁 model/               → Entidades do banco de dados
│   ├── user.java           → Usuário (com foto em bytea)
│   ├── publicacao.java     → Produto/publicação
│   ├── comentarios.java    → Comentários
│   ├── avaliacoes.java     → Curtidas
│   ├── favoritos.java      → Favoritos
│   ├── imagemPublicacao.java → Imagens dos produtos
│   └── DOMINIO.java        → Enum: ADMIN | USUARIO | PUBLICANTE
│
├── 📁 repository/          → Interfaces JPA (acesso ao banco)
│   ├── UserRepository
│   ├── PubliRepository
│   ├── ComentarioRepository
│   ├── AvaliacaoRepository
│   ├── FavoritePostRepository
│   └── ImagemRepository
│
├── 📁 seeder/              → Criação automática de usuários padrão
│   ├── Administrador.java  → Seed do admin no startup
│   └── Publicante.java     → Seed do publicante no startup
│
└── 📁 resources/
    ├── templates/          → ~50 templates Thymeleaf
    └── static/             → CSS e JS (index, experiencias)
```

---

## 🎭 Perfis de Acesso

O sistema possui **3 tipos de acesso** controlados pelo enum `DOMINIO`:

```
┌──────────────────────────────────────────────────────────┐
│                    DOMINIO (Enum)                        │
├────────────┬──────────────┬─────────────────────────────┤
│   ADMIN    │   PUBLICANTE │         USUARIO              │
├────────────┼──────────────┼─────────────────────────────┤
│ Painel adm │ Criar posts  │ Buscar produtos              │
│ Gerir users│ Editar posts │ Favoritar                    │
│ Moderar    │ Excluir posts│ Comentar                     │
│ Config.    │ Ver perfil   │ Avaliar                      │
│ Ver todos  │ Dashboard    │ Ver destaques                │
└────────────┴──────────────┴─────────────────────────────┘
```

O **login** verifica o DOMINIO do usuário e redireciona automaticamente para a área correta:
- `ADMIN` → `/Admin/home`
- `PUBLICANTE` → `/publicante/home`  
- `USUARIO` → `/view`

---

## 🚀 Como Rodar

### Pré-requisitos

- **Java 21+**
- **PostgreSQL** (banco de dados)
- **Maven** (ou use o `mvnw` incluso)

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/bytefit.git
cd bytefit
```

### 2. Configure o banco de dados

Edite `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bytefit
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

> O JPA está configurado com `ddl-auto=update`, então as tabelas são criadas automaticamente.

### 3. Execute a aplicação

```bash
# Com Maven Wrapper (recomendado)
./mvnw spring-boot:run

# Ou com Maven instalado
mvn spring-boot:run
```

### 4. Acesse no navegador

```
http://localhost:8080
```

---

## 🔐 Usuários Padrão (Seeders)

Ao iniciar a aplicação, dois usuários são criados automaticamente caso não existam:

| Perfil | Email | Senha |
|---|---|---|
| 🏪 Publicante | `ironMynd2004@gmail.com` | `IronMynd2004` |

> ⚠️ **Troque as senhas em produção!** As senhas são criptografadas com **BCrypt** antes de serem salvas.

---

## 🛠️ Stack Tecnológica

| Camada | Tecnologia |
|---|---|
| **Backend** | Java 21 + Spring Boot 3.4.5 |
| **Web MVC** | Spring Web (controllers + REST) |
| **Templates** | Thymeleaf (server-side rendering) |
| **Persistência** | Spring Data JPA + Hibernate |
| **Banco de dados** | PostgreSQL |
| **Segurança** | Spring Security Crypto (BCrypt) |
| **Upload** | Spring Multipart (20MB/arquivo, 100MB/req) |
| **Build** | Apache Maven |
| **Dev tools** | Spring DevTools + LiveReload |
| **Fontes** | Google Fonts (Syne + DM Sans) |

---

## 📋 Categorias de Produtos Suportadas

O campo `categoria` suporta qualquer texto, mas os produtos costumam ser classificados como:

- 💾 **SSD** — NVMe, SATA, M.2
- 🖴 **HD** — HDD interno/externo
- 🔌 **Pendrive** — Flash USB
- 📦 **Cartão de memória** — SD, microSD
- 🗃️ **NAS / Storage** — Armazenamento em rede

Cada produto também registra a **interface** (`nomeDaInterface`): `USB`, `PCIe`, `SATA`, `NVMe Gen4`, `NVMe Gen5`, etc.

---

## 🗺️ Mapa de Rotas

```
GET  /                    → Index (produto destaque)
GET  /view                → Listagem geral
GET  /produtos            → Catálogo de produtos
GET  /destaques           → Mais curtidos
GET  /experiencias        → Reviews e experiências
GET  /sobre               → Sobre a plataforma
GET  /FAQ                 → Perguntas frequentes

POST /calculo             → 🧠 Busca por capacidade + orçamento
GET  /resultado           → Exibe resultado da busca

GET  /singin              → Tela de cadastro
GET  /login               → Tela de login
GET  /logout              → Encerrar sessão

GET  /publicante/home     → Dashboard do publicante
POST /publicar            → Criar nova publicação
GET  /publicante/nova     → Formulário de nova publicação

GET  /Admin/home          → Painel administrativo
GET  /Admin/users         → Lista de usuários
GET  /Admin/public        → Publicações (admin)
```

---

## 📁 Templates de Página

O projeto inclui mais de **50 templates Thymeleaf** organizados por funcionalidade:

```
templates/
├── index.html, login.html, singin.html, sobre.html, FAQ.html
├── Admin/           → home, users, public, produtos, settings
├── publicante/      → home, nova, perfil, publicacoes
├── favoritos/       → favoritos, sucesso, erro...
├── comentar/        → comentar, sucesso, erro
├── curtidas/        → confirmação, bloqueado
├── editar/          → formulário, sucesso, erro
├── excluir/         → confirmação, sucesso, erro
├── deletar_user/    → confirmação, sucesso, erro
├── postagens/       → ver (detalhes do produto)
├── filtro/          → resultado, não encontrado
└── ...              → páginas de erro (403, 409, etc.)
```

---

## 🤝 Contribuindo

Pull requests são bem-vindos! Para mudanças maiores, abra uma issue primeiro descrevendo o que você gostaria de alterar.

1. Fork o projeto
2. Crie uma branch: `git checkout -b feature/minha-feature`
3. Commit suas mudanças: `git commit -m 'feat: adiciona minha feature'`
4. Push para a branch: `git push origin feature/minha-feature`
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está sob licença privada. Consulte o autor para uso comercial.

---

<div align="center">

**Feito com ☕ Java e muito amor por armazenamento de dados**

*NexVault — Where Every Byte Counts*

</div>