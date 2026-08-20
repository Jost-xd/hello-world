# hello-world
# EstufaControl

Aplicativo Android para monitoramento e controle remoto de estufas agropecuárias.

> Este documento é o rascunho inicial do projeto (Módulo 1) e será atualizado incrementalmente ao longo da disciplina até a entrega final no Módulo 8.

---

## 1. Descrição do projeto

O **EstufaControl** é um aplicativo móvel voltado ao monitoramento e controle remoto de estufas agropecuárias. A proposta é integrar sensores de campo (temperatura, umidade do ar, umidade do solo e luminosidade) e atuadores (irrigação, ventilação e iluminação artificial) a uma interface móvel intuitiva, permitindo que o produtor rural acompanhe em tempo real as condições ambientais internas da estufa e atue remotamente sobre os equipamentos instalados.

A solução segue arquitetura cliente-servidor: dispositivos IoT instalados na estufa coletam os dados ambientais e os transmitem via Wi-Fi/MQTT a um servidor intermediário responsável pelo armazenamento e processamento das informações. O aplicativo Android consome esses dados por meio de requisições à API do servidor, exibindo-os em formato de painel (dashboard) e permitindo o envio de comandos de controle aos atuadores.

O projeto também contempla um módulo administrativo, para configuração de parâmetros críticos, gerenciamento de usuários com diferentes níveis de permissão e supervisão de múltiplas estufas, cenário comum em propriedades de médio e grande porte.

## 2. Declaração do problema

O monitoramento manual de estufas agropecuárias é uma prática comum, porém apresenta limitações relevantes:

- **Falta de monitoramento contínuo**: variáveis como temperatura e umidade podem oscilar rapidamente, e a verificação manual periódica não garante resposta em tempo hábil a condições adversas.
- **Perdas na produção**: exposição prolongada a condições fora da faixa ideal (calor excessivo, baixa umidade do solo, falta de ventilação) compromete o desenvolvimento das culturas e pode gerar prejuízo financeiro direto.
- **Dependência de deslocamento físico**: em propriedades onde o produtor não está constantemente no local, decisões corretivas (ligar irrigação, abrir ventilação) ficam atrasadas até a próxima visita à estufa.
- **Ausência de histórico de dados**: sem registro sistemático das condições ambientais, é difícil identificar padrões, antecipar problemas ou justificar ajustes no manejo.
- **Desperdício de recursos**: irrigação e ventilação acionadas de forma manual e não otimizada tendem a gerar consumo desnecessário de água e energia.

O EstufaControl busca resolver esse conjunto de problemas ao oferecer monitoramento remoto em tempo real, alertas automáticos e controle remoto dos atuadores, reduzindo a dependência da presença física constante do produtor e diminuindo o risco de perdas por falha no manejo ambiental.

## 3. Plataforma

- **Sistema operacional:** Android (nativo)
- **Linguagem:** Kotlin
- **IDE:** Android Studio
- **Versão mínima sugerida:** Android 8.0 (API 26), compatível com a maioria dos dispositivos em uso no meio rural
- **Comunicação com o backend:** requisições HTTP/REST (Retrofit) e, futuramente, MQTT para dados em tempo real dos sensores
- **Justificativa da escolha:** o Android foi escolhido pela ampla adoção no público-alvo (produtores rurais e operadores de estufa), menor custo de dispositivos compatíveis e possibilidade de distribuição facilitada via APK/Play Store, sem a necessidade de manter versões paralelas para outras plataformas nesta fase do projeto.

## 4. Interface do usuário e interface do administrador

O aplicativo possui dois perfis de acesso, cada um com uma interface própria:

### 4.1 Interface do usuário (produtor/operador)
- Tela de login
- Dashboard com leitura em tempo real de temperatura, umidade do ar e umidade do solo
- Painel de alertas (condições fora da faixa ideal)
- Controles manuais para ventilação e irrigação
- Gráfico com histórico das últimas 24 horas

### 4.2 Interface do administrador
- Seleção entre múltiplas estufas cadastradas
- Gerenciamento de usuários/operadores
- Configuração dos limites de alerta (temperatura máxima, umidade mínima do solo e do ar)
- Visualização de sensores e atuadores conectados
- Geração e exportação de relatórios

## 5. Funcionalidades principais

- Monitoramento em tempo real das variáveis ambientais da estufa
- Alertas automáticos quando uma variável sai da faixa configurada
- Controle remoto de irrigação, ventilação e iluminação
- Histórico de dados com visualização em gráfico
- Gerenciamento de múltiplas estufas (perfil administrador)
- Cadastro e controle de permissões de usuários (perfil administrador)
- Configuração de limites/regras de automação (perfil administrador)
- Exportação de relatórios de acompanhamento

## 6. Design (wireframes)

Os wireframes iniciais contemplam três telas principais: **Login**, **Dashboard do produtor** e **Painel do administrador**. A representação visual está disponível no arquivo [`wireframes/wireframes-estufa.svg`](wireframes/wireframes-estufa.svg), incluído neste repositório.

- **Login:** campos de usuário e senha, com identificação visual do aplicativo.
- **Dashboard do produtor:** cartões com temperatura, umidade do ar e umidade do solo; área de alertas; botões de controle rápido (ventilação/irrigação); gráfico de histórico.
- **Painel do administrador:** seletor de estufa, gestão de usuários, configuração de limites de alerta, status de sensores/atuadores e acesso a relatórios.

---

## Estrutura do repositório

```
EstufaControl/
├── README.md
├── wireframes/
│   └── wireframes-estufa.svg
└── app/
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/estufacontrol/app/
        │   ├── MainActivity.kt        (Login)
        │   ├── DashboardActivity.kt   (Interface do produtor)
        │   ├── AdminActivity.kt       (Interface do administrador)
        │   └── model/SensorData.kt
        └── res/
            ├── layout/
            └── values/
```

## Status do projeto

Rascunho inicial (Módulo 1) — estrutura de navegação e telas implementadas com dados simulados (mock). Integração real com sensores/servidor será incorporada nos módulos seguintes.



