# 🚀 Guia de Deploy - Projeto Invicto

## ✅ Checklist Pré-Deploy

### 1. Conteúdo
- [ ] Substituir todas as imagens placeholder por imagens reais
- [ ] Atualizar informações de contato (telefone, email)
- [ ] Configurar links das redes sociais
- [ ] Revisar todos os textos e preços
- [ ] Testar formulário de contato

### 2. SEO e Meta Tags
- [ ] Atualizar URLs no sitemap.xml
- [ ] Configurar Google Analytics (gtag)
- [ ] Verificar meta descriptions
- [ ] Testar Open Graph tags
- [ ] Configurar Google Search Console

### 3. Performance
- [ ] Otimizar imagens (WebP, compressão)
- [ ] Minificar CSS e JS (se necessário)
- [ ] Configurar compressão GZIP no servidor
- [ ] Testar velocidade no PageSpeed Insights
- [ ] Verificar funcionamento offline (PWA)

## 🌐 Deploy em Diferentes Plataformas

### Netlify (Recomendado)
1. Conecte seu repositório GitHub
2. Configure build settings:
   - Build command: (deixe vazio)
   - Publish directory: `/`
3. Configure redirects em `_redirects`:
   ```
   /*    /index.html   200
   ```
4. Configure headers em `_headers`:
   ```
   /*
     X-Frame-Options: DENY
     X-XSS-Protection: 1; mode=block
     X-Content-Type-Options: nosniff
   ```

### Vercel
1. Importe projeto do GitHub
2. Configure:
   - Framework Preset: Other
   - Build Command: (deixe vazio)
   - Output Directory: (deixe vazio)
3. Configure domínio customizado

### GitHub Pages
1. Ative GitHub Pages no repositório
2. Configure source para main branch
3. Acesse via username.github.io/projeto-invicto

### Servidor Tradicional (cPanel/FTP)
1. Faça upload de todos os arquivos
2. Configure SSL/HTTPS
3. Configure redirects no .htaccess:
   ```apache
   RewriteEngine On
   RewriteCond %{HTTPS} off
   RewriteRule ^(.*)$ https://%{HTTP_HOST}%{REQUEST_URI} [L,R=301]
   ```

## 🔧 Configurações Pós-Deploy

### 1. Google Analytics
Adicione o código no `<head>` do index.html:
```html
<!-- Google Analytics -->
<script async src="https://www.googletagmanager.com/gtag/js?id=GA_MEASUREMENT_ID"></script>
<script>
  window.dataLayer = window.dataLayer || [];
  function gtag(){dataLayer.push(arguments);}
  gtag('js', new Date());
  gtag('config', 'GA_MEASUREMENT_ID');
</script>
```

### 2. Google Search Console
1. Adicione propriedade no Search Console
2. Verifique propriedade via meta tag ou arquivo
3. Envie sitemap.xml
4. Configure Core Web Vitals

### 3. Facebook Pixel (Opcional)
```html
<!-- Facebook Pixel -->
<script>
  !function(f,b,e,v,n,t,s)
  {if(f.fbq)return;n=f.fbq=function(){n.callMethod?
  n.callMethod.apply(n,arguments):n.queue.push(arguments)};
  if(!f._fbq)f._fbq=n;n.push=n;n.loaded=!0;n.version='2.0';
  n.queue=[];t=b.createElement(e);t.async=!0;
  t.src=v;s=b.getElementsByTagName(e)[0];
  s.parentNode.insertBefore(t,s)}(window, document,'script',
  'https://connect.facebook.net/en_US/fbevents.js');
  fbq('init', 'YOUR_PIXEL_ID');
  fbq('track', 'PageView');
</script>
```

## 📧 Configuração do Formulário

### Opção 1: Netlify Forms
Adicione `netlify` ao form:
```html
<form netlify name="contact">
```

### Opção 2: Formspree
```html
<form action="https://formspree.io/f/YOUR_FORM_ID" method="POST">
```

### Opção 3: EmailJS
```javascript
emailjs.send("service_id", "template_id", {
    name: formData.get('name'),
    email: formData.get('email'),
    phone: formData.get('phone')
});
```

## 🔒 Segurança

### Headers de Segurança
Configure no servidor:
```
X-Frame-Options: DENY
X-XSS-Protection: 1; mode=block
X-Content-Type-Options: nosniff
Referrer-Policy: strict-origin-when-cross-origin
Content-Security-Policy: default-src 'self'
```

### SSL/HTTPS
- Obrigatório para PWA
- Configure certificado SSL
- Force redirect HTTP → HTTPS

## 📊 Monitoramento

### Ferramentas Essenciais
- Google Analytics
- Google Search Console
- PageSpeed Insights
- GTmetrix
- Hotjar (heatmaps)

### Métricas Importantes
- Core Web Vitals
- Taxa de conversão
- Tempo na página
- Taxa de rejeição
- Leads gerados

## 🐛 Troubleshooting

### PWA não instala
- Verificar HTTPS
- Verificar manifest.json
- Verificar service worker
- Testar em diferentes navegadores

### Formulário não funciona
- Verificar action do form
- Testar validação JavaScript
- Verificar console para erros
- Testar em diferentes dispositivos

### Performance baixa
- Otimizar imagens
- Ativar compressão GZIP
- Usar CDN
- Minificar assets

## 📱 Testes Finais

### Checklist de Testes
- [ ] Desktop (Chrome, Firefox, Safari, Edge)
- [ ] Mobile (iOS Safari, Android Chrome)
- [ ] Tablet (iPad, Android)
- [ ] Formulário de contato
- [ ] Links de navegação
- [ ] Menu mobile
- [ ] FAQ accordion
- [ ] Scroll to top
- [ ] PWA install
- [ ] Offline functionality

### Ferramentas de Teste
- BrowserStack (cross-browser)
- Google Mobile-Friendly Test
- Lighthouse (performance)
- WAVE (acessibilidade)

## 🎯 Otimização de Conversão

### A/B Tests Sugeridos
- Headlines da hero section
- Cores dos CTAs
- Preços dos planos
- Textos dos botões
- Posição do formulário

### Heatmaps
- Configure Hotjar ou similar
- Analise comportamento do usuário
- Otimize baseado nos dados

---

**🚀 Pronto para conquistar o digital! O Projeto Invicto está preparado para transformar visitantes em clientes.**