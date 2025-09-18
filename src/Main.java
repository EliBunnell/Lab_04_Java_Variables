import jdk.jfr.ValueDescriptor;

public class Main {

    public static void main(String[] args) {
        String name = "Eli";
        int age = 18;
        double salary = 1000000.99;
        String fullName = "Elijah Bunnell";

        int valA = 8423;
        int valB = 18;
        int valC = 17;
        int valD = 19;

        double valADbl = 8423.8523;
        double valBDbl = 18.36;
        double valCDbl = 17.34;
        double valDDbl = 19.40;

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


        System.out.println( "My full name is " + fullName);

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

        sumDbl = valADbl + valBDbl;
        System.out.println("sum of " + valADbl + " and " + valBDbl + " is " + sumDbl);

        productDbl = valCDbl * valDDbl;
        System.out.println("product of " + valCDbl + " and " + valDDbl + " is " + productDbl);

        quotientDbl = valDDbl / valADbl;
        System.out.println("quotient of " + valDDbl + " and " + valADbl + " is " + quotientDbl);

        differenceDbl = valCDbl - valDDbl;
        System.out.println("difference of " + valCDbl + " and " + valDDbl + " is " + differenceDbl);

        modulusDbl = valCDbl * valDDbl;
        System.out.println("modulus of" + valCDbl + " and " + valDDbl + " is " + modulusDbl);


        }


    }
