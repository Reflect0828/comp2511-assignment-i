package blackout;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import unsw.blackout.BlackoutController;
import unsw.utils.Angle;
import static unsw.utils.MathsHelper.RADIUS_OF_JUPITER;
import java.util.Arrays;
import static blackout.TestHelpers.assertListAreEqualIgnoringOrder;

@TestInstance(value = Lifecycle.PER_CLASS)
public class MyTests {
    @Test
    public void testEntitiesInRange() {
            BlackoutController controller = new BlackoutController();

            controller.createSatellite("Satellite1", "StandardSatellite", 8889 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(320));
            controller.createSatellite("Satellite2", "RelaySatellite", 10202 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(288));
            controller.createSatellite("Satellite3", "TeleportingSatellite", 32713 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(310));
            controller.createSatellite("Satellite4", "StandardSatellite", 3383 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(175));
            controller.createSatellite("Satellite6", "StandardSatellite", 19927 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(268.9448));
            controller.createSatellite("Satellite7", "RelaySatellite", 19515 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(216));
            controller.createSatellite("Satellite9", "TeleportingSatellite", 9534 + RADIUS_OF_JUPITER,
                            Angle.fromDegrees(150.9977));

            controller.createDevice("DeviceB", "LaptopDevice", Angle.fromDegrees(310));
            controller.createDevice("DeviceC", "HandheldDevice", Angle.fromDegrees(320));
            controller.createDevice("DeviceD", "HandheldDevice", Angle.fromDegrees(187.4361));
            controller.createDevice("DeviceE", "DesktopDevice", Angle.fromDegrees(169));

            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite9"),
                            controller.communicableEntitiesInRange("DeviceE"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite4", "Satellite6", "Satellite7", "Satellite9"),
                            controller.communicableEntitiesInRange("DeviceD"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite1", "Satellite3", "Satellite6", "Satellite2"),
                            controller.communicableEntitiesInRange("DeviceB"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite1", "Satellite3"),
                            controller.communicableEntitiesInRange("DeviceC"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite3", "Satellite6", "Satellite2",
            "DeviceB", "DeviceC"),
                            controller.communicableEntitiesInRange("Satellite1"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite3", "Satellite6", "Satellite1", "DeviceB"),
                            controller.communicableEntitiesInRange("Satellite2"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite1", "Satellite6", "Satellite2",
            "DeviceB", "DeviceC"),
                            controller.communicableEntitiesInRange("Satellite3"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite9", "Satellite6", "Satellite7", "DeviceD"),
                            controller.communicableEntitiesInRange("Satellite4"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite1", "Satellite2", "Satellite3",
            "Satellite4", "Satellite7", "Satellite9", "DeviceB", "DeviceD"),
                            controller.communicableEntitiesInRange("Satellite6"));
            assertListAreEqualIgnoringOrder(Arrays.asList("Satellite4", "Satellite6", "Satellite9", "DeviceD"),
                            controller.communicableEntitiesInRange("Satellite7"));
    }
}
