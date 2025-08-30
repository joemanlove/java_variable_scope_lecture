public class Main {
    // This is a class variable
    // Note, true global variables don't exist in Java
    // If you've used Processing, the global variables there are class variables for the Processing Java class.
    static int testNumber = 0;

    public static void main(String[] args) {
        System.out.println("Scope");

        // This is a variable local to main
        int testNumber = 1;
        System.out.printf("In main, testNumber is %d.%n", testNumber);

        // Since testMethod is not in main, we expect it to access the class variable instead of the one in main
        testMethod();

        // testMethod with local uses its own local version of testNumber
        testMethodWithLocal();

        // testMethodWithParameter will also be altering its own local testNumber
        testMethodWithParameter(3);

        // confirming that none of these shenanigans have altered the value of testNumber in main
        System.out.printf("Before making any changes in main testNumber is %d.%n", testNumber);

        // testMethodWithChange will be altering the class variable testNumber
        testMethodWithChange();

        // testMethodWithLocalChange will be altering its own local testNumber again
        // this change will NOT compound on the previous change because the local variable is reinitialized at the start
        testMethodWithLocalChange();

        // testMethodWithLocalChange will be altering its own local testNumber again
        // this change will NOT compound on the previous change because the local variable is reinitialized
        testMethodWithParameterWithChange(3);

        // after all of this, the variable local to main has never changed.
        System.out.printf("After all changes in main testNumber is %d.%n", testNumber);
    }

    public static void testMethod(){
        // because there's no declaration of testNumber in this method, it will use the class variable
        // this is a type of 'getter' method (getters get the value of a class variable and return it)
        System.out.printf("In testMethod, testNumber is %d.%n", testNumber);
    }

    public static void testMethodWithLocal(){
        // declare and initialize a local variable testNumber
        int testNumber = 2;
        System.out.printf("In testMethodWithLocal, testNumber is %d.%n", testNumber);
    }

    public static void testMethodWithParameter(int testNumber){
        // variable declaration is done with '(int testNumber)' and initialization is done when the method is called.
        System.out.printf("In testMethodWithParameter, testNumber is %d.%n", testNumber);
    }

    public static void testMethodWithChange(){
        // this will reference the class variable testNumber because there's no local version
        // this is somewhat similar to a 'setter' method (setters modify or set the value of a class variable)
        System.out.printf("In testMethodWithChange before change, testNumber is %d.%n", testNumber);
        testNumber += 10;
        System.out.printf("In testMethodWithChange after change, testNumber is %d.%n", testNumber);
    }

    public static void testMethodWithLocalChange(){
        // uses the local version declared and initialized below
        int testNumber = 2;
        System.out.printf("In testMethodWithLocalChange before change, testNumber is %d.%n", testNumber);
        testNumber += 10;
        System.out.printf("In testMethodWithLocalChange after change, testNumber is %d.%n", testNumber);
    }

    public static void testMethodWithParameterWithChange(int testNumber){
        // uses the local variable declared by '(int testNumber)' and initialized on the method call
        System.out.printf("In testMethodWithParameterWithChange before change, testNumber is %d.%n", testNumber);
        testNumber += 10;
        System.out.printf("In testMethodWithParameterWithChange after change, testNumber is %d.%n", testNumber);
    }
}