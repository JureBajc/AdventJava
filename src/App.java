public class App {
    public static void main(String[] args) throws Exception {
        for(int i = 1; i <= 25; i++) {
            runDay("Day" + i);
            runDay("Day" + i + "_2");
        }
    }

    private static void runDay(String className) throws Exception {
        try {
            Class<?> clazz = Class.forName(className);
            Day day = (Day) clazz.getDeclaredConstructor().newInstance();

            System.out.println("Running " + className);
            day.solve();

        } catch (ClassNotFoundException e) {
            
        }
    }
}