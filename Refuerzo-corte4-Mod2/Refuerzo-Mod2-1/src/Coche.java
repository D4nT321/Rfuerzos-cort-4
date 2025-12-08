public class Coche {
    // Propiedad privadas para el encapsulamiento
    private String marca;
    private int modelo;
    private String color;
    private String numeroPuertas;
    private int cilindraje;
    private double velocidadActual;

    // Constructor para iniciar el objeto Coche
    public Coche(String marca, int modelo, String color, String numeroPuertas, int cilindraje, double velocidadActual) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.cilindraje = cilindraje;
        this.numeroPuertas = numeroPuertas;
        this.velocidadActual = velocidadActual;

    }
     // Metod publico para Geters y Seters para acceder y modificar las propiedades privadas
    public String getMarca() {
        return marca;
    }

    public int getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public String getnumeroPuertas() {
        return numeroPuertas;
    }
   
    public int getCilindraje() {
        return cilindraje;
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }

    // Metodo para modificar la velocidad co la validadcion de los setter

    public void acelerar(double incremento) {
        if (incremento > 0) {
            this.velocidadActual += incremento;
            System.out.println("El coche está acelerado >>> Velocidad actual: "
             + this.velocidadActual + " km/h");
        }   else {
            System.out.println("El incremento debe ser un valor positivo.");
        }
    }
     

}