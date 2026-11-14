

public class LeetCode58 {
    public int lastWordLength(String test) {
        if (test == null || test.isEmpty()) {
            return -1;
        }

        int testlength = 0;
        test = test.trim();

        for (int i=test.length()-1; i >= 0; i--) {
            char c = test.charAt(i);

            if (Character.isLetter(c)) {
                testlength++;
             } else if (!Character.isLetter(c)){
                break;
            }
        }
        return testlength;
    }

    public void main(String[] args) {
        String test = "This is the first string test";
        System.out.println("The first test string: " + test);
        System.out.println("The length of the last word in the string should be 4");
        System.out.println("Evaluated length: " + lastWordLength(test));

        String test2 = "";
        System.out.println("The second test string: " + test2);
        System.out.println("Edge case: string is empty, should return -1");
        System.out.println("Evaluated length: " + lastWordLength(test2));

        String test3 = "This is the third string test edgecase ";
        System.out.println("Edge case: string contains a space at the end, should return 8");
        System.out.println("Evaluated length: " + lastWordLength(test3));
    }
}
