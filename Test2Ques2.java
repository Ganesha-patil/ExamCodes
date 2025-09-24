public class Test2Ques2 {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 0; i < rows; i++) {
            // First print spaces
            for (int j = 0; j < rows - i - 1; j++) {
                System.out.print("  "); // two spaces for alignment
            }

       
            for (int j = i; j > 0; j--) {
                System.out.print(Math.abs(j) + " ");
            }
	   for (int j = 0; j <= i; j++) {
                System.out.print(Math.abs(j) + " ");
            }


            System.out.println(); // move to next line
        }
    }
}