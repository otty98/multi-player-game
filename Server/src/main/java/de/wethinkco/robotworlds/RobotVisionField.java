package de.wethinkco.robotworlds;

public class RobotVisionField {
    private static int visibilityField;

    public static int getVisibilityField() {
        return visibilityField;
    }

    public static void setVisibilityField(int visibilityField) {
        RobotVisionField.visibilityField = visibilityField;
    }
}
