package src.util;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import src.model.ServiceRequest;

public class FileUtil {

    public static final String FILE_NAME="resources.txt";

    public static void saveToFile(List<ServiceRequest> requests) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
           for (ServiceRequest request : requests) {
                writer.println(request.getDescription() +";"+request.getStatus());
            }
        } catch (IOException e) {
           System.out.println("Error while saving to file: " + e.getMessage());
        }
    }

    public static List<ServiceRequest> loadFromFile() {
        List<ServiceRequest> requests = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists())  return requests;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(";");
                if (parts.length == 2) {
                    ServiceRequest request = new ServiceRequest(parts[0]);
                    request.setStatus(parts[1]);
                    requests.add(request);
                }
            }
        } catch (IOException e) {
            System.out.println("Error while loading from file: " + e.getMessage());
        }
        return requests;
    }
    
}