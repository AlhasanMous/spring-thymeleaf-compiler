package ast.java;

import ast.JavaNode;

public class JavaArrayAccessNode extends JavaNode {

    public JavaArrayAccessNode(int lineNumber) {
        super("JavaArrayAccess", lineNumber);
    }

    @Override
    public String getNodeType() {
        return "JavaArrayAccess";
    }
}
