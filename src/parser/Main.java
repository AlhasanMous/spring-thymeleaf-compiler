package parser;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class Main {

    // عدّ أخطاء Lexer و Parser
    private static class ErrorCounter extends BaseErrorListener {

        private int count = 0;

        @Override
        public void syntaxError(
                Recognizer<?, ?> recognizer,
                Object offendingSymbol,
                int line,
                int charPositionInLine,
                String msg,
                RecognitionException e
        ) {
            count++;

            System.out.println(
                    "Syntax error at line " + line +
                            ", column " + charPositionInLine +
                            ": " + msg
            );
        }

        public int getCount() {
            return count;
        }
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java parser.Main <file-path>");
            System.out.println("Supported extensions: .java, .html, .htm, .css");
            return;
        }

        Path filePath = Path.of(args[0]);

        if (!Files.exists(filePath)) {
            System.out.println("File not found: " + filePath);
            return;
        }

        try {
            String sourceCode = Files.readString(
                    filePath,
                    StandardCharsets.UTF_8
            );

            String fileName = filePath.getFileName()
                    .toString()
                    .toLowerCase();

            System.out.println("==================================");
            System.out.println("File: " + filePath);
            System.out.println("==================================");

            if (fileName.endsWith(".java")) {

                analyzeJava(sourceCode);

            } else if (
                    fileName.endsWith(".html") ||
                            fileName.endsWith(".htm")
            ) {

                analyzeHTML(sourceCode);

            } else if (fileName.endsWith(".css")) {

                analyzeCSS(sourceCode);

            } else {

                System.out.println("Unsupported file extension.");
            }

        } catch (Exception e) {
            System.out.println("Error while reading or analyzing file:");
            e.printStackTrace();
        }
    }

    // ==========================================
    // JAVA ANALYSIS
    // ==========================================

    private static void analyzeJava(String sourceCode) {

        System.out.println("\nLanguage: Java");
        System.out.println("----------------------------------");

        ErrorCounter lexerErrors = new ErrorCounter();
        ErrorCounter parserErrors = new ErrorCounter();

        JavaLexer lexer = new JavaLexer(
                CharStreams.fromString(sourceCode)
        );

        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrors);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        JavaParser parser = new JavaParser(tokens);

        parser.removeErrorListeners();
        parser.addErrorListener(parserErrors);

        ParseTree tree = parser.compilationUnit();

        printResults(tokens, lexerErrors, parserErrors, tree);
    }

    // ==========================================
    // HTML ANALYSIS
    // ==========================================

    private static void analyzeHTML(String sourceCode) {

        System.out.println("\nLanguage: HTML / Thymeleaf");
        System.out.println("----------------------------------");

        ErrorCounter lexerErrors = new ErrorCounter();
        ErrorCounter parserErrors = new ErrorCounter();

        HTMLThymeleafLexer lexer = new HTMLThymeleafLexer(
                CharStreams.fromString(sourceCode)
        );

        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrors);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        HTMLThymeleafParser parser = new HTMLThymeleafParser(tokens);

        parser.removeErrorListeners();
        parser.addErrorListener(parserErrors);

        ParseTree tree = parser.document();

        printResults(tokens, lexerErrors, parserErrors, tree);
    }

    // ==========================================
    // CSS ANALYSIS
    // ==========================================

    private static void analyzeCSS(String sourceCode) {

        System.out.println("\nLanguage: CSS");
        System.out.println("----------------------------------");

        ErrorCounter lexerErrors = new ErrorCounter();
        ErrorCounter parserErrors = new ErrorCounter();

        CSSLexer lexer = new CSSLexer(
                CharStreams.fromString(sourceCode)
        );

        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrors);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        CSSParser parser = new CSSParser(tokens);

        parser.removeErrorListeners();
        parser.addErrorListener(parserErrors);

        ParseTree tree = parser.stylesheet();

        printResults(tokens, lexerErrors, parserErrors, tree);
    }

    // ==========================================
    // PRINT RESULTS
    // ==========================================

    private static void printResults(
            CommonTokenStream tokens,
            ErrorCounter lexerErrors,
            ErrorCounter parserErrors,
            ParseTree tree
    ) {

        int tokenCount = tokens.getTokens().size();

        // استثناء EOF من عدد الـ Tokens
        if (tokenCount > 0 &&
                tokens.getTokens().get(tokenCount - 1).getType() == Token.EOF) {
            tokenCount--;
        }

        System.out.println("\n========== ANALYSIS RESULTS ==========");

        System.out.println("Tokens count: " + tokenCount);
        System.out.println("Lexer errors: " + lexerErrors.getCount());
        System.out.println("Parser errors: " + parserErrors.getCount());

        System.out.println("\n========== PARSE TREE ==========");

        System.out.println(tree.toStringTree());

        System.out.println("\n========== FINAL STATUS ==========");

        if (lexerErrors.getCount() == 0 &&
                parserErrors.getCount() == 0) {

            System.out.println("Parsing completed successfully.");

        } else {

            System.out.println("Parsing completed with errors.");
        }

        System.out.println("======================================");
    }
}