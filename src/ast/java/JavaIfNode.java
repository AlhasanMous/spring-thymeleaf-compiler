package ast.java;

import ast.JavaNode;

public class JavaIfNode extends JavaNode {

    public JavaIfNode(int lineNumber) {
        super("JavaIf", lineNumber);
    }

    @Override
    public String getNodeType() {
        return "JavaIf";
    }
}
