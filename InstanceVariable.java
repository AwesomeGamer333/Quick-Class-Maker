public class InstanceVariable {
    private String variableType;
    private String name;
    private boolean constructorEnabled;
    private boolean getterEnabled;
    private boolean setterEnabled;

    //constructors
    public InstanceVariable(String type, String name, boolean useInConstructor, boolean useGetter, boolean useSetter) {
        for (String parameter : new String[]{type, name}) {
            if ((parameter.length() == 0) || parameter.contains(" ")) {
                throw new IllegalArgumentException();
            }
        }
        variableType = type;
        this.name = name;
        constructorEnabled = useInConstructor;
        getterEnabled = useGetter;
        setterEnabled = useSetter;
    }
    public InstanceVariable(String type, String name) {
        this(type, name, false, false, false);
    }
    public InstanceVariable(String type, String name, boolean useInConstructor) {
        this(type, name, useInConstructor, false, false);
    }

    //basic getter methods
    public String getVariableType() {
        return variableType;
    }
    public String getVariableName() {
        return name;
    }
    public boolean isConstructorEnabled() {
        return constructorEnabled;
    }
    public boolean isGetterEnabled() {
        return getterEnabled;
    }
    public boolean isSetterEnabled() {
        return setterEnabled;
    }

    //basic setter methods
    public void changeVariableType(String newType) {
        variableType = newType;
    }
    public void changeVariableName(String newName) {
        name = newName;
    }
    public void toggleConstructor(boolean enabled) {
        constructorEnabled = enabled;
    }
    public void toggleGetter(boolean enabled) {
        getterEnabled = enabled;
    }
    public void toggleSetter(boolean enabled) {
        setterEnabled = enabled;
    }

    //helper method to avoid reusing code
    public static String tabs(int numTabs) {
        String returnString = "";
        for(int i = 0; i < numTabs; i++) {
            returnString += "\t";
        }
        return returnString;
    }
    /**
     * returns a string with the variable's declaration. Ends in a new line.
     * @param instanceVariable the InstanceVariable object to get the values from
     * @param numTabs the number of tabs to indent the line with
     * @return
     */
    public static String declarationToString(InstanceVariable instanceVariable, int numTabs) {
        String returnString = tabs(numTabs);
        returnString += "private " + instanceVariable.variableType + " " + instanceVariable.name;
        return returnString + "\n";
    }
    //defaults to 1 tab
    public static String declarationToString(InstanceVariable instanceVariable) {
        return declarationToString(instanceVariable, 1);
    }

    public static String getterToString(InstanceVariable instanceVariable, int numTabs) {
        String returnString = tabs(numTabs);
        returnString += "public " + instanceVariable.variableType + " get" + instanceVariable.name + "() {\n";
        returnString += tabs(numTabs) + "\treturn " + instanceVariable.name + ";\n";
        returnString += tabs(numTabs) + "}";
        return returnString;
    }
}
