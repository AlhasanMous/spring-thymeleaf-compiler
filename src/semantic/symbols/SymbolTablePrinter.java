package semantic.symbols;

public final class SymbolTablePrinter {

    public void print(String title, SymbolTable table) {
        System.out.println("\n========== SYMBOL TABLE: " + title + " ==========");
        printScope(table.getGlobalScope(), 0);
    }

    private void printScope(Scope scope, int depth) {
        if (!hasSymbols(scope)) {
            return;
        }

        String indent = "    ".repeat(depth);
        System.out.println(indent + "[" + scope.getKind() + "] " + scope.getLabel());

        for (Symbol symbol : scope.getSymbols()) {
            String line = symbol.getLineNumber() > 0 ? "  (line " + symbol.getLineNumber() + ")" : "";
            System.out.println(indent + "  - " + symbol + line);
        }

        for (Scope child : scope.getChildren()) {
            printScope(child, depth + 1);
        }
    }

    private boolean hasSymbols(Scope scope) {
        return !scope.getSymbols().isEmpty()
                || scope.getChildren().stream().anyMatch(this::hasSymbols);
    }
}
