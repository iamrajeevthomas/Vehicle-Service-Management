import java.util.Scanner;

// -------------------- Customer Class --------------------
class Customer {
    private int customerId;
    private String name;
    private String phone;

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
    }
}

// -------------------- Vehicle Class --------------------
class Vehicle {
    private int vehicleId;
    private String vehicleNumber;
    private String vehicleType;
    private int customerId;

    public Vehicle(int vehicleId, String vehicleNumber,
                   String vehicleType, int customerId) {
        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.customerId = customerId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void displayVehicle() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Customer ID: " + customerId);
    }
}

// -------------------- Technician Class --------------------
class Technician {
    private int technicianId;
    private String name;
    private String specialization;

    public Technician(int technicianId, String name, String specialization) {
        this.technicianId = technicianId;
        this.name = name;
        this.specialization = specialization;
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void displayTechnician() {
        System.out.println("Technician ID: " + technicianId);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
    }
}

// -------------------- Service Class --------------------
class Service {
    private int serviceId;
    private int vehicleId;
    private String serviceDate;
    private String serviceType;
    private double cost;
    private int technicianId;

    public Service(int serviceId, int vehicleId, String serviceDate,
                   String serviceType, double cost, int technicianId) {
        this.serviceId = serviceId;
        this.vehicleId = vehicleId;
        this.serviceDate = serviceDate;
        this.serviceType = serviceType;
        this.cost = cost;
        this.technicianId = technicianId;
    }

    public void displayService() {
        System.out.println("Service ID: " + serviceId);
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Service Date: " + serviceDate);
        System.out.println("Service Type: " + serviceType);
        System.out.println("Cost: " + cost);
        System.out.println("Assigned Technician ID: " + technicianId);
    }
}

// -------------------- Main Class --------------------
public class VehicleServiceManagement {

    static Customer[] customers = new Customer[20];
    static Vehicle[] vehicles = new Vehicle[20];
    static Technician[] technicians = new Technician[20];
    static Service[] services = new Service[50];

    static int customerCount = 0;
    static int vehicleCount = 0;
    static int technicianCount = 0;
    static int serviceCount = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Vehicle Service Management =====");
            System.out.println("1. Register Customer");
            System.out.println("2. Register Vehicle");
            System.out.println("3. Register Technician");
            System.out.println("4. Add Service & Assign Technician");
            System.out.println("5. View Customers");
            System.out.println("6. View Vehicles");
            System.out.println("7. View Technicians");
            System.out.println("8. View Service History");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    customers[customerCount++] =
                            new Customer(cid, cname, phone);
                    System.out.println("Customer Registered!");
                    break;

                case 2:
                    System.out.print("Enter Vehicle ID: ");
                    int vid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Vehicle Number: ");
                    String vnum = sc.nextLine();
                    System.out.print("Enter Vehicle Type: ");
                    String vtype = sc.nextLine();
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();

                    vehicles[vehicleCount++] =
                            new Vehicle(vid, vnum, vtype, custId);
                    System.out.println("Vehicle Registered!");
                    break;

                case 3:
                    System.out.print("Enter Technician ID: ");
                    int tid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String tname = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();

                    technicians[technicianCount++] =
                            new Technician(tid, tname, spec);
                    System.out.println("Technician Registered!");
                    break;

                case 4:
                    System.out.print("Enter Service ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Service Date: ");
                    String date = sc.nextLine();
                    System.out.print("Enter Service Type: ");
                    String stype = sc.nextLine();
                    System.out.print("Enter Cost: ");
                    double cost = sc.nextDouble();
                    System.out.print("Enter Technician ID: ");
                    int techId = sc.nextInt();

                    services[serviceCount++] =
                            new Service(sid, vehicleId, date, stype, cost, techId);
                    System.out.println("Service Added & Technician Assigned!");
                    break;

                case 5:
                    for (int i = 0; i < customerCount; i++) {
                        customers[i].displayCustomer();
                        System.out.println("----------------");
                    }
                    break;

                case 6:
                    for (int i = 0; i < vehicleCount; i++) {
                        vehicles[i].displayVehicle();
                        System.out.println("----------------");
                    }
                    break;

                case 7:
                    for (int i = 0; i < technicianCount; i++) {
                        technicians[i].displayTechnician();
                        System.out.println("----------------");
                    }
                    break;

                case 8:
                    for (int i = 0; i < serviceCount; i++) {
                        services[i].displayService();
                        System.out.println("----------------");
                    }
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}