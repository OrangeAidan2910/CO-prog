public class Optional {
    public static void main(String[] args) {
        System.out.println ("Minutes:" + 1678/60 +" "+ "Seconds:" + 1678%60);
        double M = 2;
        double B = 4;
        System.out.println("Y intercept:" + B +" "+ "X intercept" + -B/M);
        double a = 1;
        double b = 3;
        double c = 1;
        double zero = (-b - Math.sqrt(b*b - 4*a*c)) / (2*a);
        double Zero = (-b + Math.sqrt(b*b - 4*a*c)) / (2*a);
        System.out.println("First Zero" + zero + " " + "Second Zero" + Zero);
    }
    
}
