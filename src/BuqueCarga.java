public class BuqueCarga extends Transporte {
    private int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("Buque " + getIdTransporte() + " listo para descarga en puerto.");
    }

    public void mostrarDatos() {
        System.out.println("ID: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de carga: " + getCapacidadCarga());
        System.out.println("Contenedores: " + cantidadContenedores);
        double costoViaje = cantidadContenedores * 100; // ejemplo: 100 USD por contenedor
        System.out.println("Costo de viaje: USD " + costoViaje);
    }
}

