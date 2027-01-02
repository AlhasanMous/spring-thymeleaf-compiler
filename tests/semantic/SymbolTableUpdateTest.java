package semantic;

import semantic.symbols.*;

public class SymbolTableUpdateTest {

    public static void main(String[] args) {
        SymbolTable table = new SymbolTable();
        table.define(new Symbol("count", SymbolKind.FIELD, "int", "Test.java", 1));

        check(table.update(new Symbol("count", SymbolKind.FIELD, "long", "Test.java", 1)));
        check(table.resolve("count").orElseThrow().getDataType().equals("long"));
        check(!table.update(new Symbol("missing", SymbolKind.FIELD, "int", "Test.java", 2)));
        check(table.remove("count", SymbolNamespace.VALUE));
        check(table.resolve("count").isEmpty());

        // update from a child scope changes the parent declaration
        table.define(new Symbol("total", SymbolKind.FIELD, "int", "Test.java", 3));
        table.enterScope(ScopeKind.BLOCK);
        check(table.update(new Symbol("total", SymbolKind.FIELD, "long", "Test.java", 3)));
        check(table.getGlobalScope().resolveLocal("total")
                .orElseThrow().getDataType().equals("long"));

        // remove works on the current scope only
        check(!table.remove("total", SymbolNamespace.VALUE));
        table.define(new Symbol("total", SymbolKind.LOCAL_VARIABLE, "int", "Test.java", 4));
        check(table.remove("total", SymbolNamespace.VALUE));
        check(table.resolve("total").orElseThrow().getDataType().equals("long"));
        table.exitScope();

        System.out.println("SymbolTable update/remove tests passed.");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError();
        }
    }
}
