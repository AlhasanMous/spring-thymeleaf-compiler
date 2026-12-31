package semantic.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class DiagnosticCollector {

    private final List<Diagnostic> diagnostics = new ArrayList<>();

    public void report(Diagnostic diagnostic) {
        diagnostics.add(Objects.requireNonNull(diagnostic));
    }

    public void report(
            DiagnosticCode code,
            DiagnosticSeverity severity,
            String message,
            String filePath,
            int lineNumber
    ) {
        report(new Diagnostic(
                code,
                severity,
                message,
                filePath,
                lineNumber
        ));
    }

    public List<Diagnostic> getDiagnostics() {
        return Collections.unmodifiableList(diagnostics);
    }

    public long getErrorCount() {
        return countBySeverity(DiagnosticSeverity.ERROR);
    }

    public long getWarningCount() {
        return countBySeverity(DiagnosticSeverity.WARNING);
    }

    public long getInfoCount() {
        return countBySeverity(DiagnosticSeverity.INFO);
    }

    public boolean hasErrors() {
        return getErrorCount() > 0;
    }

    public int getTotalCount() {
        return diagnostics.size();
    }

    private long countBySeverity(DiagnosticSeverity severity) {
        return diagnostics.stream()
                .filter(d -> d.getSeverity() == severity)
                .count();
    }

    public void clear() {
        diagnostics.clear();
    }
}