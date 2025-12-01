# ⚠️ CHECKLIST DE SEGURANÇA - ANTES DE FAZER PUSH

## ✅ Itens CRÍTICOS para verificar antes de subir para o GitHub:

### 1. Credenciais do Supabase
- [ ] Remover/comentar credenciais reais em `SupabaseClient.kt`
- [ ] Adicionar `SupabaseClient.kt` ao `.gitignore`
- [ ] Usar o arquivo `SupabaseClient.kt.template` como referência

### 2. API Keys do TMDB
- [ ] Remover chaves do `build.gradle.kts`
- [ ] Usar variáveis de ambiente ou `local.properties`

### 3. Arquivos Sensíveis
- [ ] Verificar que `.env` não está sendo commitado
- [ ] Verificar que `local.properties` está no `.gitignore`
- [ ] Verificar que `google-services.json` está protegido (se usar)
- [ ] Verificar que arquivos `.keystore` estão protegidos

### 4. Dados Pessoais
- [ ] Remover emails de teste do código
- [ ] Remover nomes reais de usuários
- [ ] Remover IDs de projetos pessoais

### 5. Verificação Final
```bash
# Execute antes de fazer commit:
git status

# Verifique se algum arquivo sensível aparece
# Se sim, adicione ao .gitignore imediatamente
```

## 🔒 Como Proteger suas Credenciais

### Opção 1: Usar local.properties (Recomendado)

1. Adicione ao `local.properties`:
```properties
supabase.url=https://seu-projeto.supabase.co
supabase.key=sua_chave_aqui
tmdb.api.key=sua_chave_aqui
tmdb.access.token=seu_token_aqui
```

2. Leia no `build.gradle.kts`:
```kotlin
val localProperties = Properties()
localProperties.load(FileInputStream(rootProject.file("local.properties")))

buildConfigField("String", "SUPABASE_URL", "\"${localProperties["supabase.url"]}\"")
buildConfigField("String", "SUPABASE_KEY", "\"${localProperties["supabase.key"]}\"")
```

### Opção 2: Usar Variáveis de Ambiente

```bash
export SUPABASE_URL="https://seu-projeto.supabase.co"
export SUPABASE_KEY="sua_chave"
```

## 🚨 Se Você Já Commitou Credenciais

### Remover do Histórico do Git:
```bash
# ATENÇÃO: Isso reescreve o histórico do git
git filter-branch --force --index-filter \
  "git rm --cached --ignore-unmatch app/src/main/java/com/filmory/data/supabase/SupabaseClient.kt" \
  --prune-empty --tag-name-filter cat -- --all

# Force push (cuidado!)
git push origin --force --all
```

### Revogar Credenciais:
1. Vá ao [Supabase Dashboard](https://supabase.com/dashboard)
2. Gere novas chaves
3. Atualize seu projeto local

## 📝 Boas Práticas

- ✅ Use `.env.example` para documentar variáveis necessárias
- ✅ Nunca faça commit de arquivos com credenciais reais
- ✅ Use templates (`.template`) para arquivos sensíveis
- ✅ Revise o `git diff` antes de cada commit
- ✅ Configure um pre-commit hook para validar

## 🛡️ Pre-commit Hook (Opcional)

Crie `.git/hooks/pre-commit`:
```bash
#!/bin/sh

# Verifica se arquivos sensíveis estão sendo commitados
if git diff --cached --name-only | grep -E "(SupabaseClient\.kt|google-services\.json|\.env)$"; then
    echo "⚠️  ATENÇÃO: Você está tentando commitar arquivos sensíveis!"
    echo "Verifique se as credenciais foram removidas."
    exit 1
fi

exit 0
```

```bash
chmod +x .git/hooks/pre-commit
```

---

**🔐 Lembre-se: A segurança das suas credenciais é sua responsabilidade!**
