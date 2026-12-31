package semantic.project;

import ast.ASTNode;

import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
public final class ProjectContext {

    private final List<RouteCollector.Route> routes = new ArrayList<>();
    private final Path projectRoot;

    private final Map<Path, ASTNode> javaCompilationUnits =
            new LinkedHashMap<>();

    private final Map<Path, ASTNode> htmlTemplates =
            new LinkedHashMap<>();

    private final Map<Path, ASTNode> cssStylesheets =
            new LinkedHashMap<>();

    private final Set<String> modelAttributes =
            new LinkedHashSet<>();

    public ProjectContext(Path projectRoot) {
        if (projectRoot == null) {
            throw new IllegalArgumentException(
                    "Project root cannot be null"
            );
        }

        this.projectRoot = projectRoot.toAbsolutePath().normalize();
    }

    public Path getProjectRoot() {
        return projectRoot;
    }

    public void addJavaCompilationUnit(Path path, ASTNode astRoot) {
        javaCompilationUnits.put(normalize(path), astRoot);
    }

    public void addHTMLTemplate(Path path, ASTNode astRoot) {
        htmlTemplates.put(normalize(path), astRoot);
    }

    public void addCSSStylesheet(Path path, ASTNode astRoot) {
        cssStylesheets.put(normalize(path), astRoot);
    }

    public void addModelAttributes(Set<String> attributes) {
        if (attributes != null) {
            modelAttributes.addAll(attributes);
        }
    }

    public Map<Path, ASTNode> getJavaCompilationUnits() {
        return Collections.unmodifiableMap(javaCompilationUnits);
    }

    public Map<Path, ASTNode> getHtmlTemplates() {
        return Collections.unmodifiableMap(htmlTemplates);
    }

    public Map<Path, ASTNode> getCssStylesheets() {
        return Collections.unmodifiableMap(cssStylesheets);
    }

    public Set<String> getModelAttributes() {
        return Collections.unmodifiableSet(modelAttributes);
    }

    private Path normalize(Path path) {
        if (path == null) {
            throw new IllegalArgumentException("File path cannot be null");
        }

        return path.toAbsolutePath().normalize();
    }
    public void addRoutes(List<RouteCollector.Route> routes) {
        if (routes != null) {
            this.routes.addAll(routes);
        }
    }

    public List<RouteCollector.Route> getRoutes() {
        return Collections.unmodifiableList(routes);
    }
}