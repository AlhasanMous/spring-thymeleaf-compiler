package ast.java;

import ast.JavaNode;

public class JavaReturnNode extends JavaNode {

    public JavaReturnNode(int lineNumber) {
        super("JavaReturn", lineNumber);
    }

    @Override
    public String getNodeType() {
        return "JavaReturn";
    }
}
