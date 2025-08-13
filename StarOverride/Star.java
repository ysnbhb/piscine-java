
public class Star extends CelestialObject {

    private double magnitude;

    public Star() {

    }

    public Star(String name, double x, double y, double z, double m) {
        this.magnitude = m;
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getMagnitude() {
        return magnitude;
    }

    public void setMagnitude(double magnitude) {
        this.magnitude = magnitude;
    }

    public boolean equals(Star s) {
        return super.equals(s) && s.magnitude == this.magnitude;
    }
    @Override
    public String toString() {
        return String.format("%s shines at the %.3f magnitude", this.name, this.magnitude);
    }
}
