package de.wethinkco.robotworlds;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public class GridSize {
    private static int height;
    private static int width;

    public GridSize(){

    }

    public static int getHeight() {
        return height;
    }

    public void setHeight(int height) {

        this.height = height;
    }

    public static int getWidth() {

        return width;
    }

    public void setWidth(int width) {

        this.width = width;
    }
}
