package ast.java;

import ast.JavaNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaFieldNode extends JavaNode {
    private final String fieldName;
    private final String dataType;
    private final List
        <String> modifiers;

    public JavaFieldNode(String fieldName, String dataType, List<String> modifiers, int lineNumber) {
        super("JavaField", lineNumber);
        this.fieldName = fieldName;
        this.dataType = dataType;
        this.modifiers = modifiers != null ? new ArrayList<>(modifiers) : new ArrayList<>();
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getDataType() {
        return dataType;
    }

    public List<String> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    @Override
    public String getDetails() {
        return dataType + " " + fieldName;
    }

    @Override
    public String getNodeType() {
        return "JavaField";
    }
}
