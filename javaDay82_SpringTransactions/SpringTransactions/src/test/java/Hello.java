public class Hello {

    /*static void Display(String[] names){
        for(String name:names)
            System.out.println(name);
    }*/
    // when we useString...  we dont have to pass through array we can call through method directly
    static void Display(String... names){
        for(String name:names)
            System.out.println(name);
    }
    public static void main(String[] args) {
        /*String values[] = {"venkat", "Mourya", "kanna", "Achuth"};
        Display(values);*/
        Display("venkat", "Mourya", "kanna", "Achuth");

    }
}
