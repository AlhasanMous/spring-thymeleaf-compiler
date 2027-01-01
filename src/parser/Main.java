package parser;

import semantic.project.ControllerTemplateBindingAnalyzer;
import ast.ASTNode;
import ast.ASTPrinter;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import visitor.CSSASTVisitor;
import visitor.HTMLASTVisitor;
import visitor.JavaASTVisitor;
import semantic.project.ProjectContext;
import semantic.project.ViewCollector;
import semantic.symbols.Symbol;
import semantic.symbols.SymbolKind;
import semantic.symbols.SymbolTablePrinter;
import java.util.LinkedHashSet;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import semantic.project.RouteCollector;
import semantic.project.ControllerTemplateAnalyzer;
import java.util.stream.Stream;
import semantic.SemanticAnalysisResult;
import semantic.java.JavaProjectSemanticAnalyzer;
import semantic.css.CSSSemanticAnalyzer;

import java.util.LinkedHashMap;
import java.util.Map;
import semantic.core.AnalysisContext;
import semantic.symbols.SymbolTable;
import semantic.thymeleaf.ThymeleafScopeBuilder;
import semantic.thymeleaf.ThymeleafSemanticAnalyzer;
import java.util.Set;
import semantic.thymeleaf.ModelAttributeCollector;

public class Main {
    private static boolean isJavaGrammarFixture(Path root, Path file) {
        Path relative = root.relativize(file);

        // When analyzing the tests directory directly
        if (root.getFileName() != null
                && root.getFileName().toString().equalsIgnoreCase("tests")) {
            return relative.getNameCount() >= 2
                    && relative.getName(0).toString().equalsIgnoreCase("java");
        }

        // When analyzing the project root
        for (int i = 0; i < relative.getNameCount() - 1; i++) {
            if (relative.getName(i).toString().equalsIgnoreCase("tests")
                    && relative.getName(i + 1).toString().equalsIgnoreCase("java")) {
                return true;
            }
        }

        return false;
    }
    private static boolean showParseTree = false;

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
            System.out.println("Usage: java parser.Main <file-or-folder-path>");
            System.out.println("Supported extensions: .java, .html, .htm, .css");
            return;
        }

        showParseTree = args.length > 1 && args[1].equals("--parse-tree");

        Path target = Path.of(args[0]);

        if (!Files.exists(target)) {
            System.out.println("File not found: " + target);
            return;
        }

        try {
            if (Files.isDirectory(target)) {
                analyzeFolder(target);
                return;
            }

            ASTNode astRoot = analyzeSingleFile(target);

            if (astRoot != null &&
                    target.getFileName().toString().toLowerCase().endsWith(".java")) {

                Map<Path, ASTNode> compilationUnits = new LinkedHashMap<>();
                compilationUnits.put(target, astRoot);

                runJavaSemanticAnalysis(compilationUnits);
            }

        } catch (Exception e) {
            System.out.println("Error while reading or analyzing file:");
            e.printStackTrace();
        }
    }

    private static void analyzeFolder(Path root) throws IOException {
        List<Path> allFiles = new ArrayList<>();
        allFiles.addAll(files(root, ".java"));
        allFiles.addAll(files(root, ".css"));
        allFiles.addAll(files(root, ".html"));
        allFiles.addAll(files(root, ".htm"));

        if (allFiles.isEmpty()) {
            System.out.println("No supported files found in: " + root);
            return;
        }

        ProjectContext projectContext = new ProjectContext(root);

        // Phase 1: Analyze Java
        for (Path file : allFiles) {
            if (file.getFileName().toString().toLowerCase().endsWith(".java")) {
                ASTNode astRoot = analyzeSingleFile(file);

                if (astRoot != null && !isJavaGrammarFixture(root, file)) {
                    projectContext.addJavaCompilationUnit(file, astRoot);
                }
            }
        }

        // Phase 2: Collect Model Attributes
        Set<String> modelAttributes =
                new ModelAttributeCollector().collect(
                        projectContext.getJavaCompilationUnits().values()
                );

        projectContext.addModelAttributes(modelAttributes);
// Phase 2.1: Collect Routes
        List<RouteCollector.Route> routes =
                new RouteCollector().collect(
                        projectContext.getJavaCompilationUnits().values()
                );
        projectContext.addRoutes(routes);
        System.out.println("\n========== EXTRACTED ROUTES ==========");

        if (routes.isEmpty()) {
            System.out.println("No routes found.");
        } else {
            for (RouteCollector.Route route : routes) {
                System.out.printf(
                        "%s %s -> %s.%s (line %d)%n",
                        route.httpMethod(),
                        route.path(),
                        route.controllerName(),
                        route.methodName(),
                        route.lineNumber()
                );
            }
        }

        System.out.println("Total routes: " + routes.size());
        System.out.println("\nModel attributes: " +
                projectContext.getModelAttributes());

        List<ViewCollector.View> views = new ViewCollector()
                .collect(projectContext.getJavaCompilationUnits());

        System.out.println("\n========== CONTROLLER VIEWS ==========");
        for (ViewCollector.View view : views) {
            System.out.println(view.handler() + " -> " + view.viewName()
                    + "  model=" + view.attributes());
        }

        // Phase 3: Analyze HTML and CSS
        for (Path file : allFiles) {
            String name = file.getFileName().toString().toLowerCase();

            if (name.endsWith(".html") || name.endsWith(".htm")) {
                ASTNode astRoot = analyzeHTML(
                        Files.readString(file, StandardCharsets.UTF_8)
                );

                if (astRoot != null) {
                    projectContext.addHTMLTemplate(file, astRoot);

                    // only the attributes of the handlers that return this template
                    Set<String> templateAttributes = new LinkedHashSet<>();
                    boolean used = false;

                    for (ViewCollector.View view : views) {
                        if (!view.isRedirect()
                                && ControllerTemplateAnalyzer.matches(file, view.viewName())) {
                            templateAttributes.addAll(view.attributes());
                            used = true;
                        }
                    }

                    if (used) {
                        runThymeleafSemanticAnalysis(
                                astRoot, file.toString(), templateAttributes);
                    } else {
                        System.out.println("Template is not returned by any controller: "
                                + "variable checks skipped.");
                    }
                }

            } else if (name.endsWith(".css")) {
                ASTNode astRoot = analyzeSingleFile(file);

                if (astRoot != null) {
                    projectContext.addCSSStylesheet(file, astRoot);
                }
            }
        }
// Phase 4: Validate Controller Routes against Thymeleaf Templates
        System.out.println("\n========== CONTROLLER-TEMPLATE ANALYSIS ==========");
        System.out.println("\n========== CONTROLLER-MODEL BINDING ANALYSIS ==========");

        AnalysisContext bindingContext = new AnalysisContext();

        ControllerTemplateBindingAnalyzer bindingAnalyzer =
                new ControllerTemplateBindingAnalyzer(
                        bindingContext,
                        projectContext.getJavaCompilationUnits(),
                        projectContext.getHtmlTemplates()
                );

        bindingAnalyzer.analyze();

        SemanticAnalysisResult bindingResult =
                new SemanticAnalysisResult(
                        bindingContext.getDiagnosticCollector()
                );

        for (var diagnostic : bindingResult.getDiagnostics()) {
            System.out.println(diagnostic);
        }

        System.out.println("----------------------------------");
        System.out.println("Errors: " + bindingResult.getErrorCount());
        System.out.println("Warnings: " + bindingResult.getWarningCount());
        System.out.println("Status: " +
                (bindingResult.isSuccessful() ? "SUCCESS" : "FAILED"));
        AnalysisContext routeContext = new AnalysisContext();

        ControllerTemplateAnalyzer controllerTemplateAnalyzer =
                new ControllerTemplateAnalyzer(routeContext, projectContext.getRoutes());

        controllerTemplateAnalyzer.analyze(projectContext.getHtmlTemplates());
        controllerTemplateAnalyzer.analyzeViews(views, projectContext.getHtmlTemplates());

        SemanticAnalysisResult routeResult =
                new SemanticAnalysisResult(routeContext.getDiagnosticCollector());

        for (var diagnostic : routeResult.getDiagnostics()) {
            System.out.println(diagnostic);
        }

        System.out.println("----------------------------------");
        System.out.println("Errors: " + routeResult.getErrorCount());
        System.out.println("Warnings: " + routeResult.getWarningCount());
        System.out.println("Status: " +
                (routeResult.isSuccessful() ? "SUCCESS" : "FAILED"));
        runJavaSemanticAnalysis(projectContext.getJavaCompilationUnits());

        System.out.println("\n========== PROJECT CONTEXT ==========");
        System.out.println("Java units: " +
                projectContext.getJavaCompilationUnits().size());
        System.out.println("HTML templates: " +
                projectContext.getHtmlTemplates().size());
        System.out.println("CSS stylesheets: " +
                projectContext.getCssStylesheets().size());
        System.out.println("Model attributes: " +
                projectContext.getModelAttributes().size());
        System.out.println("Routes: " +
                projectContext.getRoutes().size());
    }

        // Run Java semantic analysis
//runJavaSemanticAnalysis(javaCompilationUnits);
//    }

    private static List<Path> files(Path root, String ext) throws IOException {
        if (root == null || !Files.isDirectory(root)) {
            return List.of();
        }

        String normalizedExt = ext.startsWith(".")
                ? ext.toLowerCase()
                : ("." + ext.toLowerCase());

        try (Stream<Path> walk = Files.walk(root)) {
            return walk
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString()
                            .toLowerCase().endsWith(normalizedExt))
                    .sorted(Comparator.comparing(
                            p -> root.relativize(p).toString().replace('\\', '/')
                    ))
                    .toList();
        }
    }
    private static ASTNode analyzeSingleFile(Path filePath) throws IOException {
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
            return analyzeJava(sourceCode);

        } else if (fileName.endsWith(".html") ||
                fileName.endsWith(".htm")) {

            ASTNode astRoot = analyzeHTML(sourceCode);

            if (astRoot != null) {
                System.out.println("Single template: analyze the project folder "
                        + "to check its variables against the controller.");
            }

            return astRoot;

        } else if (fileName.endsWith(".css")) {

            return analyzeCSS(sourceCode, filePath.toString());

        } else {
            System.out.println("Unsupported file extension.");
        }

        return null;
    }

    // ==========================================
    // JAVA ANALYSIS
    // ==========================================

    private static ASTNode analyzeJava(String sourceCode) {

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

        printResults(tokens, lexerErrors, parserErrors, tree, parser);
        if (lexerErrors.getCount() == 0 &&
                parserErrors.getCount() == 0) {

            JavaASTVisitor visitor = new JavaASTVisitor();
            ASTNode astRoot = visitor.visit(tree);

            System.out.println("\n========== AST TREE ==========");
            ASTPrinter printer = new ASTPrinter();
            printer.print(astRoot);

            return astRoot;
        }

        return null;
    }

    // ==========================================
    // HTML ANALYSIS
    // ==========================================

    private static ASTNode analyzeHTML(String sourceCode) {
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

        printResults(tokens, lexerErrors, parserErrors, tree, parser);
        if (lexerErrors.getCount() == 0 && parserErrors.getCount() == 0) {
            HTMLASTVisitor visitor = new HTMLASTVisitor();
            ASTNode astRoot = visitor.visit(tree);

            System.out.println("\n========== AST TREE ==========");
            ASTPrinter printer = new ASTPrinter();
            printer.print(astRoot);

            return astRoot;
        }
        return null;
    }
    private static void runThymeleafSemanticAnalysis(
            ASTNode astRoot,
            String filePath,
            Set<String> knownModelAttributes
    ) {
        System.out.println("\n========== THYMELEAF SEMANTIC ANALYSIS ==========");

        AnalysisContext context = new AnalysisContext();

        SymbolTable symbolTable = new SymbolTable();

        ThymeleafScopeBuilder scopeBuilder =
                new ThymeleafScopeBuilder(symbolTable, context);

        for (String attribute : knownModelAttributes) {
            symbolTable.define(new Symbol(attribute, SymbolKind.MODEL_ATTRIBUTE,
                    null, filePath, -1));
        }

        scopeBuilder.build(astRoot, filePath);

        new SymbolTablePrinter().print("THYMELEAF " + filePath, symbolTable);

        ThymeleafSemanticAnalyzer analyzer =
                new ThymeleafSemanticAnalyzer(
                        scopeBuilder,
                        context,
                        knownModelAttributes
                );

        analyzer.analyze(astRoot, filePath);

        SemanticAnalysisResult result =
                new SemanticAnalysisResult(
                        context.getDiagnosticCollector()
                );

        for (var diagnostic : result.getDiagnostics()) {
            System.out.println(diagnostic);
        }

        System.out.println("----------------------------------");
        System.out.println("Errors: " + result.getErrorCount());
        System.out.println("Warnings: " + result.getWarningCount());
        System.out.println("Status: " +
                (result.isSuccessful() ? "SUCCESS" : "FAILED"));
    }
    // ==========================================
    // CSS ANALYSIS
    // ==========================================

    private static ASTNode analyzeCSS(String sourceCode, String filePath) {

        System.out.println("\nLanguage: CSS");
        System.out.println("----------------------------------");

        ErrorCounter lexerErrors = new ErrorCounter();
        ErrorCounter parserErrors = new ErrorCounter();

        CSSLexer lexer = new CSSLexer(CharStreams.fromString(sourceCode));
        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrors);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        CSSParser parser = new CSSParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(parserErrors);

        ParseTree tree = parser.stylesheet();

        printResults(tokens, lexerErrors, parserErrors, tree, parser);

        if (lexerErrors.getCount() != 0 || parserErrors.getCount() != 0) {
            return null;
        }

        CSSASTVisitor visitor = new CSSASTVisitor();
        ASTNode astRoot = visitor.visit(tree);

        System.out.println("\n========== AST TREE ==========");
        new ASTPrinter().print(astRoot);

        System.out.println("\n========== CSS SEMANTIC ANALYSIS ==========");

        CSSSemanticAnalyzer cssAnalyzer = new CSSSemanticAnalyzer();
        SemanticAnalysisResult result = cssAnalyzer.analyze(astRoot, filePath);

        new SymbolTablePrinter().print("CSS " + filePath, cssAnalyzer.getSymbolTable());

        for (var diagnostic : result.getDiagnostics()) {
            System.out.println(diagnostic);
        }

        System.out.println("Errors: " + result.getErrorCount());
        System.out.println("Warnings: " + result.getWarningCount());
        System.out.println("Status: " +
                (result.isSuccessful() ? "SUCCESS" : "FAILED"));

        return astRoot;
    }

    private static void runJavaSemanticAnalysis(
            Map<Path, ASTNode> compilationUnits
    ) {
        if (compilationUnits.isEmpty()) {
            return;
        }

        System.out.println("\n========== JAVA SEMANTIC ANALYSIS ==========");

        JavaProjectSemanticAnalyzer analyzer =
                new JavaProjectSemanticAnalyzer();

        SemanticAnalysisResult result =
                analyzer.analyze(compilationUnits);

        new SymbolTablePrinter().print("JAVA", analyzer.getSymbolTable());

        if (result.getDiagnostics().isEmpty()) {
            System.out.println("No semantic issues found.");
        } else {
            for (var diagnostic : result.getDiagnostics()) {
                System.out.println(diagnostic);
            }
        }

        System.out.println("----------------------------------");
        System.out.println("Errors: " + result.getErrorCount());
        System.out.println("Warnings: " + result.getWarningCount());
        System.out.println("Total diagnostics: " + result.getTotalCount());
        System.out.println("Status: " +
                (result.isSuccessful() ? "SUCCESS" : "FAILED"));
    }
    // ==========================================
    // PRINT RESULTS
    // ==========================================

    private static void printResults(
        CommonTokenStream tokens,
        ErrorCounter lexerErrors,
        ErrorCounter parserErrors,
        ParseTree tree,
        Parser parser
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

        if (showParseTree) {
            System.out.println("\n========== PARSE TREE ==========");
            System.out.println(tree.toStringTree(parser));
        }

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
