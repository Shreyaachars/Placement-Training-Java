import java.util.Scanner;

public class DemoLogs {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //Logger logger = Logger.getLogger(DemoLogs.class.getName());
        String [] recruiters ={"Google","delithe","accenture","zoho"};
        int day=0;
        System.out.println("Enter the day to get name of the company ");
        day=scan.nextInt();
        day--;

        //KYC kyc = KYC.getkyc();
        //kyc.name="shreya"; kyc.contact=8904682641L;
    }
}
//SINGLETON
    class KYC{
        String name;
        long contact;
        private static KYC kyc = new KYC();
        public static KYC getkyc(){
            return kyc;
        }
        private KYC(){}
    
}
