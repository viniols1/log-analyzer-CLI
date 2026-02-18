# 🚀 Log Analyzer CLI — Java

Aplicação CLI em Java desenvolvida para analisar arquivos de log, extrair informações relevantes e gerar um relatório direto no terminal.  
Projeto criado com foco em portfólio, seguindo uma abordagem tradicional, organizada e alinhada a padrões corporativos, valorizando código limpo e bem estruturado.

## 🎯 O que esse projeto faz
- Lê arquivos `.log` em texto puro
- Conta eventos por nível (INFO, WARNING, ERROR)
- Identifica IPs que mais geraram erros
- Gera ranking de IPs com ERROR
- Exibe relatório direto no console

Tudo usando Java puro, sem frameworks, para evidenciar domínio da base da linguagem.

## 🧠 Por que esse projeto é relevante
Demonstra organização de código, separação de responsabilidades, leitura e processamento de arquivos, uso de Collections e Streams, além de pensamento analítico aplicado a dados — fundamentos valorizados em back-end, análise de dados e cibersegurança.

## 🛠️ Tecnologias
- ☕ Java SE 11+
- 📦 Java Collections
- 🔄 Streams API
- 🧩 Eclipse IDE

## 🗂️ Estrutura do projeto
    src/
     └── br/com/vinicius/loganalyzer
         ├── app        → Classe principal (main)
         ├── model      → Modelo de dados
         ├── service    → Leitura, parsing e análise
         ├── report     → Relatório no console
         └── util       → Constantes

Estrutura simples, escalável e fácil de manter.

## 📄 Formato do log
Cada linha segue o padrão:
DATA HORA NIVEL IP MENSAGEM

Exemplo:
2024-01-10 10:45:30 ERROR 192.168.0.10 Falha de autenticação

## ▶️ Execução
Compile o projeto e execute passando o caminho do arquivo de log como argumento.

Exemplo:
C:\temp\teste.log

O relatório será exibido diretamente no console.

## 📊 Exemplo de saída
===== RELATÓRIO DE LOG =====  
Total de eventos: 5  
INFO: 1  
WARNING: 1  
ERROR: 3  

Top IPs com ERROR:  
1. 192.168.0.10 - 2 erros  
2. 10.0.0.8 - 1 erros  

## 👤 Autor
Vinicius Oliveira 
Estudante de Tecnologia com foco em Análise de Dados e Cibersegurança
