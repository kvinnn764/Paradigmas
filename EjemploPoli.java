class Vehiculo {
    protected String modelo;
    protected int anio;
    protected double velocidad;

    public Vehiculo(String modelo, int anio) {
        this.modelo = modelo;
        this.anio = anio;
        this.velocidad = 0.0;
    }

    public void acelerar() {
        this.velocidad += 10.0;
        System.out.println(modelo + " acelero. Velocidad actual: " + velocidad + " km/h");
    }

    public void frenar() {
        this.velocidad = Math.max(0.0, this.velocidad - 10.0);
        System.out.println(modelo + " freno. Velocidad actual: " + velocidad + " km/h");
    }

    public String obtenerModelo() {
        return modelo;
    }

    public void mostrarDetalles() {
        System.out.println("Modelo: " + modelo + " | Anio: " + anio + " | Velocidad: " + velocidad + " km/h");
    }
}

// ==========================================
// SUBCLASE NIVEL 1: Auto
// ==========================================
class Auto extends Vehiculo {
    private int puertas;

    public Auto(String modelo, int anio, int puertas) {
        super(modelo, anio);
        this.puertas = puertas;
    }

    public int obtenerPuertas() {
        return puertas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Auto -> Modelo: " + modelo + " | Anio: " + anio + " | Puertas: " + puertas + " | Velocidad: " + velocidad + " km/h");
    }
}

// ==========================================
// SUBCLASE NIVEL 2: AutoDeportivo
// ==========================================
class AutoDeportivo extends Auto {
    private double velocidadMaxima;

    public AutoDeportivo(String modelo, int anio, int puertas, double velocidadMaxima) {
        super(modelo, anio, puertas);
        this.velocidadMaxima = velocidadMaxima;
    }

    public void turbo() {
        this.velocidad += 50.0;
        System.out.println("!TURBO ACTIVADO en " + modelo + "! Nueva velocidad: " + velocidad + " km/h");
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Auto Deportivo -> Modelo: " + modelo + " | Anio: " + anio + " | Puertas: " + obtenerPuertas() + " | Vel. Max: " + velocidadMaxima + " km/h | Velocidad Actual: " + velocidad + " km/h");
    }
}

// ==========================================
// SUBCLASE NIVEL 1: Moto
// ==========================================
class Moto extends Vehiculo {
    private boolean tieneSidecar;

    public Moto(String modelo, int anio) {
        super(modelo, anio);
        this.tieneSidecar = false;
    }

    public void agregarSidecar() {
        this.tieneSidecar = true;
        System.out.println("Sidecar agregado a la moto " + modelo);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Moto -> Modelo: " + modelo + " | Anio: " + anio + " | Tiene Sidecar: " + (tieneSidecar ? "Si" : "No") + " | Velocidad: " + velocidad + " km/h");
    }
}

// ==========================================
// SUBCLASE NIVEL 1: Camion
// ==========================================
class Camion extends Vehiculo {
    private double cargaMaxima;

    public Camion(String modelo, int anio, double cargaMaxima) {
        super(modelo, anio);
        this.cargaMaxima = cargaMaxima;
    }

    public void cargar(double peso) {
        if (peso <= cargaMaxima) {
            System.out.println("Cargando " + peso + " toneladas en " + modelo);
        } else {
            System.out.println("Exceso de peso para el camion " + modelo + ". Maximo permitido: " + cargaMaxima + " toneladas.");
        }
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Camion -> Modelo: " + modelo + " | Anio: " + anio + " | Carga Max: " + cargaMaxima + " ton | Velocidad: " + velocidad + " km/h");
    }
}

// ==========================================
// CLASE PRINCIPAL RENOMBRADA
// ==========================================
public class EjemploPoli {

    public static void main(String[] args) {
        Vehiculo[] listaVehiculos = new Vehiculo[4];

        listaVehiculos[0] = new Auto("Toyota Corolla", 2022, 4);
        listaVehiculos[1] = new AutoDeportivo("Porsche 911", 2024, 2, 330.0);
        listaVehiculos[2] = new Moto("Yamaha MT-07", 2023);
        listaVehiculos[3] = new Camion("Volvo FH", 2021, 25.0);

        System.out.println("=== OPERACIONES ESPECIFICAS ===");
        ((Moto) listaVehiculos[2]).agregarSidecar();
        ((Camion) listaVehiculos[3]).cargar(18.5);
        ((AutoDeportivo) listaVehiculos[1]).turbo();

        System.out.println("\n=== RECORRIENDO EL ARRAY Y MOSTRANDO DETALLES ===");
        for (Vehiculo v : listaVehiculos) {
            v.acelerar();
            v.mostrarDetalles();
            System.out.println("-------------------------------------------------------");
        }
    }
}