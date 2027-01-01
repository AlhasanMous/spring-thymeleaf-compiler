package semantic.symbols;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class Scope {

    private final ScopeKind kind;
    private final Scope parent;

    private final Map<String, List<Symbol>> symbols =
            new LinkedHashMap<>();

    private final String label;
    private final List<Scope> children = new ArrayList<>();

    public Scope(ScopeKind kind, Scope parent) {
        this(kind, parent, "");
    }

    public Scope(ScopeKind kind, Scope parent, String label) {
        this.kind = Objects.requireNonNull(kind);
        this.parent = parent;
        this.label = label == null ? "" : label;

        if (parent != null) {
            parent.children.add(this);
        }
    }

    public String getLabel() {
        return label;
    }

    public List<Scope> getChildren() {
        return Collections.unmodifiableList(children);
    }

    // Replace a symbol having the same name, namespace and signature
    public boolean update(Symbol symbol) {
        Objects.requireNonNull(symbol);
        List<Symbol> sameName = symbols.get(symbol.getName());

        if (sameName == null) {
            return false;
        }

        for (int i = 0; i < sameName.size(); i++) {
            Symbol existing = sameName.get(i);

            if (existing.getNamespace() == symbol.getNamespace()
                    && Objects.equals(existing.getSignature(), symbol.getSignature())) {
                sameName.set(i, symbol);
                return true;
            }
        }

        return false;
    }

    public boolean remove(String name, SymbolNamespace namespace) {
        List<Symbol> sameName = symbols.get(name);

        if (sameName == null
                || !sameName.removeIf(s -> s.getNamespace() == namespace)) {
            return false;
        }

        if (sameName.isEmpty()) {
            symbols.remove(name);
        }

        return true;
    }

    public ScopeKind getKind() {
        return kind;
    }

    public Scope getParent() {
        return parent;
    }

    public boolean define(Symbol symbol) {
        Objects.requireNonNull(symbol);

        List<Symbol> sameName = symbols.computeIfAbsent(
                symbol.getName(),
                key -> new ArrayList<>()
        );

        boolean duplicate = sameName.stream()
                .anyMatch(existing ->
                        existing.getNamespace() == symbol.getNamespace()
                                && Objects.equals(
                                existing.getSignature(),
                                symbol.getSignature()
                        )
                );

        if (duplicate) {
            return false;
        }

        sameName.add(symbol);
        return true;
    }

    public Optional<Symbol> resolveLocal(String name) {
        List<Symbol> matches = symbols.get(name);

        if (matches == null || matches.isEmpty()) {
            return Optional.empty();
        }

        return matches.stream()
                .filter(symbol ->
                        symbol.getNamespace() == SymbolNamespace.VALUE
                )
                .findFirst();
    }

    public Optional<Symbol> resolveLocal(
            String name,
            SymbolNamespace namespace
    ) {
        List<Symbol> matches = symbols.get(name);

        if (matches == null) {
            return Optional.empty();
        }

        return matches.stream()
                .filter(symbol -> symbol.getNamespace() == namespace)
                .findFirst();
    }

    public List<Symbol> resolveLocalAll(String name) {
        List<Symbol> matches = symbols.get(name);

        if (matches == null) {
            return List.of();
        }

        return Collections.unmodifiableList(matches);
    }

    public List<Symbol> resolveLocalAll(
            String name,
            SymbolNamespace namespace
    ) {
        List<Symbol> matches = symbols.get(name);

        if (matches == null) {
            return List.of();
        }

        return matches.stream()
                .filter(symbol -> symbol.getNamespace() == namespace)
                .toList();
    }

    public Optional<Symbol> resolve(String name) {
        Scope current = this;

        while (current != null) {
            Optional<Symbol> symbol = current.resolveLocal(name);

            if (symbol.isPresent()) {
                return symbol;
            }

            current = current.parent;
        }

        return Optional.empty();
    }

    public Optional<Symbol> resolve(
            String name,
            SymbolNamespace namespace
    ) {
        Scope current = this;

        while (current != null) {
            Optional<Symbol> symbol =
                    current.resolveLocal(name, namespace);

            if (symbol.isPresent()) {
                return symbol;
            }

            current = current.parent;
        }

        return Optional.empty();
    }

    public Collection<Symbol> getSymbols() {
        List<Symbol> result = new ArrayList<>();

        for (List<Symbol> group : symbols.values()) {
            result.addAll(group);
        }

        return Collections.unmodifiableList(result);
    }

    public boolean containsLocal(String name) {
        return symbols.containsKey(name);
    }

    public boolean containsLocal(
            String name,
            SymbolNamespace namespace
    ) {
        return resolveLocal(name, namespace).isPresent();
    }
}