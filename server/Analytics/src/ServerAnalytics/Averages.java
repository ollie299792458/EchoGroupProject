package ServerAnalytics;

import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.ObjectMapper;

import java.io.IOException;
import java.net.URL;

public class Averages {

    private static void monthlyAverage() throws IOException {
        putMongo("month", totalEnergy(50, 2635200));
    }

    private static void weeklyAverage() throws IOException {
        putMongo("week", totalEnergy(40, 604800));
    }

    private static void dailyAverage() throws IOException {
        putMongo("day", totalEnergy(40, 86399));
    }

    private static void hourlyAverage() throws IOException {
        putMongo("hour", totalEnergy(30, 3600));
    }

    private static void putMongo(String key, double average) {

    }

    private static double totalEnergy(int time_units, int length) throws IOException {
        double totalEnergy=0;
        long endTime = (System.currentTimeMillis()-1) / 1000L;
        System.out.println(endTime);
        long startTime = endTime - length;
        ObjectMapper mapper = new ObjectMapper();
        int custWithData=0;

        for(int i=1; i<71; i++) {
            URL custURL = new URL("https://api.energybudget.co.uk/observed_data?customer=0055_UK000000" +
                    String.format("%02d", i) + "&sts=" + Long.toString(startTime) + "&ets=" +
                    Long.toString(endTime) + "&time_units=" + Integer.toString(time_units));

            JsonNode customer = mapper.readTree(custURL);
            JsonNode data = customer.get("data");
            System.out.println(customer.toString());

            if (data.get(0) != null) {
                if(data.get(0).get("root_powers") != null) {
                    System.out.println(customer.toString());
                    custWithData++;
                    JsonNode energies = data.get(0).get("root_powers");
         //           System.out.println(energies.toString());
                    for (JsonNode energy : energies) {
                        totalEnergy += energy.asDouble();
                    }
                    break;
                }
            }
        }
        System.out.println(totalEnergy/custWithData);
        return totalEnergy/custWithData;
    }

    public static void main(String[] args) {
//        String in = args[0];
//        try {
//            switch (in) {
//                case "m":
//                    monthlyAverage();
//                    break;
//                case "w":
//                    weeklyAverage();
//                    break;
//                case "d":
//                    dailyAverage();
//                    break;
//                case "h":
//                    hourlyAverage();
//                    break;
//                default:
//                    monthlyAverage();
//                    weeklyAverage();
//                    dailyAverage();
//                    hourlyAverage();
//                    break;
//            }
//        } catch (IOException e) {}
        try {
            dailyAverage();
        } catch (IOException e) {}
    }

}
