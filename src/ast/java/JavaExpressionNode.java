package ast.java;

import ast.JavaNode;

public class JavaExpressionNode extends JavaNode {
    private final String operator;

    public JavaExpressionNode(String operator, int lineNumber) {
        super("JavaExpression", lineNumber);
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
        return "JavaExpression";
    }
}
