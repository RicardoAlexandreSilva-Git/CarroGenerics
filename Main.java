import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        List<Carro> lista = Arrays.asList(
                new Corolla(),new Mustang(),new BMW(),new Civic(),new Tesla()
        );
        CarroService<Carro> service = new CarroService<>(lista);

        Boolean rodando = true;

        while(rodando){
            System.out.println("\nEscolha um carro");
            service.listarCarros();
            int escolha = s.nextInt()-1;
            Carro carro = service.escolherCarro(escolha);
            if(carro==null){
                System.out.println("Opção inválida!");
                continue;
            }
            service.mostrarDetalhes(carro);
            System.out.println("\n1 - Escolher este carro.");
            System.out.println("2 - Voltar ao menu.");

            int opcaoFinal = s.nextInt();

            if(opcaoFinal==1){
                System.out.println("\nVocê escolheu o "+carro.getModelo());
                rodando = false;
            }
        }
        System.out.println("\n\nPrograma encerrado.");
    }
}
