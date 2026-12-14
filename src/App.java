import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Welcome to our Garage");

            //Coustomer details
            System.out.println("Enter coustomer name: ");
            String name = sc.nextLine();

            System.out.println("Enter car number: ");
            String carNumber = sc.nextLine();

            System.out.println("Enter car type (Hatchback, Sedan, SUV): ");
            String carType = sc.nextLine();

            Coustomer coustomer = new Coustomer(name,carNumber,carType);

            Service[] services={
                    new Service(1,"Car Wash",200),
                    new Service(2,"Oil Change",300),
                    new Service(3,"Break Change",400),
                    new Service(4,"Engine Repair",500)
            };
            boolean[] selected = new boolean[services.length];

            //Service Selection
            while(true){
                System.out.println("Available Services: ");
                for(Service s : services){
                    System.out.println(s.getId()+". "+s.getName()+" - ₹"+s.getPrice()+" ");
                }

                System.out.println("0. Generate Bill");

                System.out.println("Select Service ID: ");
                int choice = sc.nextInt();

                if(choice <0 || choice > services.length){
                    System.out.println("Invalid Service Slection");
                    break;
                }

                int total = BillCalculator.calculateTotal(services,selected);
                if(choice==0){
                    //Final Billing
                    System.out.println("-------Final Bill--------");
                    System.out.println("Coustomer: " + coustomer.getName());
                    System.out.println("Car Number: " + coustomer.getCarNumber());
                    System.out.println("Car Type: " + coustomer.getCarType());
                    System.out.println("\nServices Avialed :");

                    //Output
                    System.out.println("Your total bill is : " + total);
                    break;
                }
                System.out.println("Service Added:"+ services[choice-1].getName());

                selected[choice-1] = true;
            }
        }


        catch (Exception e){
            System.out.println("Error"+ e.getMessage());
        }


    }
}
