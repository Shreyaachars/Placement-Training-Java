package mav.batch;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner scan= new Scanner(System.in);
        API api = new API();
        api.createTable();

        System.out.println("---------Welcome to NITTE HOSPITAL----------");
        while(true){
            System.out.println("1. Admit\n2. Record\n3 Update\n4 Discharge\n any to exit");
            int choioce = scan.nextInt();
            
            switch (choioce){
                case 1:  
                    System.out.println("enter the name");
                    String name=scan.next();

                    System.out.println("Gender");
                    String gender=scan.next();

                    System.out.println("Age");
                    int age=scan.nextInt();

                    System.out.println("Height in cm");
                    double height=scan.nextDouble();

                    System.out.println("Weight");
                    double weight=scan.nextDouble();

                    api.insertRecord(name, gender, age, height, weight);

                    break;
                
                case 2:
                    api.findAll();

                    break;

                case 3: 
                    System.out.println("Enter id");
                    int id =scan.nextInt();
                    System.out.println("Enter the weight");
                    weight=scan.nextDouble();
                    api.updateTable(id, weight);

                    break;

                case 4:
                    System.out.println("Enter id");
                    id =scan.nextInt();
                    api.deleteById(id);

                    break;

                default: return;

            }
        }





    //     int id=scan.nextInt();
    //     api.deleteById(id);
    //     api.findAll();

    //   //insert new patients
    //    System.out.println("enter the name");
    //    String name=scan.nextLine();

    //    System.out.println("Gender");
    //    String gender=scan.next();

    //    System.out.println("Age");
    //    int age=scan.nextInt();

    //    System.out.println("Height in cm");
    //    double height=scan.nextDouble();

    //    System.out.println("Weight");
    //    double weight=scan.nextDouble();

    //    api.insertRecord(name, gender, age, height, weight);


    } 
}
