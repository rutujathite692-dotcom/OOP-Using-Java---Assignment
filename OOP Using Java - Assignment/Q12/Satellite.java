import Sun.Planet;
import Sun.Stars;

public class Satellite {
    public static void main(String[] args) {
        Stars stars = new Stars();
        Planet planet = new Planet();

        System.out.println("Calling methods from package Sun:");
        stars.showStarDetails();
        stars.emitLight();
        planet.showPlanetDetails();
        planet.revolveAroundSun();
    }
}
