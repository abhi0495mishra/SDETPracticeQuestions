
class ReverseString {

    public static void main(String[] args)
    {

        String s = "I am going to start my coding journey";

        String sR = new StringBuilder(s).reverse().toString();
        System.out.println(sR);
    }
}