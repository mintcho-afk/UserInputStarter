
/**
 * Write a description of class Pixel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */ public class Pixel extends Mirror {
    

    public Pixel(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    public String getColor() {
        return "rgb(" + red + "," + green + "," + blue + ")";
    }

    public void setColor(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }
}
