class NOV_29TH{
    void main(){
        String name="Pradan R";
        System.out.println(name.substring(2,5));
        System.out.println(name.length());
        System.out.println();

        // string concatenation
        String greeting = "Hello, " + name;
        String welcome = "Welcome, ".concat(name);

        System.out.println(greeting);
        System.out.println(welcome);

        System.out.println(name.equals(welcome));
    }
}