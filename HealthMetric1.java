//pojo  entity class   model class   buisness class
/*
class Patient{

    private String name;
    private int age;
    private String gender;
    private double weight, height, bmi;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double getBmi() {
        return bmi;
    }
    public void setBmi(double bmi) {
        this.bmi = bmi;
    }

    
}


public class HealthMetric1 {
    public static void calculate(int age, double bmi){
        System.out.println("Body Age");
        if(bmi<18.5)
            System.out.println(age+2);
        else if(bmi>25)
            System.out.println(age+5);
        else
             System.out.println(age);
    }

    public static void calculate(double bmi,int age, String gender){
        System.out.println("Fat rate");
        if(gender.equals("male"))
            System.out.println((1.20*bmi)+(0.23*age)-16.2);
        else
            System.out.println((1.20*bmi)+(0.23*age)-5.44);
    }

    public static void calculate(Patient object){
        System.out.println(object.getName()+ "BMI");
        object.setHeight(object.getHeight()/100);
        object.setBmi(object.getWeight()/(object.getHeight()*object.getHeight()));

        System.out.println(object.getBmi());
        calculate(object.getAge(), object.getBmi());
        calculate(object.getBmi(), object.getAge(), object.getGender());
    }

        public static void main(String args[]){
            Patient patient1= new Patient();
            patient1.setName("Shreya Acharya");
            patient1.setAge(21);
            patient1.setGender("female");
            patient1.setWeight(43);
            patient1.setHeight(158);


            calculate(patient1);
            


    } 
}


*/