package semantic;

import semantic.symbols.*;

public class SymbolNamespaceTest {

    public static void main(String[] args) {

        SymbolTable table = new SymbolTable();

        // Field and method can share the same name.
        Symbol field = new Symbol(
                "calculate",
                SymbolKind.FIELD,
                SymbolNamespace.VALUE,
                "int",
                null,
                "Test.java",
                1
        );

        Symbol methodInt = new Symbol(
                "calculate",
                SymbolKind.METHOD,
                SymbolNamespace.METHOD,
                "int",
                "(int)",
                "Test.java",
                3
        );

        Symbol methodString = new Symbol(
                "calculate",
                SymbolKind.METHOD,
                SymbolNamespace.METHOD,
                "String",
                "(String)",
                "Test.java",
                7
        );

        assert table.define(field);
        assert table.define(methodInt);
        assert table.define(methodString);

        // Same method signature must be rejected.
        Symbol duplicateMethod = new Symbol(
                "calculate",
                SymbolKind.METHOD,
                SymbolNamespace.METHOD,
                "double",
                "(int)",
                "Test.java",
                10
        );

        assert !table.define(duplicateMethod);

        // Verify namespaces are resolved independently.
        assert table.resolve("calculate").orElseThrow() == field;

        assert table.resolve(
                "calculate",
                SymbolNamespace.METHOD
        ).orElseThrow() == methodInt;

        assert table.resolveAll(
                "calculate",
                SymbolNamespace.METHOD
        ).size() == 2;

        // Variable shadowing in nested scope.
        table.enterScope(ScopeKind.METHOD);

        Symbol local = new Symbol(
                "calculate",
                SymbolKind.LOCAL_VARIABLE,
                SymbolNamespace.VALUE,
                "String",
                null,
                "Test.java",
                15
        );

        assert table.define(local);
        assert table.resolve("calculate").orElseThrow() == local;

        table.exitScope();

        assert table.resolve("calculate").orElseThrow() == field;

        System.out.println("Symbol namespace tests passed.");
    }
}