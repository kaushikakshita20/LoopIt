//Ishita
package service;

import model.Resource;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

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


    public void readExportedResources() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }



    public List<Resource> importResources() {

        List<Resource> resources = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            String line;
            reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {

                try {
                    List<String> data = parseCsvLine(line);

                    if (data.size() != 9) {
                        System.out.println("Invalid row skipped.");
                        continue;
                    }

                    int id = Integer.parseInt(data.get(0).trim());
                    String name = data.get(1).trim();
                    String category = data.get(2).trim();
                    String description = data.get(3).trim();
                    int ownerId = Integer.parseInt(data.get(4).trim());
                    String availableValue = data.get(5).trim();
                    boolean available =
                            Boolean.parseBoolean(availableValue);
                    String borrowingType = data.get(6).trim();
                    double pricePerDay =
                            Double.parseDouble(data.get(7).trim());
                    double securityDeposit =
                            Double.parseDouble(data.get(8).trim());

                    if (id <= 0 || ownerId <= 0
                            || name.isEmpty() || category.isEmpty()
                            || (!availableValue.equalsIgnoreCase("true")
                            && !availableValue.equalsIgnoreCase("false"))) {

                        System.out.println("Invalid resource skipped.");
                        continue;
                    }

                    Resource resource = new Resource(
                            id, name, category, description,
                            ownerId, available, borrowingType,
                            pricePerDay, securityDeposit
                    );

                    if (!resource.isValidPricing()) {
                        System.out.println("Invalid pricing skipped.");
                        continue;
                    }

                    resources.add(resource);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Row skipped.");
                }
            }

            System.out.println("Imported resources: " + resources.size());

        } catch (IOException e) {
            System.out.println("Import error: " + e.getMessage());
        }

        return resources;
    }


    public void createBackup() {

        String backupFile = "data/resources_backup.csv";

        try (FileInputStream input = new FileInputStream(FILE_PATH);
             FileOutputStream output = new FileOutputStream(backupFile)) {

            int data;

            while ((data = input.read()) != -1) {
                output.write(data);
            }

            System.out.println("Backup created successfully!");

        } catch (IOException e) {
            System.out.println("Error creating backup: " + e.getMessage());
        }
    }

    private List<String> parseCsvLine(String line) {

        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char ch = line.charAt(i);

            if (ch == '"') {

                if (insideQuotes
                        && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    value.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (ch == ',' && !insideQuotes) {

                values.add(value.toString());
                value.setLength(0);

            } else {
                value.append(ch);
            }
        }

        values.add(value.toString());

        return values;
    }

    private String escapeCsv(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
