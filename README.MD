# 🎵 PlusMusic - Sistema de Gerenciamento de Playlists
Este projeto implementa um sistema de gerenciamento de playlists musicais utilizando o padrão de projeto __Iterator__ para percorrer as músicas de forma eficiente e encapsulada.

***

## 📋 Funcionalidades

- ✅ Criação e gerenciamento de playlists
- ✅ Adição/remoção de músicas com validação de catálogo
- ✅ Iteração sobre músicas usando o padrão Iterator
- ✅ Biblioteca personalizada para organizar playlists
- ✅ Catálogo pré-definido de músicas populares

***

## 🎯 Padrão Iterator Implementado

O projeto implementa corretamente o padrão Iterator com os seguintes componentes:

- `MusicIterator`: interface que define os métodos `hasNext()` e `next()`
- `PlaylistIterator`: Implementação concreta do iterator para playlists
- `Playlist`: Classe agregadora que fornece o iterador através do método `createIterator()`

***

## 🏗️ Estrutura do Projeto

![Estrutura do projeto](img/estrutura.png)

***

## 🚀 Como Executar

1. Clone o repositório
2. Compile o projeto: `mvn compile`
3. Execute a aplicação: `mvn exec:java -Dexec.mainClass="apresentacao.Main"`

***

## 📦 Dependências

- Java 8 ou superior
- Maven (para gerenciamento de dependências)

***

## 🎼 Exemplo de Uso

![Exemplo de uso](img/exemplo-uso.png)

***

## 🔧 Classes Principais

- `Musica`: Representa uma música com nome, artista, gênero e duração
- `Playlist`: Coleção de músicas com métodos de adição/remoção
- `PlusMusic`: Sistema principal para gerenciar múltiplas playlists
- `CatalogoMusicas`: Fornece um catálogo pré-definido de músicas

***

## ⚠️ Regras de Negócio

- __Apenas músicas do catálogo oficial__ podem ser adicionadas às playlists
- O catálogo inclui artistas como Lady Gaga, Billie Eilish, Linkin Park, Maroon 5, etc.
- Tentativas de adicionar músicas fora do catálogo resultam em mensagem de erro

***

## 📝 Catálogo Oficial Incluído

- "Die With a Smile" - Lady Gaga (POP)
- "Downtown" - J Balvin (POP)
- "Shameless" - Camila Cabello (POP)
- "Happier Than Ever" - Billie Eilish (POP)
- "The Greatest" - Sia (POP)
- "Animals" - Maroon 5 (ROCK)
- "In The End" - Linkin Park (ROCK)
- "Numb" - Linkin Park (ROCK)

***

## 👨‍💻 Autor

Desenvolvido como exemplo de implementação do padrão Iterator em Java.