# hello-world
Repositório para prática de fluxo e desenvolvimento do aplicativo solicitado na matéria: 


EstufaMonitor — Monitoramento Inteligente de Parâmetros de Estufas Agrícolas
Status: Rascunho inicial do projeto (etapa de proposta/relatório técnico)

1. Descrição do Projeto
O EstufaMonitor é um aplicativo mobile (com painel administrativo web complementar) voltado ao monitoramento em tempo real dos parâmetros ambientais de estufas agrícolas, como temperatura, umidade do ar, umidade do solo, luminosidade e concentração de CO₂.
O sistema é alimentado por uma rede de sensores IoT instalados dentro da estufa, que enviam periodicamente as leituras para um servidor/backend, o qual processa, armazena o histórico dos dados e os disponibiliza ao produtor rural por meio do aplicativo. Além do monitoramento passivo, o app permite o acionamento remoto de atuadores (irrigação, ventilação, cortinas de sombreamento, iluminação suplementar), possibilitando tanto o controle manual quanto rotinas automatizadas baseadas em limites (thresholds) configuráveis.

2. Problema que o Aplicativo Pretende Resolver
Pequenos e médios produtores que utilizam estufas frequentemente enfrentam os seguintes desafios:
•	Falta de monitoramento contínuo: a verificação manual das condições da estufa (temperatura, umidade, etc.) é feita poucas vezes ao dia, o que pode não detectar variações bruscas ocorridas em outros horários (madrugada, por exemplo).
•	Perdas na produção: oscilações não percebidas a tempo (calor excessivo, solo seco, baixa luminosidade) podem comprometer o desenvolvimento das culturas e causar prejuízos financeiros.
•	Processos manuais e ineficientes: irrigação e ventilação ligadas/desligadas manualmente geram desperdício de água/energia e dependem da disponibilidade do produtor no local.
•	Ausência de dados históricos: sem um histórico organizado, é difícil identificar padrões e tomar decisões técnicas para melhorar o manejo da estufa.
•	Gestão de múltiplas estufas: produtores com mais de uma estufa/propriedade não têm uma visão centralizada de todos os ambientes.
O EstufaMonitor busca resolver esses problemas oferecendo monitoramento remoto em tempo real, alertas automáticos, automação de atuadores e histórico de dados acessíveis de qualquer lugar, por meio do smartphone.



3. Plataforma Escolhida
•	Aplicativo do produtor (usuário final): Android, desenvolvido com Flutter, visando futura portabilidade para iOS com baixo retrabalho.
•	Painel administrativo: aplicação web responsiva, utilizada por administradores do sistema/técnicos para configuração de sensores, estufas e usuários.
•	Camada de comunicação com sensores: protocolo MQTT (leve, baixo consumo, adequado para dispositivos IoT como ESP32/ESP8266 com sensores DHT22, higrômetros de solo, LDR e sensores de CO₂).
Justificativa da escolha: Android foi priorizado por ser a plataforma mais acessível ao público-alvo (produtores rurais) em termos de custo de dispositivo e penetração de mercado no Brasil. O uso do Flutter permite reaproveitar a maior parte do código para uma futura versão iOS.

4. Interfaces do Sistema
4.1 Interface do Usuário (Produtor Rural)
Tela voltada ao uso no dia a dia, com foco em simplicidade e leitura rápida das informações:
•	Dashboard/Início: cartões com leituras em tempo real (temperatura, umidade do ar, umidade do solo, luminosidade), com indicação visual (cor) de status (ideal, atenção, crítico).
•	Alertas/Notificações: lista de eventos e alertas gerados quando algum parâmetro sai da faixa configurada.
•	Histórico: gráficos de variação dos parâmetros ao longo do tempo (24h, 7 dias, 30 dias).
•	Controle de Atuadores: acionamento manual de irrigação, ventilação e iluminação, além de visualização do modo automático.
•	Ajustes/Perfil: preferências de notificação, seleção de estufa (para quem possui mais de uma) e dados da conta.
4.2 Interface do Administrador
Painel web voltado à configuração técnica do sistema, geralmente utilizado por um técnico responsável ou pelo próprio produtor em um papel mais avançado:
•	Gestão de Estufas: cadastro, edição e remoção de estufas monitoradas.
•	Gestão de Sensores e Atuadores: vinculação de dispositivos físicos às estufas, status de conexão (online/offline).
•	Gestão de Usuários: cadastro de usuários e definição de permissões (administrador x usuário padrão).
•	Configuração de Limites (Thresholds): definição dos valores mínimos e máximos aceitáveis para cada parâmetro, por estufa/cultura.
•	Logs do Sistema: histórico de eventos, falhas de conexão de sensores e ações realizadas.

5. Principais Funcionalidades
•	 Monitoramento em tempo real de temperatura, umidade do ar, umidade do solo, luminosidade e CO₂.
•	 Alertas e notificações push quando parâmetros saem da faixa ideal configurada.
•	 Controle remoto (manual ou automático) de irrigação, ventilação, sombreamento e iluminação.
•	 Histórico de dados com gráficos e exportação de relatórios.
•	 Gestão de múltiplas estufas por um mesmo usuário/propriedade.
•	 Autenticação de usuários com níveis de permissão (administrador e usuário padrão).
•	 Configuração de limites (thresholds) personalizados por estufa/tipo de cultura.
•	 Indicação do status de conexão dos sensores (online/offline).

6. Design — Esboços e Wireframes
Os wireframes abaixo representam versões de baixa fidelidade das principais telas do projeto e servem como referência inicial para a fase de prototipação.
6.1 Dashboard do Usuário (App Mobile)
(imagem na versão do word)

6.2 Tela de Alertas e Notificações (App Mobile)
(imagem na versão do word) 

6.3 Painel Administrativo (Web)
(imagem na versão do word) 


