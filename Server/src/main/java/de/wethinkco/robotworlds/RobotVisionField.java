package de.wethinkco.robotworlds;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public class RobotVisionField {

    private static int visibility;

    public RobotVisionField(){

    }

    public static int getVisibility() {
        return visibility;
    }

    public void setVisibility(int visibility) {
        this.visibility = visibility;
    }
}
