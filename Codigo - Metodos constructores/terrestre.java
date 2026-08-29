public class terrestre extends Animal{
    int numeroPatas;
    String habitat;
    Boolean domestico;
    public terrestre(int numeroPatas, String habitat, Boolean domestico) {
        this.numeroPatas = numeroPatas;
        this.habitat = habitat;
        this.domestico = domestico;
    }
    public terrestre(int numeroPatas, Boolean domestico, String habitad){
        this.numeroPatas = numeroPatas;
        this.domestico = domestico;
        this.habitat = habitad;
    }
    public terrestre(Boolean domestico, String habitad, int numeroPatas){
        this.domestico = domestico;
        this.habitat = habitad;
        this.numeroPatas = numeroPatas;
    }
    public terrestre(Boolean domestico, int numeroPatas, String habitad){
        this.domestico = domestico;
        this.numeroPatas = numeroPatas;
        this.habitat = habitad;
    }
    public terrestre(String habitad, Boolean domestico, int numeroPatas){
        this.habitat = habitad;
        this.domestico = domestico;
        this.numeroPatas = numeroPatas;
    }
    public terrestre(String habitad, int numeroPatas, Boolean domestico){
        this.habitat = habitad;
        this.numeroPatas = numeroPatas;
        this.domestico = domestico;
    }
    public terrestre(int numeroPatas, String habitad){
        this.numeroPatas = numeroPatas;
        this.habitat = habitad;
    }
    public terrestre(String habitad, int numeroPatas){
        this.habitat = habitad;
        this.numeroPatas = numeroPatas;
    }
    public terrestre(int numeroPatas, Boolean domestico){
        this.numeroPatas = numeroPatas;
        this.domestico = domestico;
    }
    public terrestre(Boolean domestico, int numeroPatas){
        this.domestico = domestico;
        this.numeroPatas = numeroPatas;
    }
    public terrestre(String habitad, Boolean domestico){
        this.habitat = habitad;
        this.domestico = domestico;
    }
    public terrestre(Boolean domestico, String habitad){
        this.domestico = domestico;
        this.habitat = habitad;
    }
    public terrestre(int numeroPatas){
        this.numeroPatas = numeroPatas;
    }
    public terrestre(String habitad){
        this.habitat = habitad;
    }
    public terrestre(Boolean domestico){
        this.domestico = domestico;
    }
   
}
