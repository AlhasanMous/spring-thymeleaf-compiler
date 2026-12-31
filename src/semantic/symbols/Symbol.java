package semantic.symbols;

import java.util.Objects;

public final class Symbol {

    private final String name;
    private final SymbolKind kind;
    private final SymbolNamespace namespace;
    private final String dataType;
    private final String signature;
    private final String filePath;
    private final int lineNumber;

    public Symbol(
            String name,
            SymbolKind kind,
            String dataType,
            String filePath,
            int lineNumber
    ) {
        this(
                name,
                kind,
                inferNamespace(kind),
                dataType,
                null,
                filePath,
                lineNumber
        );
    }

    public Symbol(
            String name,
            SymbolKind kind,
            SymbolNamespace namespace,
            String dataType,
            String signature,
            String filePath,
            int lineNumber
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Symbol name cannot be empty"
            );
        }

        this.name = name;
        this.kind = Objects.requireNonNull(kind);
        this.namespace = Objects.requireNonNull(namespace);
        this.dataType = dataType;
        this.signature = signature;
        this.filePath = filePath;
        this.lineNumber = lineNumber;
    }

    private static SymbolNamespace inferNamespace(SymbolKind kind) {
        return switch (Objects.requireNonNull(kind)) {
            case CLASS, INTERFACE, TYPE -> SymbolNamespace.TYPE;

            case METHOD -> SymbolNamespace.METHOD;

            case CONSTRUCTOR -> SymbolNamespace.CONSTRUCTOR;

            default -> SymbolNamespace.VALUE;
        };
    }

    public String getName() {
        return name;
    }

    public SymbolKind getKind() {
        return kind;
    }

    public SymbolNamespace getNamespace() {
        return namespace;
    }

    public String getDataType() {
        return dataType;
    }

    public String getSignature() {
        return signature;
    }

    public String getFilePath() {
        return filePath;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append(kind).append(" ").append(name);

        if (signature != null) {
            result.append(signature);
        }

        if (dataType != null) {
            result.append(" : ").append(dataType);
        }

        return result.toString();
    }
}