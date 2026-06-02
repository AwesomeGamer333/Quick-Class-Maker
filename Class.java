import java.util.ArrayList;
public class Class{
    private ArrayList<InstanceVariable> instanceVariables;

    public Class() {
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
}