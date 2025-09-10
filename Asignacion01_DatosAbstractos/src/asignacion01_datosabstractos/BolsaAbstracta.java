package asignacion01_datosabstractos;

public abstract class BolsaAbstracta {
   
    public int tamBolsa;
    public int numObjetos;
    public Integer[] objetos;

    public BolsaAbstracta(int tamBolsa) {
        this.tamBolsa = tamBolsa;
        this.numObjetos = 0;
        this.objetos = new Integer[tamBolsa];
    }

    public abstract int obtenNumObjetos();
    public abstract boolean vacia();
    public abstract void agrega(Integer objeto) throws Exception;
    public abstract Integer remueve() throws Exception;
    public abstract Integer remueve(Integer objeto) throws Exception;
    public abstract void limpia();
    public abstract int cuenta(Integer objeto);
    public abstract boolean contiene(Integer objeto);
    public abstract Integer[] obtenObjetos();
}
