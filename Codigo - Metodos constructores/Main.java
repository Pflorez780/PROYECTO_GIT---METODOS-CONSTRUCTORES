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
           System.out.println("Escriba el nombre de su animal en minusculas.");
           String opcionV = leer();
          if (opcionV == "rinoceronte") {
            System.out.println("numero de patas: " + rinoceronte.numeroPatas + "\n Habitat: " + rinoceronte.habitat + "\n Domestico: " + rinoceronte.domestico); 
          }
          else if (opcionV == "leon") {
            System.out.println("numero de patas: " + leon.numeroPatas + "\n Habitat: " + leon.habitat + "\n Domestico: " + leon.domestico); 
          }
          else if (opcionV == "loro") {
            System.out.println("numero de patas: " + loro.numeroPatas + "\n Habitat: " + loro.habitat + "\n Domestico: " + loro.domestico); 
          }
          else if (opcionV == "zorro") {
            System.out.println("numero de patas: " + zorro.numeroPatas + "\n Habitat: " + zorro.habitat + "\n Domestico: " + zorro.domestico); 
          }
          break;
        case 2:
         System.out.println("Escriba el nombre de su animal.");
          break;
        default:
          break;
        
        }
  }

}