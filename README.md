# 💱 Conversor de Moedas em Java

Este projeto é um **Conversor de Moedas** desenvolvido em **Java**, como parte do **desafio final da formação _Java e Orientação a Objetos_**, integrante da trilha **Back-end em Java** do programa **Oracle Next Education (ONE) + Alura**.

O sistema utiliza uma **API externa de câmbio em tempo real** para realizar conversões entre diferentes moedas diretamente pelo terminal.

---

## 🚀 Funcionalidades

🔹 Menu interativo no terminal  
🔹 Conversão entre as seguintes moedas:
- Real (BRL) ↔ Dólar (USD)
- Real (BRL) ↔ Euro (EUR)
- Real (BRL) ↔ Iene (JPY)

🔹 Consumo de API externa com taxas atualizadas  
🔹 Tratamento de erros para entradas inválidas  
🔹 Estrutura organizada utilizando classes e `record`

---

## 🧠 Conceitos Utilizados

Este projeto trabalha conceitos fundamentais e modernos do Java, como:

- `Scanner` para entrada de dados ⌨️  
- Estruturas de repetição (`while`)  
- Estruturas de decisão (`if / else` e `switch`)  
- Tratamento de exceções (`try / catch`) ⚠️  
- Consumo de API com:
  - `HttpClient`
  - `HttpRequest`
  - `HttpResponse`
- Desserialização de JSON com **Gson**
- Uso de `record` para modelagem de dados 💡

---

## 🌐 API Utilizada

[**ExchangeRate API**](https://www.exchangerate-api.com/)

---

## 📦 Dependência Externa

Este projeto utiliza a biblioteca **Gson**, da Google, para converter os dados JSON retornados pela API em objetos Java.

- Versão utilizada: `gson-2.13.2`
- Download:  
https://mvnrepository.com/artifact/com.google.code.gson/gson/2.13.2

O arquivo `.jar` deve ser adicionado às dependências do projeto.

---

## 🔐 Configuração da API Key (Importante)

Por motivos de segurança, a **API Key não está incluída no código**.

O projeto utiliza **variáveis de ambiente** para acessar a chave da API.

### 📌 Como configurar variaveis de ambiente na IDE (ex: IntelliJ)

1. Abra o IntelliJ IDEA.
2. Vá em Run → Edit Configurations...Na janela que abrir:
3. Selecione a configuração de execução do seu projeto (ou crie uma nova com o botão + → Application). No painel direito, você verá: Environment variables:
4. Clique no botão ... à direita desse campo.
5. Na janela que aparece, adicione suas variáveis:

![exemplo](assets/exemplo-apikey.png)

6. Clique em OK e depois em Apply / OK.

---

## 🛠️ Como Executar o Projeto
✅ Pré-requisitos

Java 17 ou superior

Biblioteca Gson adicionada ao projeto

API Key válida da ExchangeRate API

---

▶️ Execução

Clone o repositório

Configure a variável de ambiente apiKey

Execute a classe Main

Escolha a conversão desejada no menu do terminal

---

## 🎥 Exemplo do programa em execução

![Gif demo](assets/demo.gif)

## 🙏 Agradecimentos

Este projeto foi desenvolvido como parte do programa de formação da **Oracle** em parceria com a **Alura**.

- **Oracle** - Por proporcionar esta oportunidade de aprendizado e crescimento
- **Alura** - Por oferecer a plataforma educacional com cursos de alta qualidade
- Instrutores e mentores - Pelo suporte e orientação durante o desenvolvimento

