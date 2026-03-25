public class Main {
    public static void main(String[] args) {

        Bebida bebida1 = new Cafe();
        bebida1 = new LeiteExtraDecorator(bebida1);

        System.out.println("=========================================");

        System.out.println("Primeiro pedido:");
        System.out.println("Bebida: " + bebida1.getDescricao());
        System.out.println("Preço: R$ " + bebida1.getPreco());

        System.out.println("=========================================");

        Bebida bebida2 = new Capuccino();
        bebida2 = new ChantillyDecorator(bebida2);
        bebida2 = new CanelaDecorator(bebida2);

        System.out.println("Segundo pedido:");
        System.out.println("Bebida: " + bebida2.getDescricao());
        System.out.println("Preço: R$ " + bebida2.getPreco());

        System.out.println("=========================================");

        Bebida bebida3 = new ChocolateQuente();
        bebida3 = new LeiteExtraDecorator(bebida3);
        bebida3 = new ChantillyDecorator(bebida3);
        bebida3 = new CaldaChocolateDecorator(bebida3);

        System.out.println("Terceiro pedido:");
        System.out.println("Bebida: " + bebida3.getDescricao());
        System.out.println("Preço: R$ " + bebida3.getPreco());

        System.out.println("=========================================");

        Bebida bebida4 = new Capuccino();
        bebida4 = new LeiteExtraDecorator(bebida4);
        bebida4 = new CaldaChocolateDecorator(bebida4);
        System.out.println("Quarto pedido:");
        System.out.println("Bebida: " + bebida4.getDescricao());
        System.out.println("Preço: " + bebida4.getPreco());


    }
}