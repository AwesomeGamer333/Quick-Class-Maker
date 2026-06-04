import java.util.ArrayList;
public class Class{
    private String className;
    private ArrayList<InstanceVariable> instanceVariables;

    public Class(String className) {
        this.className = className;
        instanceVariables = new ArrayList<InstanceVariable>();
    }

    /**
     * Adds the specified instance variable to the list of instance variables
     */
    public void addVariable(InstanceVariable instanceVariable) {
        instanceVariables.add(instanceVariable);
    }

    /**
     * Removes the first occurance of an instance variable with a matching name
     */
    public void removeVariable(String variableName) {
        for (int i = 0; i < instanceVariables.size(); i++) {
            if (instanceVariables.get(i).getVariableName().equals(variableName)) {//if the variable name matches
                instanceVariables.remove(i);
            }
        }
    }

    public String classToString() {
        StringBuilder returnString = new StringBuilder(200);//initial capacity 200
        returnString.append("public class " + className + "{\n");
        for (InstanceVariable var : instanceVariables) {//add variable declarations
            returnString.append(InstanceVariable.declarationToString(var));
        }
        returnString.append("\n");
        returnString.append("\tpublic " + className + "(");
        boolean first = true;//is this the first variable to be added to the constructor?
        for (InstanceVariable var : instanceVariables) {//add variables to constructor header
            if (var.isConstructorEnabled()) {
                if (!first) {
                    returnString.append(", ");
                } else {
                    first = false;
                }
                returnString.append(var.getVariableType() + " " + var.getVariableName());
            }
        }
        returnString.append(") {\n");
        return returnString.toString();
    }
}