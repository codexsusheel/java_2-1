public class Main{
    public static void main(String[] args){
        System.out.println("Welcome "+args[0]);
    }
}
// javac Main.java -> Compiles
// java Main Susheel -> executes and takes args[0] as "Susheel"
// if nothing is provided after including args[0] then it raises
// ArrayIndexOutOfBounds Exception
