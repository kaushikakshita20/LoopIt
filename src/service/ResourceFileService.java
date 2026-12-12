
package service;

import model.Resource;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class ResourceFileService {

    private static final String FILE_PATH = "data/resources.csv";


    public void exportResources(Collection<Resource> resources) {


        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }


        try (FileWriter writer = new FileWriter(FILE_PATH)) {


            writer.write("ID,Name,Category,Description,OwnerID,Available,BorrowingType,PricePerDay,SecurityDeposit\n");


            if (resources == null || resources.isEmpty()) {
                System.out.println("No resources found to export.");
                return;
            }


            for (Resource r : resources) {

                writer.write(
                        r.getResourceId() + "," +
                                escapeCsv(r.getName()) + "," +
                                escapeCsv(r.getCategory()) + "," +
                                escapeCsv(r.getDescription()) + "," +
                                r.getOwnerId() + "," +
                                r.isAvailable() + "," +
                                escapeCsv(r.getBorrowingType()) + "," +
                                r.getPricePerDay() + "," +
                                r.getSecurityDeposit() + "\n"
                );
            }

            System.out.println("Resources exported successfully!");
            System.out.println("File location: " + FILE_PATH);

        } catch (IOException e) {
            System.out.println("Error exporting resources: " + e.getMessage());
        }
    }


    private String escapeCsv(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
