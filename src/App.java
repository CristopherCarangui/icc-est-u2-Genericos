import models.*;
public class App {
    public static void main(String[] args) throws Exception {
        Caja<String > cajaString = new Caja<>();
        Caja<Integer > cajaNumeral = new Caja<>();
        Caja<Double> cajaDecimal = new Caja<>();
        cajaString.setT("Cristopher");
        cajaNumeral.setT(20);
        cajaDecimal.setT(14.93457);

        System.out.println("===Practica de clases genericas ==");
        System.out.println("--- Uso de Caja<T> ---");
        System.out.println("Caja de Texto: " + cajaString);
        System.out.println("Caja de Entero:" + cajaNumeral);
        System.out.println("Caja de Decimal: " + cajaDecimal);
        System.out.println("¿La caja de texto esta vacia ?: ");
        if(cajaString.equals(null)){
            System.out.println(cajaString.estadoValido());
            
        }else{
            System.out.println(cajaString.estadoValido());
        }
        System.out.println("--- Uso de Par<K, V> ---");
        Par<Integer,String> cajParI = new Par<>();
        Par<String,Integer> cajParVa = new Par<>();
        Par<String,Double> cajParPro = new Par<>();
        cajParI.setK(1);
        cajParI.setV("Cristopher Carangui");
        cajParVa.setK("Edad");
        cajParVa.setV(19);
        cajParPro.setK("Promedio");
        cajParPro.setV(8.75);
        System.out.println(cajParI);
        System.out.println(cajParVa);
        System.out.println(cajParPro);
        
        

    }
}
