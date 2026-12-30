public class Problem4 {
    public static void main(String[] args) {

        int[] machineId = {102, 150, 204, 250, 300};

        String[] type = {
            "Compute", "Compute", "Graphics",
            "Storage", "Storage"
        };

        int compute = 0;
        int storage = 0;
        int graphics = 0;

        double totalCost = 0;

        
        for (int i = 0; i < machineId.length; i++) {

            if (type[i].equals("Compute")) {
                compute++;
                totalCost = totalCost + 5;
            }
            else if (type[i].equals("Storage")) {
                storage++;
                totalCost = totalCost + 3;
            }
            else if (type[i].equals("Graphics")) {
                graphics++;
                totalCost = totalCost + 22;
            }
        }

      
        System.out.println("Rack Summary:");
        System.out.println("Compute: " + compute);
        System.out.println("Storage: " + storage);
        System.out.println("Graphics: " + graphics);
        System.out.println("Total Hourly Cost: Rs. " + totalCost);

       
        int searchId = 204;

        int low = 0;
        int high = machineId.length - 1;

        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (machineId[mid] == searchId) {

                System.out.println("Machine ID: " + machineId[mid]);
                System.out.println("Category: " + type[mid]);

                if (type[mid].equals("Compute")) {
                    System.out.println("Hourly Rate: Rs. 5");
                }
                else if (type[mid].equals("Storage")) {
                    System.out.println("Hourly Rate: Rs. 3");
                }
                else if (type[mid].equals("Graphics")) {
                    System.out.println("Hourly Rate: Rs. 22");
                }

                found = true;
                break;
            }
            else if (machineId[mid] < searchId) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Machine ID not found");
        }
    }
}