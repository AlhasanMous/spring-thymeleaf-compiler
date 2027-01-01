package ast.java;

import ast.JavaNode;

public class JavaAssignmentNode extends JavaNode {
    private final String operator;

    public JavaAssignmentNode(String operator, int lineNumber) {
        super("JavaAssignment", lineNumber);
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
    }

    @Override
    public String getDetails() {
        return operator;
    }

    @Override
    public String getNodeType() {
        return "JavaAssignment";
    }
}
