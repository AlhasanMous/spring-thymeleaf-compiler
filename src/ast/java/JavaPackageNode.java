package ast.java;

import ast.JavaNode;

public class JavaPackageNode extends JavaNode {
    private final String packageName;

    public JavaPackageNode(String packageName, int lineNumber) {
        super("JavaPackage", lineNumber);
        this.packageName = packageName;
    }

    public String getPackageName() {
        return packageName;
    }

    @Override
    public String getDetails() {
        return packageName;
    }

    @Override
    public String getNodeType() {
        return "JavaPackage";
    }
}
