package Java_lab2_oop;

public class Car {
    private String brand;
    private Engine engine;
    private boolean isEngineRunning;

    private static int counter = 0;

    {
        this.brand = "Unknown";
        this.engine = new Engine();
        this.isEngineRunning = false;
        counter++;
    }

    public Car() {}

    public Car(String brand) {
        this.brand = brand;
        this.engine = new Engine();
    }

    public static void showCounter() {
        System.out.println("Кількість створених об'єктів Car: " + counter);
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public Engine getEngine() { return engine; }
    public void setEngine(Engine engine) { this.engine = engine; }
    public boolean isEngineRunning() { return isEngineRunning; }

    public class Engine {
        private int horsepower;
        private boolean engineWorks;

        public Engine() {
            this.horsepower = 100;
            this.engineWorks = true;
        }

        public Engine(int horsepower) {
            this.horsepower = horsepower;
            this.engineWorks = true;
        }

        public void startEngine() {
            if (engineWorks) {
                if (!isEngineRunning) {
                    isEngineRunning = true;
                    System.out.println("Двигун Car " + brand + " запущено.");
                } else {
                    System.out.println("Двигун Car " + brand + " вже працює.");
                }
            } else {
                System.out.println("Двигун зламаний і не може бути запущений.");
            }
        }

        public void stopEngine() {
            if (isEngineRunning) {
                isEngineRunning = false;
                System.out.println("Двигун Car " + brand + " зупинено.");
            } else {
                System.out.println("Двигун Car " + brand + " вже зупинено.");
            }
        }

        public boolean isEngineWorks() {
            return this.engineWorks;
        }

        public void setEngineMalfunction(boolean malfunction) {
            this.engineWorks = !malfunction;
            if (malfunction) {
                isEngineRunning = false;
                System.out.println("Двигун зламався.");
            } else {
                System.out.println("Двигун полагоджено.");
            }
        }

        public int getHorsepower() { return horsepower; }
    }
}