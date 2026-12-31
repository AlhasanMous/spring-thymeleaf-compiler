package semantic;

import semantic.symbols.*;

public class SymbolTableTest {

    public static void main(String[] args) {

        SymbolTable table = new SymbolTable();

        Symbol global = new Symbol(
                "count",
                SymbolKind.FIELD,
                "int",
                "Test.java",
                1
        );

        assert table.define(global);
        assert !table.define(global);

        assert table.resolve("count").isPresent();

        table.enterScope(ScopeKind.METHOD);

        assert table.resolve("count").isPresent();

        Symbol local = new Symbol(
                "count",
                SymbolKind.LOCAL_VARIABLE,
                "String",
                "Test.java",
                5
        );

        assert table.define(local);
        assert table.resolve("count").get() == local;

        table.exitScope();

        assert table.resolve("count").get() == global;

        assert table.getScopeDepth() == 1;

        System.out.println("SymbolTable tests passed.");
    }
}