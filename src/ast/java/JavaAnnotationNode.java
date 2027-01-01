package ast.java;

import ast.JavaNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaAnnotationNode extends JavaNode {
    private final String annotationName;
    private final List<String> arguments;

    public JavaAnnotationNode(String annotationName, List<String> arguments, int lineNumber) {
        super("JavaAnnotation", lineNumber);
        this.annotationName = annotationName;
        this.arguments = arguments != null ? new ArrayList<>(arguments) : new ArrayList<>();
    }

    public String getAnnotationName() {
        return annotationName;
    }

    public List<String> getArguments() {
        return Collections.unmodifiableList(arguments);
    }

    @Override
    public String getDetails() {
        return "@" + annotationName + (arguments.isEmpty() ? "" : "(" + String.join(", ", arguments) + ")");
    }

    @Override
    public String getNodeType() {
        return "JavaAnnotation";
    }
}
