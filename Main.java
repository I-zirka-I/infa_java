import java.util.Arrays;

public class Main{
    public static Car[] getCarByBrend(Car[] cars, String brend) {
           return Arrays.stream(cars)
                   .filter(car -> car.getBrand().equalsIgnoreCase(brend))
                   .toArray(Car[]::new);
       }
   public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
       int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
              return Arrays.stream(cars)
               .filter(car -> car.getBrand().equalsIgnoreCase(brend) && (currentYear - car.getYear() > years))
               .toArray(Car[]::new);
   }
   
       public static void main(String[] args) {
           Car[] cars = {
               new Car(1, "Toyota", "Camry", 2020, "Black", 30000, "ABC123"),
               new Car(2, "Dodge", "Hellcat", 2018, "Red", 200000, "DEF456"),
               new Car(3, "Toyota", "Corolla", 2019, "Blue", 25000, "GHI789")
           };

           Car[] toyotaCars = getCarByBrend(cars, "Toyota");
           System.out.println("Количество машин Toyota: " + toyotaCars.length);
           Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 1);
           System.out.println("Количество старых машин Toyota: " + oldToyotaCars.length);
    
       }
}