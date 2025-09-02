public class Main {
    public static void main(String[] args) {
        // LSP: código que espera um Rectangle qualquer
        Rectangle r1 = new Rectangle(5, 10);
        System.out.println("Área (retângulo): " + r1.getArea()); // 50 - OK

        // Agora usamos um Square onde se espera Rectangle (substituibilidade)
        Square s1 = new Square(10);
        System.out.println("Área (quadrado): " + s1.getArea());
        // EXPECTATIVA do cliente: 5 * 10 = 50
        // REALIDADE: 10 * 10 = 100  -> viola LSP (comportamento inesperado)

        // ISP: cliente quer apenas imprimir, mas a interface exige scan e fax
        Print impressoraSimples = new BasicPrinter();
        impressoraSimples.print("Contrato 123");

        OfficeAllInOne multifuncional = new OfficeAllInOne();
        multifuncional.print ("Relatorio:");
        multifuncional.scan ("RG");
        multifuncional.fax ("123-1234", "Oi");
    }
}