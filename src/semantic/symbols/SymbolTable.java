package semantic.symbols;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class SymbolTable {

    private final Scope globalScope;
    private final Deque<Scope> scopeStack = new ArrayDeque<>();

    public SymbolTable() {
        globalScope = new Scope(ScopeKind.GLOBAL, null);
        scopeStack.push(globalScope);
    }

    public Scope getGlobalScope() {
        return globalScope;
    }

    public Scope getCurrentScope() {
        return scopeStack.peek();
    }

    public Scope enterScope(ScopeKind kind) {
        Scope newScope = new Scope(
                Objects.requireNonNull(kind),
                getCurrentScope()
        );

        scopeStack.push(newScope);
        return newScope;
    }

    public Scope exitScope() {
        if (scopeStack.size() <= 1) {
            throw new IllegalStateException(
                    "Cannot exit the global scope"
            );
        }

        return scopeStack.pop();
    }

    public boolean define(Symbol symbol) {
        return getCurrentScope().define(symbol);
    }

    // Update the nearest visible declaration of this symbol.
    public boolean update(Symbol symbol) {
        for (Scope s = getCurrentScope(); s != null; s = s.getParent()) {
            if (s.update(symbol)) {
                return true;
            }
        }

        return false;
    }

    public boolean remove(String name, SymbolNamespace namespace) {
        return getCurrentScope().remove(name, namespace);
    }

    // Resolve a value symbol.
    public Optional<Symbol> resolve(String name) {
        return getCurrentScope().resolve(name);
    }

    // Resolve a symbol from a specific namespace.
    public Optional<Symbol> resolve(
            String name,
            SymbolNamespace namespace
    ) {
        return getCurrentScope().resolve(name, namespace);
    }

    public Optional<Symbol> resolveLocal(String name) {
        return getCurrentScope().resolveLocal(name);
    }

    public Optional<Symbol> resolveLocal(
            String name,
            SymbolNamespace namespace
    ) {
        return getCurrentScope().resolveLocal(name, namespace);
    }

    // Return all overloads or same-name symbols in the current scope.
    public List<Symbol> resolveAll(String name) {
        return getCurrentScope().resolveLocalAll(name);
    }

    public List<Symbol> resolveAll(
            String name,
            SymbolNamespace namespace
    ) {
        return getCurrentScope().resolveLocalAll(name, namespace);
    }

    public int getScopeDepth() {
        return scopeStack.size();
    }
}