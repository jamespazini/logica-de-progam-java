//public class operadoresa_ternarios {
//    public static void main(String[] args) {
//
//        boolean temDinheiro = true;
//        boolean temCartao = false;
//
//        if (temDinheiro || temCartao) {
//            System.out.println("pede um ifood");
//        } else {
//            System.out.println("nao pede nada");
//        }
//
//    }
//}
public class operadoresa_ternarios {
    public static void main(String[] args) {

        boolean temDinheiro = true;
        boolean temCartao = false;

        String resultado = (temDinheiro || temCartao)
                ? "pede um ifood"
                : "nao pede nada";

        System.out.println(resultado);

    }
}