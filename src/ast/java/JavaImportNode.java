package ast.java;

import ast.JavaNode;

public class JavaImportNode extends JavaNode {
    private final String importPath;
    private final boolean isStatic;
    private final boolean isWildcard;

    public JavaImportNode(String importPath, boolean isStatic, boolean isWildcard, int lineNumber) {
        super("JavaImport", lineNumber);
        this.importPath = importPath;
        this.isStatic = isStatic;
        this.isWildcard = isWildcard;
    }

    public String getImportPath() {
        return importPath;
    }

    public boolean isStatic() {
        return isStatic;
    }

    public boolean isWildcard() {
        return isWildcard;
    }

    @Override
    public String getDetails() {
        return importPath + (isWildcard ? ".*" : "");
    }

    @Override
    public String getNodeType() {
        return "JavaImport";
    }
}
