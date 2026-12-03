package parser;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.nio.file.Path;

public class Main {

    // Tracks syntax errors from Lexer and Parser separately
    private static class ErrorCounter extends BaseErrorListener {
        private int count = 0;

        @Override
        public void syntaxError(
                Recognizer<?, ?> recognizer,
                Object offendingSymbol,
                int line,
                int charPositionInLine,
                String message,
                RecognitionException exception) {

            count++;

            System.err.println(
                    "Line " + line +
                            ":" + charPositionInLine +
                            " - " + message
            );
        }

        public int getCount() {
            return count;
        }
    }

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println(
                    "Usage: java parser.Main <source-file>"
            );
            return;
        }

        String filePath = args[0];

        System.out.println("================================");
        System.out.println("       Java Source Analysis");
        System.out.println("================================");
        System.out.println("File: " + filePath);

        try {
            // 1. Read source file
            CharStream input = CharStreams.fromPath(
                    Path.of(filePath)
            );

            // 2. Initialize Lexer
            ErrorCounter lexerErrors = new ErrorCounter();

            JavaLexer lexer = new JavaLexer(input);
            lexer.removeErrorListeners();
            lexer.addErrorListener(lexerErrors);

            // 3. Generate Tokens
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            tokens.fill();

            int tokenCount = tokens.size() - 1;

            System.out.println("\n[1] Lexer");
            System.out.println("Tokens generated: " + tokenCount);
            System.out.println("Lexer errors: " + lexerErrors.getCount());

            // 4. Initialize Parser
            ErrorCounter parserErrors = new ErrorCounter();

            JavaParser javaParser = new JavaParser(tokens);
            javaParser.removeErrorListeners();
            javaParser.addErrorListener(parserErrors);

            // 5. Start Parsing
            System.out.println("\n[2] Parser");

            ParseTree tree = javaParser.compilationUnit();

            // 6. Display Results
            System.out.println("\n[3] Syntax Analysis");
            System.out.println("Lexer Errors : " + lexerErrors.getCount());
            System.out.println("Parser Errors: " + parserErrors.getCount());

            boolean success =
                    lexerErrors.getCount() == 0 &&
                            parserErrors.getCount() == 0;

            System.out.println("\n================================");

            if (success) {
                System.out.println("Syntax Analysis: SUCCESS");
            } else {
                System.out.println("Syntax Analysis: FAILED");
            }

            System.out.println("================================");

            // 7. Display Parse Tree
            System.out.println("\nParse Tree:");
            System.out.println(tree.toStringTree(javaParser));

        } catch (Exception exception) {
            System.err.println("\nAnalysis failed:");
            System.err.println(exception.getMessage());
            exception.printStackTrace();
        }
    }
}