package semantic.thymeleaf;

import ast.html.HTMLDocumentNode;
import ast.html.HTMLElementNode;
import ast.html.ThymeleafAttributeNode;
import ast.html.ThymeleafEachNode;
import ast.html.ThymeleafExpressionNode;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.symbols.SymbolTable;

import java.util.Set;

public class ThymeleafSemanticAnalyzerTest {

    public static void main(String[] args) {
        testValidModelAttribute();
        testLoopVariableResolution();
        testUnresolvedVariable();
        testThObjectAndThField();
        testSelectionExpressionWithoutThObject();
        testOtherExpressionTypes();
        testMalformedOtherExpression();
        testInvalidLoopVariable();
        testMissingIterableExpression();
        testLoopVariableDoesNotLeak();
        testInvalidLoopVariableNotDefinedInScope();

        System.out.println("All ThymeleafSemanticAnalyzer tests passed.");
    }

    private static void testValidModelAttribute() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode element = new HTMLElementNode(2, false, "h1");
        element.addChild(new ThymeleafExpressionNode(
                2, "${pageTitle}", "VARIABLE"
        ));
        root.addChild(element);

        analyze(root, context, Set.of("pageTitle"));

        check(!context.getDiagnosticCollector().hasErrors(),
                "Known model attribute is resolved");
    }
    private static void testInvalidLoopVariableNotDefinedInScope() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode loop = new HTMLElementNode(2, false, "div");
        ThymeleafEachNode eachNode =
                new ThymeleafEachNode(2, "item-name", "${products}");

        loop.addChild(eachNode);
        root.addChild(loop);

        SymbolTable symbolTable = new SymbolTable();
        ThymeleafScopeBuilder scopeBuilder =
                new ThymeleafScopeBuilder(symbolTable, context);

        scopeBuilder.build(root, "test.html");

        check(scopeBuilder.getScope(eachNode)
                        .resolve("item-name").isEmpty(),
                "Invalid loop variable is not defined in scope");
    }
    private static void testLoopVariableResolution() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode loop = new HTMLElementNode(2, false, "div");
        loop.addChild(new ThymeleafEachNode(2, "item", "${products}"));

        HTMLElementNode child = new HTMLElementNode(3, false, "span");
        child.addChild(new ThymeleafExpressionNode(
                3, "${item.name}", "VARIABLE"
        ));

        loop.addChild(child);
        root.addChild(loop);

        analyze(root, context, Set.of("products"));

        check(!context.getDiagnosticCollector().hasErrors(),
                "Loop variable is resolved inside loop");
    }

    private static void testUnresolvedVariable() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode element = new HTMLElementNode(2, false, "span");
        element.addChild(new ThymeleafExpressionNode(
                2, "${unknownVariable}", "VARIABLE"
        ));
        root.addChild(element);

        analyze(root, context, Set.of());

        check(context.getDiagnosticCollector().getDiagnostics().stream()
                        .anyMatch(d -> d.getCode()
                                == DiagnosticCode.UNRESOLVED_THYMELEAF_VARIABLE),
                "Unknown variable is reported");
    }

    private static void testThObjectAndThField() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode form = new HTMLElementNode(2, false, "form");

        ThymeleafAttributeNode object =
                new ThymeleafAttributeNode(2, "th:object", "${user}");
        object.addChild(new ThymeleafExpressionNode(
                2, "${user}", "VARIABLE"
        ));
        form.addChild(object);

        HTMLElementNode input = new HTMLElementNode(3, false, "input");
        ThymeleafAttributeNode field =
                new ThymeleafAttributeNode(3, "th:field", "*{name}");
        field.addChild(new ThymeleafExpressionNode(
                3, "*{name}", "SELECTION"
        ));
        input.addChild(field);

        form.addChild(input);
        root.addChild(form);

        analyze(root, context, Set.of("user"));

        check(!context.getDiagnosticCollector().hasErrors(),
                "th:field resolves within th:object context");
    }

    private static void testSelectionExpressionWithoutThObject() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode input = new HTMLElementNode(2, false, "input");
        ThymeleafAttributeNode field =
                new ThymeleafAttributeNode(2, "th:field", "*{name}");
        field.addChild(new ThymeleafExpressionNode(
                2, "*{name}", "SELECTION"
        ));

        input.addChild(field);
        root.addChild(input);

        analyze(root, context, Set.of());

        check(context.getDiagnosticCollector().getDiagnostics().stream()
                        .anyMatch(d -> d.getCode()
                                == DiagnosticCode.INVALID_THYMELEAF_EXPRESSION),
                "Selection expression without th:object is rejected");
    }


    private static void testOtherExpressionTypes() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode element = new HTMLElementNode(2, false, "a");

        element.addChild(new ThymeleafExpressionNode(
                2, "@{/users/{id}(id=${user.id})}", "LINK"
        ));
        element.addChild(new ThymeleafExpressionNode(
                3, "#{messages.welcome}", "MESSAGE"
        ));
        element.addChild(new ThymeleafExpressionNode(
                4, "~{fragments/header :: header}", "FRAGMENT"
        ));

        root.addChild(element);
        analyze(root, context, Set.of("user"));

        check(!context.getDiagnosticCollector().hasErrors(),
                "Link, message and fragment expressions are accepted");
    }

    private static void testMalformedOtherExpression() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode element = new HTMLElementNode(2, false, "a");
        element.addChild(new ThymeleafExpressionNode(
                2, "@{/users", "LINK"
        ));

        root.addChild(element);
        analyze(root, context, Set.of("user"));

        check(context.getDiagnosticCollector().getDiagnostics().stream()
                        .anyMatch(d -> d.getCode()
                                == DiagnosticCode.INVALID_THYMELEAF_EXPRESSION),
                "Malformed link expression is reported");
    }


    private static void testInvalidLoopVariable() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode loop = new HTMLElementNode(2, false, "div");
        loop.addChild(new ThymeleafEachNode(2, "item-name", "${products}"));

        root.addChild(loop);
        analyze(root, context, Set.of("products"));

        check(context.getDiagnosticCollector().getDiagnostics().stream()
                        .anyMatch(d -> d.getCode()
                                == DiagnosticCode.INVALID_THYMELEAF_EXPRESSION),
                "Invalid loop variable is reported");
    }

    private static void testMissingIterableExpression() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode loop = new HTMLElementNode(2, false, "div");
        loop.addChild(new ThymeleafEachNode(2, "item", ""));

        root.addChild(loop);
        analyze(root, context, Set.of());

        check(context.getDiagnosticCollector().getDiagnostics().stream()
                        .anyMatch(d -> d.getCode()
                                == DiagnosticCode.INVALID_THYMELEAF_EXPRESSION),
                "Missing iterable expression is reported");
    }

    private static void testLoopVariableDoesNotLeak() {
        AnalysisContext context = new AnalysisContext();
        HTMLDocumentNode root = new HTMLDocumentNode(1);

        HTMLElementNode loop = new HTMLElementNode(2, false, "div");
        loop.addChild(new ThymeleafEachNode(2, "item", "${products}"));
        root.addChild(loop);

        HTMLElementNode outside = new HTMLElementNode(3, false, "span");
        outside.addChild(new ThymeleafExpressionNode(
                3, "${item.name}", "VARIABLE"
        ));
        root.addChild(outside);

        analyze(root, context, Set.of("products"));

        check(context.getDiagnosticCollector().getDiagnostics().stream()
                        .anyMatch(d -> d.getCode()
                                == DiagnosticCode.UNRESOLVED_THYMELEAF_VARIABLE),
                "Loop variable does not leak outside its scope");
    }
    private static void analyze(
            HTMLDocumentNode root,
            AnalysisContext context,
            Set<String> modelAttributes
    ) {
        SymbolTable symbolTable = new SymbolTable();

        ThymeleafScopeBuilder scopeBuilder =
                new ThymeleafScopeBuilder(symbolTable, context);

        scopeBuilder.build(root, "test.html");

        ThymeleafSemanticAnalyzer analyzer =
                new ThymeleafSemanticAnalyzer(
                        scopeBuilder, context, modelAttributes
                );

        analyzer.analyze(root, "test.html");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }

        System.out.println("PASSED: " + message);
    }
}
