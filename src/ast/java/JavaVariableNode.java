package ast.java;

import ast.JavaNode;

public class JavaVariableNode extends JavaNode {
    private final String variableName;
    private final String dataType;

    public JavaVariableNode(String variableName, String dataType, int lineNumber) {
        super("JavaVariable", lineNumber);
        this.variableName = variableName;
        this.dataType = dataType;
    }

    public String getVariableName() {
        return variableName;
    }

    public String getDataType() {
        return dataType;
    }

    @Override
    public String getDetails() {
        return dataType + " " + variableName;
    }

    @Override
    public String getNodeType() {
        return "JavaVariable";
    }
}
