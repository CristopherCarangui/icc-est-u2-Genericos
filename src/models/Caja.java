package models;

public class Caja <T> {
    private T t;

    public T getT() {
        return t;
    }
    public void setT(T t) {
        this.t = t;
    }
    public Caja() {
    }

    public boolean estadoValido(){
        return this.t == null;
    }
    @Override
    public String toString() {
        String resultado =  ""+ t;
        return resultado ;
    }
    

    
    
}
