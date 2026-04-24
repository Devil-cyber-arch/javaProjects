import java.util.Scanner;
public class Accounts extends person {
    Scanner sc = new Scanner(System.in);
    int Lib_actNo;
    double Balance;
    boolean isSubscriptionValid = false;
    Accounts( String name,int age,String phn_no,int Lib_actNo,double balance){
        super(name,age,phn_no);
        this.Lib_actNo = Lib_actNo;
        this.Balance = balance;
    }

    void show() {
        super.show();
        System.out.println("Account no.: "+Lib_actNo+"\n"+"Balance: "+Balance);
        System.out.println();
    }
    void stu_acc(int lib_actNo){
        if (lib_actNo == Lib_actNo ) {
            int dep, depo;
            if (Balance >= 200) {
                System.out.println("________________________");
                System.out.println("WELCOME TO SUBSCRIPTION!");
                System.out.println("------------------------");
                System.out.println();
                System.out.println("Account holder name: "+this.name);

                int purp, retrn;

                do {
                    System.out.println("*************************");
                    System.out.println("1.Renew Subscription");
                    System.out.println("2.pay fine");
                    System.out.println("3.Check balance");
                    System.out.println("4.Deposit");
                    System.out.println("5.Exit");
                    System.out.print("Enter your purpose: ");
                    purp = sc.nextInt();
                    switch (purp) {
                        case 1 -> {
                            String temp;
                            System.out.println();
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            System.out.println("   $199/month for subscription  ");
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            System.out.print("Do you want to proceed?(Y/N) :");
                            temp = sc.next().toUpperCase();
                            if (temp.equals("Y")) {
                                System.out.println("Thank__🙏🏻__You");
                                Balance -= 199;
                                isSubscriptionValid = true;
                            } else {
                                System.out.println("__poor|😒|bitch__🫵🏻");
                            }
                        }
                        case 2 -> {
                            System.out.println();
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            System.out.print("How many books you didn't return? :");
                            retrn = sc.nextInt();
                            System.out.println("Fine you are paying is $" + retrn * 100);
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            Balance -= retrn * 100;
                        }
                        case 3 -> {
                            Balance -= 1;
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
                            System.out.println("Your balance is "+Balance);
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
                        }
                        case 4 -> {
                            double temp;
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            System.out.print("Enter the amount you want to deposit: $");
                            temp = sc.nextDouble();
                            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                            Balance += temp;
                        }
                        case 5 -> {
                            System.out.println();
                            System.out.println("Thank__🙏🏻__you");
                            System.out.println();
                        }
                        default -> {
                            System.out.println("🫡🫡🫡🫡🫡🫡🫡🫡");
                            System.out.println("Enter valid key (1-5)");
                            System.out.println("🫡🫡🫡🫡🫡🫡🫡🫡");
                        }
                    }
                    System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");
                    System.out.println();
                } while (purp != 5);
            } else {
                System.out.println("____________________________________________________________________");
                System.out.println("your must have at least $200 balance in your Library account🤑");
                System.out.print("Press 4 to deposit money into your account: " + "\n" + "press 5 to exit: ");
                dep = sc.nextInt();
                System.out.println();
                if (dep == 4) {
                    int temp = 3;
                    do {
                        System.out.println("*****************************************");
                        System.out.println("press 0 to exit: ");
                        System.out.print("Enter the amount you want to deposit💸: ");
                        depo = sc.nextInt();

                        if (depo > 0) {
                             Balance += depo;
                            System.out.println("Thank__🙏🏻__you");
                        } else {
                            System.out.println("Enter the valid money 🫵🏻");
                            temp--;
                            System.out.println("Tries left " + temp);
                            System.out.print("Press " + temp + " to deposit money into your account: " + "\n" + "press 0 to exit: ");
                            temp = sc.nextInt();
                        }
                    } while (temp > 0);

                } else {
                    System.out.println("Thanks___🦶🏻");
                }
                System.out.println();
            }
        }
        else {
            System.out.println("You entered the wrong Account no.!💀");
            System.out.println("Your Library account number is: "+Lib_actNo);
        }
        System.out.println( "Your current balance is: "+Balance);
    }

    void stf_acc(int lib_actNo){
        if(lib_actNo == Lib_actNo)
        {
            System.out.println("_________________________");
            System.out.println("WELCOME TO STAFF SECTION!");
            System.out.println("-------------------------");
            System.out.println();
            System.out.println("Account holder name: "+this.name);

            int purp, retrn;
            do {
                System.out.println("*************************");
                System.out.println("1.Check Salary");
                System.out.println("2.pay fine");
                System.out.println("3.Check balance");
                System.out.println("4.Deposit");
                System.out.println("5.Exit");
                System.out.print("Enter your purpose: ");
                purp = sc.nextInt();
                switch (purp){
                    case 1 -> {
                        String temp;
                        System.out.println();
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.println(" Checking salary will cost $5 ");
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.print("Do you want to proceed?(Y/N) :");
                        temp = sc.next().toUpperCase();
                        if (temp.equals("Y")) {
                            System.out.println("""
                                    ^^^^^^^^^^^^^^^^^^^^^^^^^^^
                                    Admin:       $50000.0/month
                                    Supervisor:  $30000.0/month
                                    Attender:    $10000.0/month
                                    Cleaner:     $6000.00/month
                                    ___________________________
                                    """);
                            Balance -= 5;
                            System.out.println("Thank__🙏🏻__You");
                        } else {
                            System.out.println("__poor|😒|bitch__🫵🏻");
                        }
                    }
                    case 2 -> {
                        System.out.println();
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.print("How many books you didn't return? :");
                        retrn = sc.nextInt();
                        System.out.println("Fine you are paying is $" + retrn * 100);
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        Balance -= retrn * 100;
                    }
                    case 3 -> {
                        Balance -= 1;
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.println(Balance);
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
                    }
                    case 4 -> {
                        double temp;
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        System.out.print("Enter the amount you want to deposit: $");
                        temp = sc.nextDouble();
                        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
                        Balance += temp;
                    }
                    case 5 -> {
                        System.out.println();
                        System.out.println("Thank__🙏🏻__you");
                        System.out.println();
                    }
                    default -> {
                        System.out.println("🫡🫡🫡🫡🫡🫡🫡🫡🫡🫡");
                        System.out.println("Enter valid key (1-5)");
                        System.out.println("🫡🫡🫡🫡🫡🫡🫡🫡🫡🫡");
                    }
                }
                System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");
                System.out.println();
            }while (purp!=5);
        }

    }

}
