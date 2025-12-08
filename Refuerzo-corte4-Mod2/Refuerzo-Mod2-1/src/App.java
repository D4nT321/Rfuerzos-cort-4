public class App {
    public static void main(String[] args) throws Exception {
        
        // Creando un objeto de la clase Coche
       // Coche miCoche = new Coche("Toyota", 2020, "Rojo", "4", 1800, 0.0);
        //miCoche.acelerar(50);

        // Acceder a las propiedades del coche usando los getters
       // System.out.println("Mi coche es un: " + miCoche.getMarca() + "  " + miCoche.getModelo() + " "
      //    + miCoche.getColor() + " " + miCoche.getnumeroPuertas() + " " + miCoche.getCilindraje());

          // Vamos a utilizar el metodo SETTER para cambiar o modificar la velocidad osea el
          //  comportamiento 
        //  miCoche.acelerar(50);

          
        CocheElectrico miTesla = new CocheElectrico("Tesla", 2021, "Azul",
         "4", 1500, 200, 100);

        // Los metodos de la clase padre Coche, Usamos los metods de la clase padre Coche
          System.out.println("Mi coche eléctrico es un: " + miTesla.getMarca() + "  " + miTesla.getModelo() + " "
          + miTesla.getColor() + " " + miTesla.getnumeroPuertas() + " " + miTesla.getCilindraje());
           
          // Metodo de la clase padre Coche que esta sobreescrito 
          // @Override en la clase hija CocheElectrico
          miTesla.acelerar(60);  // Usando el método heredado para acelerar
        
        // Metodo de la clase hija CocheElectrico
            miTesla.cargarBateria();
    }
}
