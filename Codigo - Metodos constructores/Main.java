public class Main {
  public static void main(String[] args) {
    
    Acuatico tiburon = new Acuatico(2, "salada", false);
    Acuatico ballena = new Acuatico(12, "salada", false);
    Acuatico delfin = new Acuatico("salada", false, 1);
    Acuatico tortuga = new Acuatico(true, "dulce y salada", 1);

    terrestre rinoceronte = new terrestre(false, 4, "regiones tropicales");
    terrestre leon = new terrestre(false, 4, "Sabana");
    terrestre zorro = new terrestre(4, true, "Praderas");
    terrestre loro = new terrestre(2, true, "regiones tropicales ");

    System.out.println("seleccione una opcion de animal: \n 1. Terrestres. \n 2. Acuaticos.");
      Scanner leer = new Scanner();
      int opcion = Integer.parseInt(leer());
      switch (opcion) {
        case 1:
          
          break;
        case 2:
         
          break;
  }

}