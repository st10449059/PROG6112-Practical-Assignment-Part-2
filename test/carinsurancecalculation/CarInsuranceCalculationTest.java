package carinsurancecalculation;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class CarInsuranceCalculationTest {

    public CarInsuranceCalculationTest() {
    }

    @BeforeClass
    public static void setUpClass() {
        System.out.println("Starting Car Insurance Tests...");
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("Finished Car Insurance Tests.");
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    // 1. Car older than 10 years
    @Test
    public void testCalculateInsurance_OlderThan10() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(1, "Toyota", "Corolla", 2000, 1000, 2022);
        int expected = 1000 + 500;
        assertEquals(expected, car.calculateInsurance());
    }

    // 2. Car 8 years old
    @Test
    public void testCalculateInsurance_8YearsOld() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(2, "Honda", "Civic", 2014, 1200, 2022);
        int expected = 1200 + 300;
        assertEquals(expected, car.calculateInsurance());
    }

    // 3. Car 5 years old
    @Test
    public void testCalculateInsurance_5YearsOld() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(3, "Ford", "Fiesta", 2017, 800, 2022);
        int expected = 800 + 200;
        assertEquals(expected, car.calculateInsurance());
    }

    // 4. New car (≤ 4 years old)
    @Test
    public void testCalculateInsurance_NewCar() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(4, "BMW", "X5", 2021, 2000, 2022);
        int expected = 2000 + 100;
        assertEquals(expected, car.calculateInsurance());
    }

    // 5. Edge case: exactly 10 years old
    @Test
    public void testCalculateInsurance_Exactly10YearsOld() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(5, "Nissan", "Micra", 2012, 900, 2022);
        int expected = 900 + 300; // falls into >7 branch
        assertEquals(expected, car.calculateInsurance());
    }

    // 6. Edge case: exactly 7 years old
    @Test
    public void testCalculateInsurance_Exactly7YearsOld() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(6, "Kia", "Rio", 2015, 1100, 2022);
        int expected = 1100 + 200; // falls into >4 branch
        assertEquals(expected, car.calculateInsurance());
    }

    // 7. Edge case: exactly 4 years old
    @Test
    public void testCalculateInsurance_Exactly4YearsOld() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(7, "Hyundai", "i20", 2018, 950, 2022);
        int expected = 950 + 100; // falls into else branch
        assertEquals(expected, car.calculateInsurance());
    }

    // 8. Test 20% calculation
    @Test
    public void testCalculateTwentyPercent() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(8, "Audi", "A3", 2015, 1000, 2022);
        int insurance = car.calculateInsurance(); // 1000 + 300 = 1300
        double expectedTwentyPercent = insurance * 0.20;
        assertEquals(expectedTwentyPercent, car.calculateTwentyPercent(), 0.001);
    }

    // 9. Test car ID is stored correctly
    @Test
    public void testCarId() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(99, "VW", "Golf", 2019, 1500, 2022);
        assertEquals(99, car.getId());
    }

    // 10. Test deleting a car from list
    @Test
    public void testDeleteCarFromList() {
        List<CarInsuranceCalculation.Car> carList = new ArrayList<>();
        CarInsuranceCalculation.Car car1 = new CarInsuranceCalculation.Car(1, "Mazda", "3", 2018, 1500, 2022);
        CarInsuranceCalculation.Car car2 = new CarInsuranceCalculation.Car(2, "Toyota", "Yaris", 2017, 1200, 2022);

        carList.add(car1);
        carList.add(car2);

        // remove car with ID 1
        carList.removeIf(c -> c.getId() == 1);

        assertEquals(1, carList.size()); // only 1 car left
        assertEquals(2, carList.get(0).getId()); // remaining car has ID 2
    }

    // 11. Test printReport (runs without errors)
    @Test
    public void testPrintReport() {
        CarInsuranceCalculation.Car car = new CarInsuranceCalculation.Car(11, "Subaru", "Impreza", 2019, 1800, 2022);
        car.printReport(); // if no exception is thrown, test passes
    }
}
