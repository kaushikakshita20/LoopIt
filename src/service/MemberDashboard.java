// 17.11.2026 - AKSHITA KAUSHIK
// 22.11.2026 - ISHITA
package service;
import model.User;
import model.Resource;
import java.util.List;
import java.util.Scanner;
import threading.ReportManager;
import java.util.Collection;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class MemberDashboard {
    private ResourceService resourceService;
    private BookingService bookingService;
    private UserService userService;
    private ReportManager reportManager = new ReportManager();
    public MemberDashboard(ResourceService resourceService,
                           BookingService bookingService,
                           UserService userService) {
        this.resourceService = resourceService;
        this.bookingService = bookingService;
        this.userService = userService;
    }

    public void showDashboard(User user, Scanner sc) {
        while (true) {
            System.out.println("\n================================");
            System.out.println("             LOOP IT");
            System.out.println("        MEMBER DASHBOARD");
            System.out.println("================================");
            System.out.println("Welcome, " + user.getName() + "!");
            System.out.println("--------------------------------");
            System.out.println("1. Browse Resources");
            System.out.println("2. Search Resources");
            System.out.println("3. Lend a Resource");
            System.out.println("4. Borrow a Resource");
            System.out.println("5. Return a Resource");
            System.out.println("6. My Borrowing History");
            System.out.println("7. Sort Resources");
            System.out.println("8. View My Earnings Report");
            System.out.println("9. My Profile");
            System.out.println("10. Logout");
            System.out.println("================================");
            System.out.print("Enter your choice: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }
            switch (choice) {
                case 1:

                    while (true) {

                        System.out.println("\n--- BROWSE RESOURCES ---");
                        System.out.println("1. View All Resources");
                        System.out.println("2. View Available Resources");
                        System.out.println("3. View Free Resources");
                        System.out.println("4. View Paid Resources");
                        System.out.println("5. View Unique Categories");
                        System.out.println("6. Top 5 Cheapest Available Resources");
                        System.out.println("7. View All Resource Names");
                        System.out.println("8. View Total Potential Daily Rental Value");
                        System.out.println("9. View Resources Category-wise");
                        System.out.println("10. View Average Rental Price");
                        System.out.println("11. Check Resource Availability");
                        System.out.println("0. Back to Dashboard");

                        System.out.print("Enter choice: ");

                        int browseChoice;

                        try {
                            browseChoice = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Enter a valid number!");
                            continue;
                        }

                        switch (browseChoice) {

                            case 1:
                                resourceService.viewResources();
                                break;

                            case 2:
                                showAvailableResources();
                                break;

                            case 3:
                                showFreeResources();
                                break;
                            case 4:
                                showPaidResources();
                                break;

                            case 5:
                                showDistinctCategories();
                                break;

                            case 6:
                                showTopFiveResources();
                                break;

                            case 7:
                                showResourceNames();
                                break;

                            case 8:
                                showTotalPotentialRentalValue();
                                break;

                            case 9:
                                showCategoryWiseCount();
                                break;

                            case 10:
                                showAverageRentalPrice();
                                break;

                            case 11:
                                checkResourceAvailability();
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                        if (browseChoice == 0) {
                            break;
                        }
                    }

                    break;
                case 2:
                    System.out.print("Enter resource name/category/keyword: ");
                    String keyword = sc.nextLine();
                    List<Resource> results = resourceService.searchResource(keyword);
                    List<Resource> filteredResults = results.stream().filter(resource -> resource != null)
                            .sorted(Comparator.comparing(
                                    Resource::getName,
                                    String.CASE_INSENSITIVE_ORDER
                            ))
                            .collect(Collectors.toList());
                    if (filteredResults.isEmpty()) {
                        System.out.println("No matching resources found.");
                    } else {
                        filteredResults.forEach(resource -> System.out.println(
                                "ID: " + resource.getResourceId()
                                        + " | Name: " + resource.getName()
                                        + " | Category: " + resource.getCategory()
                                        + " | Type: " + resource.getBorrowingType()
                                        + " | Price/Day: Rs. " + resource.getPricePerDay()
                                        + " | Deposit: Rs. " + resource.getSecurityDeposit()
                        ));
                    }
                    break;
                case 3: {
                    System.out.println("\n--- LEND A RESOURCE ---");
                    System.out.print("Enter resource name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    System.out.println("\nSelect Borrowing Type:");
                    System.out.println("1. FREE");
                    System.out.println("2. PAID");
                    System.out.print("Enter your choice: ");

                    String borrowingType;
                    double pricePerDay = 0;
                    double securityDeposit = 0;

                    int typeChoice;

                    try {
                        typeChoice = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid borrowing type!");
                        break;
                    }

                    if (typeChoice == 1) {

                        borrowingType = "FREE";

                        System.out.println("This resource will be FREE.");
                        System.out.println("Price per day: Rs. 0");
                        System.out.println("Security deposit: Rs. 0");

                    } else if (typeChoice == 2) {

                        borrowingType = "PAID";

                        try {
                            System.out.print("Enter price per day: Rs. ");
                            pricePerDay = Double.parseDouble(sc.nextLine());

                            System.out.print("Enter security deposit: Rs. ");
                            securityDeposit = Double.parseDouble(sc.nextLine());

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter valid amounts!");
                            break;
                        }

                    } else {

                        System.out.println("Invalid borrowing type!");
                        break;
                    }

                    Resource resource = new Resource(
                            0,  // ID generated automatically by MySQL
                            name,
                            category,
                            description,
                            user.getUserId(),
                            true,
                            borrowingType,
                            pricePerDay,
                            securityDeposit
                    );
                    if (resourceService.addResource(resource, user)) {
                        System.out.println("Resource added successfully!");
                    } else {
                        System.out.println("Failed to add resource. Please check the details.");
                    }


                    break;
                }
                case 4: {
                    System.out.println("\n--- BORROW A RESOURCE ---");
                    resourceService.viewResources();
                    System.out.print("Enter Resource ID to borrow: ");
                    try {
                        int resourceId = Integer.parseInt(sc.nextLine());
                        bookingService.requestBorrow(user, resourceId);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid Resource ID!");
                    }
                    break;
                }

                case 5: {
                    System.out.println("\n--- RETURN A RESOURCE ---");
                    bookingService.viewActiveBookings(user);
                    System.out.print("Enter Booking ID to return: ");
                    try {
                        int bookingId = Integer.parseInt(sc.nextLine());
                        bookingService.returnResource(bookingId, user);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid Booking ID!");
                    }
                    break;
                }
                case 6:
                    bookingService.viewBorrowingHistory(user);
                    break;
                case 7: {
                    System.out.println("\n========== SORT RESOURCES ==========");
                    System.out.println("1. Sort by Name (A-Z)");
                    System.out.println("2. Sort by Category");
                    System.out.println("3. Sort by Name (Z-A)");
                    System.out.println("4. Sort by Resource ID");
                    System.out.print("Enter your choice: ");
                    try {
                        int sortChoice = Integer.parseInt(sc.nextLine());
                        switch (sortChoice) {
                            case 1:
                                resourceService.displayResources(
                                        resourceService.sortResourcesByName()
                                );
                                break;
                            case 2:
                                resourceService.displayResources(
                                        resourceService.sortResourcesByCategory()
                                );
                                break;
                            case 3:
                                resourceService.displayResources(
                                        resourceService.sortResourcesByNameDescending()
                                );
                                break;
                            case 4:
                                resourceService.displayResources(
                                        resourceService.sortResourcesById()
                                );
                                break;
                            default:
                                System.out.println("Invalid sorting choice!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    }
                    break;
                }
                case 8: {
                    System.out.println("\n--- MY EARNINGS REPORT ---");
                    reportManager.generateEarningsReport(
                            user,
                            bookingService.getAllBookings()
                    );
                    break;
                }
                case 9:
                    showProfile(user,sc);
                    break;

                case 10:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        }
    }

    private void showAvailableResources() {

        Collection<Resource> resources =
                resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources available.");
            return;
        }

        System.out.println("\n--- AVAILABLE RESOURCES ---");

        List<Resource> availableResources = resources.stream()

                .filter(resource -> resource != null)
                .filter(Resource::isAvailable)

                .sorted(Comparator.comparing(
                        Resource::getName,
                        Comparator.nullsLast(
                                String.CASE_INSENSITIVE_ORDER
                        )
                ))

                .collect(Collectors.toList());

        if (availableResources.isEmpty()) {
            System.out.println("No available resources found.");
            return;
        }

        availableResources.forEach(resource ->
                System.out.println(
                        "ID: " + resource.getResourceId()
                                + " | Name: " + resource.getName()
                                + " | Category: " + resource.getCategory()
                                + " | Type: " + resource.getBorrowingType()
                                + " | Price/Day: Rs. " + resource.getPricePerDay()
                                + " | Deposit: Rs. " + resource.getSecurityDeposit()
                )
        );
    }

    private void showFreeResources() {

        Collection<Resource> resources =
                resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources available.");
            return;
        }

        System.out.println("\n--- FREE RESOURCES ---");

        List<Resource> freeResources = resources.stream()
                .filter(resource -> resource != null)

                .filter(resource ->
                        resource.getBorrowingType() != null
                                && resource.getBorrowingType()
                                .equalsIgnoreCase("FREE")
                )

                .sorted(Comparator.comparing(
                        Resource::getName,
                        Comparator.nullsLast(
                                String.CASE_INSENSITIVE_ORDER
                        )
                ))

                .collect(Collectors.toList());

        if (freeResources.isEmpty()) {
            System.out.println("No free resources found.");
            return;
        }

        freeResources.forEach(resource ->
                System.out.println(
                        "ID: " + resource.getResourceId()
                                + " | Name: " + resource.getName()
                                + " | Category: " + resource.getCategory()
                                + " | Type: " + resource.getBorrowingType()
                                + " | Price/Day: Rs. " + resource.getPricePerDay()
                                + " | Deposit: Rs. " + resource.getSecurityDeposit()
                )
        );
    }

    private void showPaidResources() {

        Collection<Resource> resources =
                resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources available.");
            return;
        }

        System.out.println("\n--- PAID RESOURCES ---");

        List<Resource> paidResources = resources.stream()

                .filter(resource -> resource != null)

                .filter(resource ->
                        resource.getBorrowingType() != null
                                && resource.getBorrowingType()
                                .equalsIgnoreCase("PAID")
                )

                .sorted(Comparator.comparingDouble(
                        Resource::getPricePerDay
                ))

                .collect(Collectors.toList());

        if (paidResources.isEmpty()) {
            System.out.println("No paid resources found.");
            return;
        }

        paidResources.forEach(resource ->
                System.out.println(
                        "ID: " + resource.getResourceId()
                                + " | Name: " + resource.getName()
                                + " | Category: " + resource.getCategory()
                                + " | Type: " + resource.getBorrowingType()
                                + " | Price/Day: Rs. " + resource.getPricePerDay()
                                + " | Deposit: Rs. " + resource.getSecurityDeposit()
                )
        );
    }

    private void showDistinctCategories() {

        Collection<Resource> resources =
                resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources available.");
            return;
        }

        System.out.println("\n--- UNIQUE RESOURCE CATEGORIES ---");

        List<String> categories = resources.stream()

                .filter(resource -> resource != null)

                .map(Resource::getCategory)

                .filter(category -> category != null && !category.isBlank())

                .map(String::trim).distinct()

                .sorted(String.CASE_INSENSITIVE_ORDER).collect(Collectors.toList());
        if (categories.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }
        categories.forEach(System.out::println);
        System.out.println("Total unique categories: " + categories.size());
    }
    private void showTopFiveResources() {
        Collection<Resource> resources = resourceService.getAllResources();
        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources found.");
            return;
        }
        List<Resource> topFive = resources.stream()
                .filter(resource -> resource != null)
                .filter(Resource::isAvailable)
                .sorted(
                        Comparator.comparingDouble(Resource::getPricePerDay)
                                .thenComparing(
                                        Resource::getName,
                                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                                )
                )
                .limit(5).collect(Collectors.toList());
        if (topFive.isEmpty()) {
            System.out.println("No available resources found.");
            return;
        }
        System.out.println("\n--- TOP 5 CHEAPEST AVAILABLE RESOURCES ---");
        topFive.forEach(resource ->
                System.out.println(
                        "ID: " + resource.getResourceId()
                                + " | Name: " + resource.getName()
                                + " | Price/Day: Rs. " + resource.getPricePerDay()
                                + " | Type: " + resource.getBorrowingType()
                )
        );
    }
    private void showResourceNames() {

        Collection<Resource> resources = resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources found.");
            return;
        }

        List<String> resourceNames = resources.stream()
                .filter(resource -> resource != null)
                .map(Resource::getName)
                .filter(name -> name != null && !name.isBlank())
                .map(String::trim)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.toList());

        if (resourceNames.isEmpty()) {
            System.out.println("No resource names found.");
            return;
        }

        System.out.println("\n--- RESOURCE NAMES ---");

        resourceNames.forEach(System.out::println);

        System.out.println("Total resources: " + resourceNames.size());
    }

    private void showTotalPotentialRentalValue() {

        Collection<Resource> resources = resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources found.");
            return;
        }

        double totalValue = resources.stream()
                .filter(resource -> resource != null)
                .filter(Resource::isAvailable)
                .filter(resource ->
                        resource.getBorrowingType() != null
                                && resource.getBorrowingType().equalsIgnoreCase("PAID"))
                .map(Resource::getPricePerDay)
                .reduce(0.0, Double::sum);

        System.out.println("\n--- POTENTIAL DAILY RENTAL VALUE ---");
        System.out.println("Total potential daily rental value: Rs. " + totalValue);
    }

    private void showCategoryWiseCount() {

        Collection<Resource> resources = resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources found.");
            return;
        }

        Map<String, Long> categoryCount = resources.stream()
                .filter(resource -> resource != null)
                .map(Resource::getCategory)
                .filter(category -> category != null && !category.isBlank())
                .map(String::trim)
                .collect(Collectors.groupingBy(
                        category -> category.toUpperCase(Locale.ROOT),
                        TreeMap::new,
                        Collectors.counting()
                ));

        if (categoryCount.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }

        System.out.println("\n--- CATEGORY-WISE RESOURCE COUNT ---");
        categoryCount.forEach((category, count) ->
                System.out.println(category + " : " + count)
        );
    }

    private void showAverageRentalPrice() {

        Collection<Resource> resources = resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources found.");
            return;
        }

        OptionalDouble averagePrice = resources.stream()
                .filter(resource -> resource != null)
                .filter(resource ->
                        resource.getBorrowingType() != null
                                && resource.getBorrowingType().equalsIgnoreCase("PAID"))
                .mapToDouble(Resource::getPricePerDay)
                .average();

        if (averagePrice.isEmpty()) {
            System.out.println("No paid resources found.");
            return;
        }

        System.out.println("\n--- AVERAGE RENTAL PRICE ---");
        System.out.println("Average price per day: Rs. " + averagePrice.getAsDouble());
    }

    private void checkResourceAvailability() {

        Collection<Resource> resources = resourceService.getAllResources();

        if (resources == null || resources.isEmpty()) {
            System.out.println("No resources found.");
            return;
        }

        boolean available = resources.stream()
                .filter(resource -> resource != null)
                .anyMatch(Resource::isAvailable);

        if (available) {
            System.out.println("Yes! Resources are available for borrowing.");
        } else {
            System.out.println("Currently, no resources are available.");
        }
    }
    private void showProfile(User user,Scanner sc) {

        while (true) {
            System.out.println("\n========== MY PROFILE ==========");
            System.out.println("1. View Personal Information");
            System.out.println("2. My Activity Statistics");
            System.out.println("3. Edit Profile");
            System.out.println("4. Change Password");
            System.out.println("5. Back to Dashboard");

            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- PERSONAL INFORMATION ---");
                    System.out.println("Member ID : " + user.getUserId());
                    System.out.println("Name      : " + user.getName());
                    System.out.println("Email     : " + user.getEmail());
                    System.out.println("Phone     : " + user.getPhone());
                    System.out.println("Address   : " + user.getAddress());
                    System.out.println("Role      : " + user.getRole());
                    break;

                case 2:
                    showActivityStatistics(user);
                    break;
                case 3:
                    editProfile(user, sc);
                    break;
                case 4:
                    changePassword(user, sc);
                    break;
                case 5:
                    return;

                default:
                    System.out.println("This option is not implemented yet.");
            }
        }
    }

    private void editProfile(User user, Scanner sc) {

        System.out.println("\n========== EDIT PROFILE ==========");

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        System.out.print("Enter new phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter new address: ");
        String address = sc.nextLine();

        userService.editProfile(user, name, email, phone, address);
    }

    private void changePassword(User user, Scanner sc) {

        System.out.println("\n========== CHANGE PASSWORD ==========");

        System.out.print("Enter current password: ");
        String currentPassword = sc.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = sc.nextLine();

        System.out.print("Confirm new password: ");
        String confirmPassword = sc.nextLine();

        userService.changePassword(
                user,
                currentPassword,
                newPassword,
                confirmPassword
        );
    }

    private void showActivityStatistics(User user) {
        System.out.println("\n========== MY ACTIVITY STATISTICS ==========");

        int totalBookings = bookingService.getUserBookingCount(user.getUserId());
        int activeBookings = bookingService.getUserActiveBookingCount(user.getUserId());

        long resourcesLent = resourceService.getAllResources()
                .stream()
                .filter(resource -> resource != null)
                .filter(resource -> resource.getOwnerId() == user.getUserId())
                .count();

        double totalEarnings = new EarningsService()
                .calculateTotalEarnings(user, bookingService.getAllBookings());

        System.out.println("Total Bookings: " + totalBookings);
        System.out.println("Active Borrowings: " + activeBookings);
        System.out.println("Resources Listed: " + resourcesLent);
        System.out.println("Total Earnings: Rs. " + totalEarnings);
    }
}
