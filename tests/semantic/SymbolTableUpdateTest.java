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

        System.out.println("SymbolTable update/remove tests passed.");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError();
        }
    }
}
