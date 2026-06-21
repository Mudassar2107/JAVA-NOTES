// An example to show that interfaces can 
// have methods from JDK 1.8 onwards 
interface I2 
{ 
    final int a = 5; 
    static void display() 
    { 
        System.out.println("Hi There"); 
    } 
} 
  
// A class that implements the interface. 
class TC3 implements I2 
{ 
    // Driver Code 
    public static void main (String[] args) 
    { 
        I2.display(); 
    } 
} 