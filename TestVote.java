public class TestVote {
    public static void main(String[] args) {
        int edad = Integer.parseInt(args[0]);
        boolean ciudadano = Boolean.parseBoolean(args[1]);

        assert ciudadano && edad >= 18 : "No puede votar";
        System.out.println("Puede votar!");
    }
}
