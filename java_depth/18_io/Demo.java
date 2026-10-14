
public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        System.err.println("err");

        int age = 9;

        if(age < 0) {
            System.err.println("Age cannot be negative");
        } else {
            System.out.println("Age is " + age);
        }

    }
}

// Java I/O --> Stream based (Console, file, memory, network, database, etc.)

// System class --> PrintStream out
// PrintStream --> println()

// err --> error
// out --> output 

// 
// 1. System.out --> OutStream
// 2. System.err --> OutStream
// 3. System.in --> InputStream


// 1. InputStream (abstract)
/*
  1. File Inut Stream
  2. ByteArrayInput Stream
  3. BufferedInputStream
  4. DataInputStream
*/

// 2. OutputStream (abstract)
/*
  1. FileInputStream
  2. ByteArrayOutput Stream
  3. BufferedOutputStream
  4. PrintStream (OutStream)
 */

// Reader 
/*
1. BufferedReader
2. InputStreamReader
3. FileReader
*/

/*
1. BufferedReader
 - Read chunk of characters from OS Buffer
 - Store it in the memory
 - Give them to program when required
*/