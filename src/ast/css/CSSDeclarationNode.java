package ast.css;

import ast.CSSNode;

public class CSSDeclarationNode extends CSSNode {
    private final String propertyName;
    private final String value;
    private final boolean important;
    private final String property;

    public CSSDeclarationNode(String propertyName, String value, boolean important, int lineNumber, String property) {
        super("CSSDeclaration", lineNumber);
        this.propertyName = propertyName;
        this.value = value;
        this.important = important;
        this.property = property;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public String getValue() {
        return value;
    }

    public boolean isImportant() {
        return important;
    }

    @Override
    public String getNodeType() {
        return "CSSDeclaration";
    }
    @Override
    public String getDetails() {
        String prop = property == null ? "" : property.trim();
        String val = value == null ? "" : value.trim().replaceAll("\\s+", " ");
        if (prop.isEmpty() && val.isEmpty()) return null;
        String result = prop + ": " + val;
        return important ? result + " !important" : result;
    }
}
