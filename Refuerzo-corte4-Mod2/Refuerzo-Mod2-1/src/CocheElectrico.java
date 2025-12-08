// Tenemos una clase que se llama Coche  (superclase)

public class CocheElectrico extends Coche {
    private int capacidadBateria;
    
    public CocheElectrico(String marca, int modelo, String color, String numeroPuertas,
            double velocidadActual, int cilindraje, int capacidadBateria) {
        super(marca, modelo, color, numeroPuertas, cilindraje, velocidadActual);
    }

    public void cargarBateria() {
        System.out.println("Cargando la batería de: " + this.getMarca() + " " + this.getModelo());

    }
    
    // Vamos a sobre escribir un metodo
    // Vamos a sobre escribir un metodo del padre
    // La palabra @Override nos indica que estamos sobreescribiendo un metodo
    @Override
    public void acelerar(double incremento) {
        super.acelerar(incremento);  // Oiga voy a llamar al metodo de la clase padre osea superclase
        System.out.println("El coche eléctrico usa energia de la bateria.");
    }
}
