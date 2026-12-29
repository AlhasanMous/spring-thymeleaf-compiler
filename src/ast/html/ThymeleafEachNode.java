package ast.html;

import ast.HTMLNode;

public class ThymeleafEachNode extends HTMLNode {
    private final String variableName;
    private final String iterableExpression ;
    public ThymeleafEachNode(int lineNumber,String variableName, String iterableExpression) {
        super("ThymeleafEachNode", lineNumber);
        this.variableName = variableName;
        this.iterableExpression = iterableExpression;
    }

    public String getVariableName() {
        return variableName;
    }
    public String getIterableExpression() {
        return iterableExpression;
    }

    @Override
    public String getNodeType() {
        return "ThymeleafEachNode";
    }
    @Override
    public String getDetails() {
        String varPart = variableName == null ? "" : variableName.trim();
        String iterPart = iterableExpression == null ? "" : iterableExpression.trim();
        if (varPart.isEmpty() && iterPart.isEmpty()) {
            return null;
        }
        if (iterPart.isEmpty()) {
            return varPart;
        }
        return varPart + " : " + iterPart;
    }
}
