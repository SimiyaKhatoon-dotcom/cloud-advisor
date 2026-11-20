package com.cloudadvisor;
import java.util.*;
public class Advisor{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int iaas=0,paas=0,saas=0;
        System.out.println("1.Manage Servers");
        System.out.println("2.Develop Applications");
        System.out.println("3.Use ready-made software");
        System.out.println("Enter your Choice: ");
        int choice=sc.nextInt();
        switch (choice){
            case 1:
                iaas+=3;
                break;
            case 2:
                paas+=3;
                break;
            case 3:
                saas+=3;
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        System.out.println("Who should manage servers?");
        System.out.println("1. I will manage.");
        System.out.println("2. Cloud will manage");
        int server=sc.nextInt();
        if(server==1){
            iaas+=2;
        }else if(server==2){
            paas+=1;
            saas+=1;
        }else{
            System.out.println("Invalid choice!");
            return;
        }
        System.out.println("Do you need Operating Systems control?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        int control=sc.nextInt();
        if(control==1){
            iaas+=2;
        }else if(control==2){
            paas+=1;
            saas+=1;
        }else{
            System.out.println("Invalid choice!");
            return;
        }
        if(iaas > paas && iaas > saas) {

    System.out.println("\nRecommended: IaaS");
    System.out.println("Infrastructure as a Service");

    System.out.println("\nWhy selected?");
    System.out.println("You need control over servers and OS.");

    System.out.println("\nAdvantages:");
    System.out.println("1. Full infrastructure control");
    System.out.println("2. Flexible resources");
    System.out.println("3. Custom configuration");

    System.out.println("\nExamples: Amazon EC2, IBM Cloud");

}
else if(paas > iaas && paas > saas) {

    System.out.println("\nRecommended: PaaS");
    System.out.println("Platform as a Service");

    System.out.println("\nWhy selected?");
    System.out.println("You want to develop applications");
    System.out.println("without managing servers.");

    System.out.println("\nAdvantages:");
    System.out.println("1. Easy application development");
    System.out.println("2. No server management");
    System.out.println("3. Faster deployment");

    System.out.println("\nExamples: Google App Engine, Heroku");

}
else if(saas > iaas && saas > paas) {

    System.out.println("\nRecommended: SaaS");
    System.out.println("Software as a Service");

    System.out.println("\nWhy selected?");
    System.out.println("You want ready-made software.");

    System.out.println("\nAdvantages:");
    System.out.println("1. Ready-to-use applications");
    System.out.println("2. No installation management");
    System.out.println("3. Automatic software updates");

    System.out.println("\nExamples: Gmail, Google Docs");

}
else {

    System.out.println("\nMultiple models have equal scores.");
    System.out.println("Please review your requirements.");

}

    }
}