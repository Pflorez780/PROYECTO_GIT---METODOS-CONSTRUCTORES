public class Acuatico extends Animal {
    int tamano;
    String tipoAgua;
    boolean todoTerreno;
    
    public Acuatico(int tamano, String tipoAgua, boolean todoTerreno) {
        this.tamano = tamano;
        this.tipoAgua = tipoAgua;
        this.todoTerreno = todoTerreno;
    }
    public Acuatico(int tamano, boolean todoTerreno, String tipoAgua){
        this.tamano = tamano;
        this.todoTerreno = todoTerreno;
        this.tipoAgua = tipoAgua;
    }
    public Acuatico(String tipoAgua, int tamano, boolean todoTerreno){
        this.tipoAgua = tipoAgua;
        this.tamano = tamano;
        this.todoTerreno = todoTerreno;
    }
    public Acuatico(String tipoAgua, boolean todoTerreno, int tamano){
        this.tipoAgua = tipoAgua;
        this.todoTerreno = todoTerreno;
        this.tamano = tamano;
    }
    public Acuatico(boolean todoTerreno, String tipoAgua, int tamano){
        this.todoTerreno = todoTerreno;
        this.tipoAgua = tipoAgua;
        this.tamano = tamano;
    }
   
}
