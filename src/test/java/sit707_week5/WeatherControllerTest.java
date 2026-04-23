package sit707_week5;

import org.junit.Assert;
import org.junit.Test;

import org.junit.AfterClass;
import org.junit.BeforeClass;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] hourlyTemps;
    private static double expectedMin;
    private static double expectedMax;
    private static double expectedAverage;

   @BeforeClass
    public static void setUpClass() {
        System.out.println("+++ setUpClass +++");

        // Arrange: create controller only once
        wController = WeatherController.getInstance();

        int nHours = wController.getTotalHours();
        hourlyTemps = new double[nHours];

        double sum = 0;
        expectedMin = 1000;
        expectedMax = -1;

        // Read all slow values once only
        for (int i = 0; i < nHours; i++) {
            hourlyTemps[i] = wController.getTemperatureForHour(i + 1);

            if (hourlyTemps[i] < expectedMin) {
                expectedMin = hourlyTemps[i];
            }

            if (hourlyTemps[i] > expectedMax) {
                expectedMax = hourlyTemps[i];
            }

            sum += hourlyTemps[i];
        }

        expectedAverage = sum / nHours;
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("+++ tearDownClass +++");

        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "225167346";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Palak Deep Kaur";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Act
        double actualMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Act
        double actualMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Act
        double actualAverage = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }
	@Test
	public void testTemperaturePersist() {
		/*
		 * Remove below comments ONLY for 5.3C task.
		 */
//		System.out.println("+++ testTemperaturePersist +++");
//		
//		// Initialise controller
//		WeatherController wController = WeatherController.getInstance();
//		
//		String persistTime = wController.persistTemperature(10, 19.5);
//		String now = new SimpleDateFormat("H:m:s").format(new Date());
//		System.out.println("Persist time: " + persistTime + ", now: " + now);
//		
//		Assert.assertTrue(persistTime.equals(now));
//		
//		wController.close();
	}
}
