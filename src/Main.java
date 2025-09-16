import jdk.jfr.ValueDescriptor;

public class Main {

    public static void main(String[] args) {
        String name = "Eli";
        int age = 18;
        double salary = 1000000.99;

        int valA = 8423;
        int valB = 18;
        int valC = 17;
        int valD = 19;

        double valADbl = 8423.8523;
        double valBDbl = 18.36;
        double valCDbl = 17.34;
        double valDDbl = 19.;

        int sum = 0;
        int product = 0;
        int quotient = 0;
        int difference = 0;
        int modulus = 0;

        double sumDbl = 0.0;
        double productDbl = 0.0;
        double quotientDbl = 0.0;
        double differenceDbl = 0.0;
        double modulusDbl = 0.0;


        sum = valA + valB;
        System.out.println("sum of " + valA + " and " + valB + " is " + sum);

        product = valC * valD;
        System.out.println("product of " + valC + " and " + valD + " is " + product);

        quotient = valD / valA;
        System.out.println("quotient of " + valD + " and " + valA + " is " + quotient);

        modulus = valD % valA;
        System.out.println("modulus of " + valD + " and " + valA + " is " + modulus);

        difference = valA - valB;
        System.out.println("difference of " + valA + " and " + valB + " is " + difference);
    }


    }
