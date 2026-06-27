import java.util.Scanner;
class Train {
    int trainNo;//declare variable
    String trainName;
    String source;
    String destination;
    int fare;
    int seats;
    Train(int trainNo, String trainName, String source,
          String destination, int fare, int seats) {//constructor
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.fare = fare;
        this.seats = seats;//initialize variable
    }
    void displayTrain() {
        System.out.println("------------------------------------------");
        System.out.println("Train No       : " + trainNo);
        System.out.println("Train Name     : " + trainName);
        System.out.println("Source         : " + source);
        System.out.println("Destination    : " + destination);
        System.out.println("Fare           : ₹" + fare);
        System.out.println("Available Seat : " + seats);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Train[] train = new Train[3];//array create
        train[0] = new Train(101, "Chennai Express", "Chennai", "Coimbatore", 450, 10);
        train[1] = new Train(102, "Kovai Express", "Coimbatore", "Chennai", 500, 8);
        train[2] = new Train(103, "Nilgiri Express", "Chennai", "Mettupalayam", 350, 6);
        int passengerNumber = 1001;    //object
        while (true) {//infinite loop
            System.out.println("\n========================================");
            System.out.println("     RAILWAY RESERVATION SYSTEM");
            System.out.println("========================================");
            System.out.println("1. View Available Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Trains");
                    for (int i = 0; i < train.length; i++) {
                        train[i].displayTrain();
                    }
                    break;
                case 2:
                    System.out.println("\nBooking Ticket...");
                    for (int i = 0; i < train.length; i++) {
                        train[i].displayTrain();
                    }
                    System.out.println("\nSTEP 2 : Select Train");
                    System.out.print("Enter Train Number : ");
                    int trainNo = sc.nextInt();
                    Train selectedTrain = null;
                    for (int i = 0; i < train.length; i++) {
                        if (train[i].trainNo == trainNo) {
                            selectedTrain = train[i];
                            break;
                        }
                    }
                    if (selectedTrain == null) {
                        System.out.println("Invalid Train Number.");
                        break; 
                    }
                    System.out.println("\nSTEP 3 : Number of Passengers");
                    System.out.print("Enter Number of Passengers : ");
                    int count = sc.nextInt();
                    if (count > selectedTrain.seats) {
                        System.out.println("Seats Not Available.");
                        break; 
                    }
                    sc.nextLine(); 
                    String[] passengerNames = new String[count];
                    System.out.println("\nSTEP 4 : Passenger Details");
                    for (int i = 0; i < count; i++) {
                        System.out.print("Passenger " + (i + 1) + " Name : ");
                        passengerNames[i] = sc.nextLine();
                    }
                    int totalFare = count * selectedTrain.fare;
                    System.out.println("\nSTEP 5 : Payment");
                    System.out.println("Total Fare : ₹" + totalFare);
                    System.out.println("1. UPI");
                    System.out.println("2. Debit Card");
                    System.out.println("3. Credit Card");
                    System.out.println("4. Cash");
                    System.out.print("Select Payment Method : ");
                    int payment = sc.nextInt();
                    String paymentMethod;
                    switch (payment) {
                        case 1: paymentMethod = "UPI"; break;
                        case 2: paymentMethod = "Debit Card"; break;
                        case 3: paymentMethod = "Credit Card"; break;
                        case 4: paymentMethod = "Cash"; break;
                        default: paymentMethod = "Unknown";
                    }
                    System.out.print("Enter Amount Paid : ₹");
                    int amount = sc.nextInt();
                    if (amount < totalFare) {
                        System.out.println("Payment Failed. Insufficient Amount.");
                        break; 
                    }
                    System.out.println("\nSTEP 6 : Seat Allocation");
                    int startingSeatIndex = 10 - selectedTrain.seats + 1; 
                    selectedTrain.seats -= count;
                    for (int i = 0; i < count; i++) {
                        System.out.println("\n-------------------------------");
                        System.out.println("Passenger Number : " + passengerNumber++);
                        System.out.println("Passenger Name   : " + passengerNames[i]);
                        System.out.println("Train            : " + selectedTrain.trainName);
                        System.out.println("From             : " + selectedTrain.source);
                        System.out.println("To               : " + selectedTrain.destination);
                        System.out.println("Seat Number      : S" + (startingSeatIndex + i));
                        System.out.println("Fare             : ₹" + selectedTrain.fare);
                        System.out.println("Payment          : " + paymentMethod);
                        System.out.println("Status           : Confirmed");
                        System.out.println("-------------------------------");
                    }
                    System.out.println("\nBooking Successful!");
                    System.out.println("Remaining Seats : " + selectedTrain.seats);
                    sc.nextLine(); 
                    System.out.print("\nDo you want to view summary booking details? (Y/N): ");
                    String viewChoice = sc.nextLine();
                    if (viewChoice.equalsIgnoreCase("Y")) {
                        System.out.println("\n=================================");
                        System.out.println("        BOOKING DETAILS");
                        System.out.println("=================================");
                        System.out.println("Train Number : " + selectedTrain.trainNo);
                        System.out.println("Train Name   : " + selectedTrain.trainName);
                        System.out.println("Source       : " + selectedTrain.source);
                        System.out.println("Destination  : " + selectedTrain.destination);
                        System.out.println("\nPassenger List");
                        int receiptPassNoStart = passengerNumber - count; 
                        for (int i = 0; i < count; i++) {
                            System.out.println("--------------------------------");
                            System.out.println("Passenger No : " + (receiptPassNoStart + i));
                            System.out.println("Passenger    : " + passengerNames[i]);
                            System.out.println("Seat Number  : S" + (startingSeatIndex + i));
                            System.out.println("Fare         : ₹" + selectedTrain.fare);
                        }
                        System.out.println("--------------------------------");
                        System.out.println("Total Fare   : ₹" + totalFare);
                        System.out.println("Payment Mode : " + paymentMethod);
                        System.out.println("Booking      : Confirmed");
                        System.out.println("=================================");
                    }
                    break;

                case 3:
                    System.out.println("Thank You for using Railway Reservation System.");
                    sc.close();
                    return; 
                default:
                    System.out.println("Invalid Choice. Please choose a valid menu item.");
            }
        }
    }
}