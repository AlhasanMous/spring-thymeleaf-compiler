package ast.java;

import ast.JavaNode;

public class JavaObjectCreationNode extends JavaNode {
    private final String className;

    public JavaObjectCreationNode(String className, int lineNumber) {
        super("JavaObjectCreation", lineNumber);
        this.className = className;
    }

    public String getClassName() {
        return className;
    }

    @Override
    public String getDetails() {
        return "new " + className;
    }

    @Override
    public String getNodeType() {
        return "JavaObjectCreation";
    }
}
