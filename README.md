# Spring Boot / Thymeleaf Compiler

Syntax and semantic analyzer for Spring Boot, Thymeleaf, HTML and CSS files,
built with Java and ANTLR 4.13.2.

## Features
- Lexer and parser grammars for Java, HTML/Thymeleaf and CSS
- AST built with visitors, printed as a tree
- Symbol tables for Java, Thymeleaf and CSS
- Semantic checks, including controller routes, views and model attributes

## Run
1. Generate the parsers from `src/parser/*.g4` (ANTLR 4.13.2).
2. Compile `src` with `dependencies/antlr-4.13.2-complete.jar`.
3. Run `parser.Main` with a file or folder: `java parser.Main demo`
   (add `--parse-tree` to print the parse tree).

## Team
- (add names here)
