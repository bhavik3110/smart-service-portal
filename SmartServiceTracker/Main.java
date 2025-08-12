import java.util.*;

import src.model.ServiceRequest;
import src.util.FileUtil;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<ServiceRequest> serviceRequests = FileUtil.loadFromFile();

        while (true) {
            System.out.println("\nSMART SERVICE TRACKER");
            System.out.println("1. Add Service Request");
            System.out.println("2. View All Requests");
            System.out.println("3. Update Service Requests");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter service request detail: ");
                String request = scanner.nextLine();
                serviceRequests.add(new ServiceRequest(request));
                FileUtil.saveToFile(serviceRequests);
                System.out.println("Request added!");
            } else if (choice == 2) {
                System.out.println("All Requests:");
                for (int i = 0; i < serviceRequests.size(); i++) {
                    System.out.println((i + 1) + ". " + serviceRequests.get(i));
                }
            } else if(choice == 3){
               System.out.println("Enter request number to update Status");
               int index = scanner.nextInt() -1;
               scanner.nextLine();
               if(index >= 0 && index < serviceRequests.size()){
                System.out.println("Enter new status (eg. In progress, Completed)");
                String newStatus = scanner.nextLine();
                serviceRequests.get(index).setStatus(newStatus);
                FileUtil.saveToFile(serviceRequests);
                System.out.println("Status Updated.....");
               }else{
                System.out.println("Invalid Request");
               }
            }
            else if (choice == 4) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}