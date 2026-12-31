package semantic.css;

import ast.css.CSSDeclarationNode;
import ast.css.CSSStylesheetNode;
import ast.css.CSSStyleRuleNode;
import semantic.SemanticAnalysisResult;
import semantic.core.DiagnosticCode;

public class CSSSemanticAnalyzerTest {

    public static void main(String[] args) {
        testDefinedVariable();
        testUndefinedVariable();

        System.out.println("All CSSSemanticAnalyzer tests passed.");
    }

    private static void testDefinedVariable() {
        CSSStylesheetNode root = new CSSStylesheetNode("Stylesheet", 1);
        CSSStyleRuleNode rule = new CSSStyleRuleNode(1);

        rule.addChild(new CSSDeclarationNode(
                "--main-color", "blue", false, 2, "--main-color"
        ));
        rule.addChild(new CSSDeclarationNode(
                "color", "var(--main-color)", false, 3, "color"
        ));

        root.addChild(rule);

        SemanticAnalysisResult result =
                new CSSSemanticAnalyzer().analyze(root, "test.css");

        check(!contains(result, DiagnosticCode.UNDEFINED_CSS_VARIABLE),
                "Defined CSS variable is accepted");
    }

    private static void testUndefinedVariable() {
        CSSStylesheetNode root = new CSSStylesheetNode("Stylesheet", 1);
        CSSStyleRuleNode rule = new CSSStyleRuleNode(1);

        rule.addChild(new CSSDeclarationNode(
                "color", "var(--missing-color)", false, 2, "color"
        ));

        root.addChild(rule);

        SemanticAnalysisResult result =
                new CSSSemanticAnalyzer().analyze(root, "test.css");

        check(contains(result, DiagnosticCode.UNDEFINED_CSS_VARIABLE),
                "Undefined CSS variable is detected");
    }

    private static boolean contains(
            SemanticAnalysisResult result,
            DiagnosticCode code
    ) {
        return result.getDiagnostics().stream()
                .anyMatch(d -> d.getCode() == code);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }
        System.out.println("PASSED: " + message);
    }
}
