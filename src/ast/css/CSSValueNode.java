package ast.css;

import ast.CSSNode;

public class CSSValueNode extends CSSNode {
    private final String value;
    private final String valueType;

    public CSSValueNode(String value, String valueType, int lineNumber) {
        super("CSSValue", lineNumber);
        this.value = value;
        this.valueType = valueType;
    }

    public String getValue() {
        return value;
    }

    public String getValueType() {
        return valueType;
    }

    @Override
    public String getNodeType() {
        return "CSSValue";
    }
}
