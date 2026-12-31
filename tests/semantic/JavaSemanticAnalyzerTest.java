package semantic.java;

import ast.ASTNode;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import parser.JavaLexer;
import parser.JavaParser;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.SemanticAnalysisResult;
import semantic.symbols.SymbolTable;
import visitor.JavaASTVisitor;

public class JavaSemanticAnalyzerTest {

    public static void main(String[] args) {

        testValidSource();
        testInvalidSource();

        System.out.println("\nAll JavaSemanticAnalyzer tests passed.");
    }

    private static void testValidSource() {

        String source = """
                class ValidExample {
                    int calculate() {
                        int number = 10;
                        number = 20;
                        return number;
                    }
                }
                """;

        SemanticAnalysisResult result = analyze(source);

        check(
                !result.hasErrors(),
                "Valid Java source has no semantic errors"
        );
    }

    private static void testInvalidSource() {

        String source = """
                class InvalidExample {
                    int calculate() {
                        int count = "wrong";
                        missing = 10;
                        return "bad";
                    }
                }
                """;

        SemanticAnalysisResult result = analyze(source);

        check(
                contains(result, DiagnosticCode.TYPE_MISMATCH),
                "Invalid variable initializer type is detected"
        );

        check(
                contains(result, DiagnosticCode.UNRESOLVED_VARIABLE),
                "Unresolved variable is detected"
        );

        check(
                contains(result, DiagnosticCode.INVALID_RETURN_TYPE),
                "Invalid return type is detected"
        );
    }

    private static SemanticAnalysisResult analyze(String source) {

        JavaLexer lexer = new JavaLexer(CharStreams.fromString(source));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        JavaParser parser = new JavaParser(tokens);

        ASTNode root = new JavaASTVisitor().visit(
                parser.compilationUnit()
        );

        if (parser.getNumberOfSyntaxErrors() != 0) {
            throw new AssertionError("Test source contains syntax errors.");
        }

        AnalysisContext context = new AnalysisContext();
        SymbolTable symbolTable = new SymbolTable();

        JavaDeclarationCollector collector =
                new JavaDeclarationCollector(symbolTable, context);

        collector.collect(root, "SemanticTest.java");

        JavaScopeBuilder scopeBuilder =
                new JavaScopeBuilder(collector, context);

        scopeBuilder.build(root, "SemanticTest.java");

        JavaSemanticAnalyzer analyzer =
                new JavaSemanticAnalyzer(scopeBuilder, context);

        analyzer.analyze(root, "SemanticTest.java");

        SemanticAnalysisResult result =
                new SemanticAnalysisResult(context.getDiagnosticCollector());

        result.getDiagnostics().forEach(System.out::println);

        return result;
    }

    private static boolean contains(
            SemanticAnalysisResult result,
            DiagnosticCode code
    ) {
        return result.getDiagnostics()
                .stream()
                .anyMatch(diagnostic -> diagnostic.getCode() == code);
    }

    private static void check(boolean condition, String message) {

        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }

        System.out.println("PASSED: " + message);
    }
}