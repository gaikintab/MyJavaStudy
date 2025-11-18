public class Main2 {
    public static void main(String[] args) {

        int income = 120;   // доходы
        int spending = 95;  // расходы

        String divider = "-----------------";
        System.out.println(divider);
        System.out.println("При доходах " + income + " руб. и расходах " + spending + " руб.");
        System.out.println("Итого: " + (income - spending) + " руб.");
        System.out.println(divider);

    }
}