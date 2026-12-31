package semantic;

import semantic.core.Diagnostic;
import semantic.core.DiagnosticCollector;

import java.util.List;
import java.util.Objects;

public final class SemanticAnalysisResult {

    private final List<Diagnostic> diagnostics;

    public SemanticAnalysisResult(DiagnosticCollector collector) {
        Objects.requireNonNull(collector);
        this.diagnostics = List.copyOf(collector.getDiagnostics());
    }

    public List<Diagnostic> getDiagnostics() {
        return diagnostics;
    }

    public long getErrorCount() {
        return diagnostics.stream()
                .filter(d -> d.getSeverity()
                        == semantic.core.DiagnosticSeverity.ERROR)
                .count();
    }

    public long getWarningCount() {
        return diagnostics.stream()
                .filter(d -> d.getSeverity()
                        == semantic.core.DiagnosticSeverity.WARNING)
                .count();
    }

    public long getInfoCount() {
        return diagnostics.stream()
                .filter(d -> d.getSeverity()
                        == semantic.core.DiagnosticSeverity.INFO)
                .count();
    }

    public int getTotalCount() {
        return diagnostics.size();
    }

    public boolean hasErrors() {
        return getErrorCount() > 0;
    }

    public boolean isSuccessful() {
        return !hasErrors();
    }
}