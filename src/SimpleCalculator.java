public class SimpleCalculator {
//    1. variables
    private static int totalCalculations = 0;

    protected double lastResult = 0;

    public String calculator_name="My Calculator";

//    2.Methods

    public double add(double a, double b){ // int add (int a, int b){
        double sum = a + b; // int sum = a + b;
        totalCalculations++;
        lastResult = sum;
        System.out.println(a + " + " + b + " = " +sum + "\n");
        return sum;
    }
    protected double subtract(double a, double b){ //int subtract(int a, int b){
        double difference = a - b; // int difference = a - b;
        totalCalculations++;
        lastResult = difference;
        System.out.println(a + " - " + b + " = " +difference + "\n");
        return difference;
    }

    //    Multiplication and division
    public double multiply(double a, double b){
        double result= a * b;
        lastResult = result;
        totalCalculations++;
        System.out.println(a + " * " + b + " = " +result + "\n");
        return result;
    }
    public double divide(double a, double b){
        if (b==0){
            System.out.println("You are trying to divide" + a +"over zero, division is not possible by zero \n");
            return 0.0;
        }
        double divResult= a / b ;
        totalCalculations++;
        lastResult = divResult;
        System.out.println(a + " / " + b + " = " +divResult + "\n");
        return divResult;
    }




    private void resetCalculator(){
        lastResult = 0.0;
        System.out.println(calculator_name +" has been reset.  \n" );
    }
    public void monthlyReset(){
        resetCalculator();
    }
    static void showTotalCalculations(){
        System.out.println("The total number of calculations: "+ totalCalculations + "\n");
    }
    public void showLastResult(){
        double lastResult =50.99;
        System.out.println("The last Local result= "+ lastResult + "\n");

        System.out.println("The last result done by the calculator= "+ this.lastResult +"\n");

    }


// Main Method
    public static void main(String[] args) {
        SimpleCalculator calculator= new SimpleCalculator();
        System.out.println("\n ---"+calculator.calculator_name+"--- \n");
        calculator.add(5.8,11.6);
        calculator.subtract(20.6, 50.4);
        calculator.multiply(5.5, 2.0);
        calculator.divide(15.0, 0);
        calculator.divide(10.0, 5);

        showTotalCalculations();

        calculator.showLastResult();

        calculator.monthlyReset();

        calculator.showLastResult();


    }
}

/* Output

 ---My Calculator---

5.8 + 11.6 = 17.4

20.6 - 50.4 = -29.799999999999997

5.5 * 2.0 = 11.0

You are trying to divide15.0over zero, division is not possible by zero

10.0 / 5.0 = 2.0

The total number of calculations: 4

The last Local result= 50.99

The last result done by the calculator= 2.0

My Calculator has been reset.

The last Local result= 50.99

The last result done by the calculator= 0.0


 */
