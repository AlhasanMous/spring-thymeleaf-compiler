package ast.java;

import ast.JavaNode;

public class JavaLoopNode extends JavaNode {
    private final String loopType;

    public JavaLoopNode(String loopType, int lineNumber) {
        super("JavaLoop", lineNumber);
        this.loopType = loopType;
    }

    public String getLoopType() {
        return loopType;
    }

    @Override
    public String getDetails() {
        return loopType;
    }

    @Override
    public String getNodeType() {
        return "JavaLoop";
    }
}
