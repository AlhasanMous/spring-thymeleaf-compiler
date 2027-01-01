package ast.java;

import ast.JavaNode;

public class JavaLiteralNode extends JavaNode {
    private final String value;
    private final String literalType;

    public JavaLiteralNode(String value, String literalType, int lineNumber) {
        super("JavaLiteral", lineNumber);
        this.value = value;
        this.literalType = literalType;
    }

    public String getValue() {
        return value;
    }

    public String getLiteralType() {
        return literalType;
    }

    @Override
    public String getDetails() {
        return literalType + ": " + value;
    }

    @Override
    public String getNodeType() {
        return "JavaLiteral";
    }
}
