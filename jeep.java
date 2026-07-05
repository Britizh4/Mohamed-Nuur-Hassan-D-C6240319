// NAME: Mohamed Nuur Hassan 
// ID : C6240319

import java.util.Scanner;

class FULL_project {

    static Scanner input = new Scanner(System.in);
    static double balance = 100.0;

    public static void main(String[] args) {

        System.out.print("Dial *100#: ");
        String code = input.nextLine();
        if (code.equals("*100#")) {
            showMenu();
        } else {
            System.out.println("USSD Code Khaldan!");
        }
    }

    public static void showMenu() {

        int choice;

        do {
            System.out.println("\n====== SOMNET ======");
            System.out.println("1. Itus Haragga");
            System.out.println("2. Maaroynta");
            System.out.println("3. PIN-PUK");
            System.out.println("4. Lacag Qaldantay");
            System.out.println("5. Adeegyada Somnet");
            System.out.println("6. VIP Numbers");
            System.out.println("7. Wadamada Bulaal");
            System.out.println("8. Agent");
            System.out.println("9. Ka bax");

            System.out.print("Dooro: ");
            choice = input.nextInt();

            processChoice(choice);

        } while (choice != 9);
    }

    public static void processChoice(int choice) {

        switch (choice) {

            case 1:
                String pin;

                input.nextLine();

                System.out.println("\n--- Itus Haraaga ---");
                System.out.print("Geli PIN-kaaga (4 lambar): ");
                pin = input.nextLine();

                if (!pin.matches("\\d{4}")) {
                    System.out.println("PIN-ku waa inuu ka koobnaadaa 4 lambar oo keliya.");
                    break;
                }

                if (!pin.equals("4546")) {
                    System.out.println("PIN-ka waa khaldan yahay.");
                    break;
                }

                System.out.println("Haraagaagu waa: $" + balance);
                break;

            case 2:
                int mareynta;

                do {
                    System.out.println("\n--- Maaroynta ---");
                    System.out.println("1. Internet Configuration");
                    System.out.println("2. Isdiwaangelin");
                    System.out.println("3. Bedel Luuqada");
                    System.out.println("9. Ka bax");

                    System.out.print("Dooro: ");
                    mareynta = input.nextInt();

                    switch (mareynta) {
                        case 1:
                            System.out.println("Internet Configuration");
                            break;
                        case 2:
                            input.nextLine(); // Nadiifi Enter-ka

                            System.out.println("\n--- Is Diiwaangelin ---");
                            System.out.print("Gali magacaaga seddexan: ");

                            String fullName = input.nextLine();

                            System.out.println("\nWaad ku guuleysatay isdiiwaangelinta.");
                            System.out.println("Magacaaga: " + fullName);
                        case 3:
                            int language;

                            do {
                                System.out.println("\n--- Bedel Luuqada ---");
                                System.out.println("1. Somali");
                                System.out.println("2. English");
                                System.out.println("9. Ka bax");

                                System.out.print("Dooro: ");
                                language = input.nextInt();

                                switch (language) {

                                    case 1:
                                        System.out.println("Luqadda waxaa loo beddelay Somali.");
                                        break;

                                    case 2:
                                        System.out.println("Language changed to English.");
                                        break;

                                    case 9:
                                        System.out.println("Dib ugu laabashada Maaroynta.");
                                        break;

                                    default:
                                        System.out.println("Doorasho khaldan!");
                                }

                            } while (language != 9);
                            break;
                        case 9:
                            System.out.println("Dib ugu laabashada Menu-ga");
                            break;
                        default:
                            System.out.println("Doorasho Khaldan");
                    }

                } while (mareynta != 9);
                break;

            case 3:
                System.out.println("\n--- PIN-PUK ---");
                System.out.print("Gali Telephone Number-ka: ");
                String phone = input.next();
                System.out.println("Number-ka: " + phone);
                break;

            case 4:
                System.out.println("\n--- Lacag Qaldantay ---");
                System.out.print("Gali Number-ka Qaldamay: ");
                String wrong = input.next();
                System.out.println("Waxaad gelisay: " + wrong);
                break;

            case 5:
                int service;

                do {
                    System.out.println("\n--- Adeegyada Somnet ---");
                    System.out.println("1. Adeega GSM-ka");
                    System.out.println("2. Xirmooyinka Somnet");
                    System.out.println("3. Ka bax");

                    System.out.print("Dooro: ");
                    service = input.nextInt();

                    switch (service) {

                        case 1:
                            int gsm;

                            do {
                                System.out.println("\n--- Adeega GSM-ka ---");
                                System.out.println("1. Code-yada");
                                System.out.println("2. Jeeb");
                                System.out.println("3. EVC Plus");
                                System.out.println("4. Merchant");
                                System.out.println("5. Reseller");
                                System.out.println("6. Code-yada Adeegyada");
                                System.out.println("7. Ka bax");

                                System.out.print("Dooro: ");
                                gsm = input.nextInt();

                                switch (gsm) {
                                    case 1:
                                        System.out.println("Waxaad dooratay Code-yada.");
                                        break;

                                    case 2:
                                        int packageChoice;

                                        do {
                                            System.out.println("\n--- Xirmooyinka Somnet ---");
                                            System.out.println("1. Xirmooyinka Qanciye");
                                            System.out.println("2. Xirmooyinka Maqsuud");
                                            System.out.println("3. Xirmooyinka MiFi Plus");
                                            System.out.println("4. Xirmooyinka Bulaal");
                                            System.out.println("5. Ka bax");

                                            System.out.print("Dooro: ");
                                            packageChoice = input.nextInt();

                                            switch (packageChoice) {

                                                case 1:
                                                    System.out.println("Waxaad dooratay Xirmooyinka Qanciye.");
                                                    break;

                                                case 2:
                                                    System.out.println("Waxaad dooratay Xirmooyinka Maqsuud.");
                                                    break;

                                                case 3:
                                                    System.out.println("Waxaad dooratay Xirmooyinka MiFi Plus.");
                                                    break;

                                                case 4:
                                                    System.out.println("Waxaad dooratay Xirmooyinka Bulaal.");
                                                    break;

                                                case 5:
                                                    System.out.println("Dib ugu laabashada Adeegyada Somnet.");
                                                    break;

                                                default:
                                                    System.out.println("Doorasho khaldan!");
                                            }

                                        } while (packageChoice != 5);
                                        break;
                                    case 3:
                                        System.out.println("Waxaad dooratay EVC Plus.");
                                        break;

                                    case 4:
                                        System.out.println("Waxaad dooratay Merchant.");
                                        break;

                                    case 5:
                                        System.out.println("Waxaad dooratay Reseller.");
                                        break;

                                    case 6:
                                        System.out.println("Waxaad dooratay Code-yada Adeegyada.");
                                        break;

                                    case 7:
                                        System.out.println("Dib ugu laabashada Adeegyada Somnet.");
                                        break;

                                    default:
                                        System.out.println("Doorasho khaldan!");
                                }

                            } while (gsm != 7);
                            break;

                        case 2:
                            System.out.println("Waxaad dooratay Xirmooyinka Somnet.");
                            break;

                        case 3:
                            System.out.println("Dib ugu laabashada Menu-ga.");
                            break;

                        default:
                            System.out.println("Doorasho khaldan!");
                    }

                } while (service != 3);
                break;

            case 6:
                int vip;

                do {
                    System.out.println("\n--- VIP Numbers ---");
                    System.out.println("1. Golden VIP Numbers");
                    System.out.println("2. Silver VIP Numbers");
                    System.out.println("3. Ka bax");

                    System.out.print("Dooro: ");
                    vip = input.nextInt();

                    switch (vip) {

                        case 1:
                            System.out.println("\n------ Golden VIP Numbers ------");
                            System.out.println("1- 684000077   $49.50");
                            System.out.println("2- 684111333   $49.50");
                            System.out.println("3- 684111555   $49.50");
                            System.out.println("4- 684111666   $49.50");
                            System.out.println("5- 684111777   $49.50");
                            System.out.println("\n99. Next");
                            break;

                        case 2:
                            System.out.println("\n------ Silver VIP Numbers ------");
                            System.out.println("1- 686001030   $19.50");
                            System.out.println("2- 686001040   $19.50");
                            System.out.println("3- 686001060   $19.50");
                            System.out.println("4- 686001070   $19.50");
                            System.out.println("5- 686001090   $19.50");
                            System.out.println("\n99. Next");
                            break;

                        case 3:
                            System.out.println("Dib ugu laabashada Menu-ga.");
                            break;

                        default:
                            System.out.println("Doorasho khaldan!");
                    }

                } while (vip != 3);
                break;

            case 7:
                System.out.println("\nSMS ayaa laguu soo diray.");
                break;

            case 8:
                input.nextLine(); // Nadiifi Enter-ka

                System.out.println("\n--- Agent ---");

                System.out.print("Gali Number-ka: ");
                String number = input.nextLine();

                System.out.println("Number-ka aad gelisay: " + number);

                System.out.print("Gali Magacaaga Seddexan: ");
                String fullName = input.nextLine();

                System.out.println("\nMa hubtaa inaad magacaan isku diiwaan gelisay?");
                System.out.println("Magaca: " + fullName);

                System.out.println("1. Haa");
                System.out.println("2. Maya");

                System.out.print("Dooro: ");
                int confirm = input.nextInt();

                switch (confirm) {
                    case 1:
                        System.out.println("Waad ku mahadsan tahay. Xogta waa la xaqiijiyay.");
                        break;

                    case 2:
                        System.out.println("Fadlan dib u geli xogta saxda ah.");
                        break;

                    default:
                        System.out.println("Doorasho khaldan!");
                }
                break;

            case 9:
                System.out.println("\n Waku mahad san tahay isticmalka adega Somnet.");
                break;

            default:
                System.out.println("Doorasho Khaldan!");
        }
    }
}