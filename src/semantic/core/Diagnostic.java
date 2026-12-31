package semantic.core;

import java.util.Objects;

public final class Diagnostic {

    private final DiagnosticCode code;
    private final DiagnosticSeverity severity;
    private final String message;
    private final String filePath;
    private final int lineNumber;

    public Diagnostic(
            DiagnosticCode code,
            DiagnosticSeverity severity,
            String message,
            String filePath,
            int lineNumber
    ) {
        this.code = Objects.requireNonNull(code);
        this.severity = Objects.requireNonNull(severity);
        this.message = Objects.requireNonNull(message);
        this.filePath = filePath;
        this.lineNumber = lineNumber;
    }

    public DiagnosticCode getCode() {
        return code;
    }

    public DiagnosticSeverity getSeverity() {
        return severity;
    }

    public String getMessage() {
        return message;
    }

    public String getFilePath() {
        return filePath;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString() {
        String location = filePath == null ? "<unknown>" : filePath;
        if (lineNumber > 0) {
            location += ":" + lineNumber;
        }

        return "[" + severity + "] "
                + code + " at " + location
                + " - " + message;
    }
}