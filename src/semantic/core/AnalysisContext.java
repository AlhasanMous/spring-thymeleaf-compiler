package semantic.core;

import java.util.Objects;

public final class AnalysisContext {

    private final DiagnosticCollector diagnosticCollector;

    public AnalysisContext() {
        this(new DiagnosticCollector());
    }

    public AnalysisContext(DiagnosticCollector diagnosticCollector) {
        this.diagnosticCollector =
                Objects.requireNonNull(diagnosticCollector);
    }

    public DiagnosticCollector getDiagnosticCollector() {
        return diagnosticCollector;
    }

    public void report(
            DiagnosticCode code,
            DiagnosticSeverity severity,
            String message,
            String filePath,
            int lineNumber
    ) {
        diagnosticCollector.report(
                code,
                severity,
                message,
                filePath,
                lineNumber
        );
    }
}