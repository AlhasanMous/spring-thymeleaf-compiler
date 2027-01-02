package semantic;

import ast.ASTNode;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import parser.JavaLexer;
import parser.JavaParser;
import semantic.project.ViewCollector;
import visitor.JavaASTVisitor;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ViewCollectorTest {

    public static void main(String[] args) {
        String source = """
                @Controller
                public class ShopController {

                    @GetMapping("/items")
                    public String list(Model model) {
                        model.addAttribute("items", items);
                        return "items";
                    }

                    @PostMapping("/items/add")
                    public String add(@ModelAttribute Product product) {
                        return "add-item";
                    }

                    @PostMapping("/items/save")
                    public String save() {
                        return "redirect:/items";
                    }

                    public String helper() {
                        return "not-a-view";
                    }
                }
                """;

        JavaLexer lexer = new JavaLexer(CharStreams.fromString(source));
        JavaParser parser = new JavaParser(new CommonTokenStream(lexer));
        ASTNode root = new JavaASTVisitor().visit(parser.compilationUnit());
        check(parser.getNumberOfSyntaxErrors() == 0, "source must parse");

        List<ViewCollector.View> views = new ViewCollector()
                .collect(Map.of(Path.of("ShopController.java"), root));

        check(views.size() == 3, "only handler methods are collected");

        check(views.get(0).viewName().equals("items"), "template name");
        check(views.get(0).attributes().equals(Set.of("items")), "model.addAttribute");

        check(views.get(1).viewName().equals("add-item"), "second template name");
        check(views.get(1).attributes().equals(Set.of("product")), "@ModelAttribute");

        check(views.get(2).isRedirect(), "redirect is not a normal template");

        System.out.println("ViewCollector tests passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
