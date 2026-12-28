package ast.java;

import ast.JavaNode;

public class JavaBlockNode extends JavaNode {
    public JavaBlockNode(int lineNumber) {
        super("JavaBlock", lineNumber);
    }

    @Override
    public String getNodeType() {
        return "JavaBlock";
    }
}
