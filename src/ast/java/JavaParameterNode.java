package ast.java;

import ast.JavaNode;

public class JavaParameterNode extends JavaNode {
    private final String parameterName;
    private final String dataType;

    public JavaParameterNode(String parameterName, String dataType, int lineNumber) {
        super("JavaParameter", lineNumber);
        this.parameterName = parameterName;
        this.dataType = dataType;
    }

    public String getParameterName() {
        return parameterName;
    }

    public String getDataType() {
        return dataType;
    }

    @Override
    public String getDetails() {
        return dataType + " " + parameterName;
    }

    @Override
    public String getNodeType() {
        return "JavaParameter";
    }
}
