package semantic.java;

import ast.ASTNode;
import ast.java.JavaLoopNode;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import parser.JavaLexer;
import parser.JavaParser;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.symbols.Scope;
import semantic.symbols.SymbolTable;
import visitor.JavaASTVisitor;

public class JavaScopeBuilderTest {

    public static void main(String[] args) {

        String source = """
                class ScopeExample {
                    void test() {
                        int outer = 1;

                        for (int index = 0; index < 3; index++) {
                            int inside = index;
                        }

                        for (String item : names) {
                            String copy = item;
                        }

                        int duplicate = 1;
                        int duplicate = 2;
                    }
                }
                """;

        JavaLexer lexer = new JavaLexer(CharStreams.fromString(source));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        JavaParser parser = new JavaParser(tokens);

        ASTNode root = new JavaASTVisitor().visit(parser.compilationUnit());

        if (parser.getNumberOfSyntaxErrors() != 0) {
            throw new AssertionError("Java test source has syntax errors.");
        }

        AnalysisContext context = new AnalysisContext();
        SymbolTable symbolTable = new SymbolTable();

        JavaDeclarationCollector collector =
                new JavaDeclarationCollector(symbolTable, context);

        collector.collect(root, "ScopeExample.java");

        JavaScopeBuilder builder =
                new JavaScopeBuilder(collector, context);

        builder.build(root, "ScopeExample.java");

        JavaLoopNode traditionalFor = findLoop(root, "for");
        JavaLoopNode enhancedFor = findLoop(root, "enhanced-for");

        check(traditionalFor != null, "Traditional for loop found");
        check(enhancedFor != null, "Enhanced for loop found");

        Scope traditionalScope = builder.getScope(traditionalFor);
        Scope enhancedScope = builder.getScope(enhancedFor);

        check(traditionalScope != null, "Traditional loop has a scope");
        check(enhancedScope != null, "Enhanced loop has a scope");

        check(
                traditionalScope.resolveLocal("index").isPresent(),
                "index exists inside traditional for scope"
        );

        check(
                traditionalScope.getParent().resolve("index").isEmpty(),
                "index does not leak outside traditional for scope"
        );

        check(
                enhancedScope.resolveLocal("item").isPresent(),
                "item exists inside enhanced for scope"
        );

        check(
                enhancedScope.getParent().resolve("item").isEmpty(),
                "item does not leak outside enhanced for scope"
        );

        Scope enhancedBodyScope =
                builder.getScope(enhancedFor.getChildren().get(1));

        check(
                enhancedBodyScope != null
                        && enhancedBodyScope.resolve("item").isPresent(),
                "Loop body can access its enhanced-for variable"
        );

        long duplicateCount = context.getDiagnosticCollector()
                .getDiagnostics()
                .stream()
                .filter(d -> d.getCode() == DiagnosticCode.DUPLICATE_VARIABLE)
                .count();

        check(duplicateCount == 1, "Duplicate local variable is detected");

        System.out.println("\nAll JavaScopeBuilder tests passed.");
    }

    private static JavaLoopNode findLoop(ASTNode node, String type) {
        if (node instanceof JavaLoopNode loop
                && type.equals(loop.getLoopType())) {
            return loop;
        }

        for (ASTNode child : node.getChildren()) {
            JavaLoopNode result = findLoop(child, type);

            if (result != null) {
                return result;
            }
        }

        return null;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }

        System.out.println("PASSED: " + message);
    }
}
