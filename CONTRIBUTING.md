# Guia de Contribuição

Obrigado por considerar contribuir com o Filmory! 🎉

## Como Contribuir

### 1. Fork o Projeto
- Clique no botão "Fork" no topo direito da página

### 2. Clone seu Fork
```bash
git clone https://github.com/seu-usuario/filmory.git
cd filmory
```

### 3. Configure o Upstream
```bash
git remote add upstream https://github.com/usuario-original/filmory.git
```

### 4. Crie uma Branch
```bash
git checkout -b feature/minha-nova-funcionalidade
```

### 5. Faça suas Alterações
- Escreva código limpo e bem documentado
- Siga as convenções de código Kotlin
- Adicione testes se aplicável

### 6. Commit suas Mudanças
```bash
git add .
git commit -m "feat: adiciona nova funcionalidade X"
```

### Padrão de Commits
Use o padrão [Conventional Commits](https://www.conventionalcommits.org/):

- `feat:` - Nova funcionalidade
- `fix:` - Correção de bug
- `docs:` - Documentação
- `style:` - Formatação
- `refactor:` - Refatoração
- `test:` - Testes
- `chore:` - Tarefas de manutenção

### 7. Push para seu Fork
```bash
git push origin feature/minha-nova-funcionalidade
```

### 8. Abra um Pull Request
- Vá até seu fork no GitHub
- Clique em "New Pull Request"
- Descreva suas mudanças detalhadamente

## Diretrizes de Código

### Kotlin Style Guide
- Use o [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Mantenha funções pequenas e focadas
- Use nomes descritivos para variáveis e funções

### Jetpack Compose
- Componentes devem ser reutilizáveis
- Use `remember` e `LaunchedEffect` apropriadamente
- Evite side effects desnecessários

### Arquitetura
- Respeite a separação de camadas (Data, Domain, Presentation)
- Use ViewModels para lógica de negócio
- Mantenha a UI stateless quando possível

## Reportar Bugs

Encontrou um bug? Abra uma [issue](https://github.com/usuario/filmory/issues) com:
- Descrição clara do problema
- Passos para reproduzir
- Comportamento esperado vs atual
- Screenshots (se aplicável)
- Versão do Android e dispositivo

## Sugerir Funcionalidades

Tem uma ideia? Abra uma [issue](https://github.com/usuario/filmory/issues) com:
- Descrição detalhada da funcionalidade
- Casos de uso
- Mockups ou exemplos (se possível)

## Dúvidas?

Sinta-se à vontade para abrir uma [discussion](https://github.com/usuario/filmory/discussions)!

---

Obrigado por contribuir! 🚀
