# Sistema de Gestão de Academia (POO - Java)

Aplicação de console em Java para gerenciamento de alunos, planos e matrículas de uma academia, mantendo os dados em memória durante a execução.

## Como Executar

### 1. Pelo Terminal (Linha de Comando)

Certifique-se de ter o **Git** e o **JDK 27.0.1.1 (Java)** instalados no computador e execute os comandos abaixo a partir da raiz do projeto:

1. **Clonar o repositório:**
   ```bash
   git clone [https://github.com/uDeivid21/academia-java.git](https://github.com/uDeivid21/academia-java.git)
   cd academia-java

2. **Compilar os arquivos Java (gera os .class na pasta out):**
   ```bash
   javac -d out src/model/*.java src/service/*.java src/ui/*.java

3. **Executar o sistema:**
   ```bash
   java -cp out ui.Main

### 2. Pelo IntelliJ IDEA

1. Clone o repositório ou baixe o ZIP do projeto.
2. Abra o **IntelliJ IDEA** e vá em **File > Open....**
3. Selecione a pasta raiz academia-java e clique em OK.
4. No painel lateral (Project), navegue até src/ui/Main.java.
5. Clique com o botão direito sobre Main.java e selecione Run 'Main.main()'
   (ou clique no ícone verde Run ao lado do método main).

### 3. Pelo Eclipse ou VS Code

**Eclipse:** Vá em File > Open Projects from File System..., selecione a pasta academia-java, abra src/ui/Main.java e clique em **Run** > **Run As** > **Java Application**.

**VS Code** (com a extensão Extension Pack for Java): Abra a pasta academia-java **(File > Open Folder...)**, abra src/ui/Main.java e clique em Run acima do método main.
