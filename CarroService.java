import java.util.List;
public class CarroService <T extends Carro>{
    private List<T> carros;

    public CarroService(List<T> carros){
        this.carros=carros;
    }
    public void listarCarros(){
        for(int i = 0; i < carros.size(); i++){
            System.out.print((i+1)+" - "+carros.get(i).getModelo()+"\n");

        }
    }
    public T escolherCarro(int index){
        if(index<0||index>=carros.size()){
            return null;
        }
        return carros.get(index);
    }
    public void mostrarDetalhes(T carro){
        System.out.println("\n\n---Especificações---\n");
        System.out.println("Modelo: "+carro.getModelo());
        System.out.println("Potência: "+carro.getPotencia());
        System.out.println("Combustível: "+carro.getCombustivel());
        System.out.println("Roda: "+carro.getTamanhoRoda());
    }
}
