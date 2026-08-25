public class NominaEmpresa {

    public static void main(String[] args) {

        // Crear empleados
        Empleado gerente = new Gerente("Carlos", 25000, 5000);
        Empleado supervisor = new Supervisor("Ana", 18000, 3000);
        Empleado obrero = new Obrero("Luis", 12000, 10, 150);

        // Mostrar información
        System.out.println("================================");
        System.out.println("       SISTEMA DE NOMINA");
        System.out.println("================================");

        gerente.mostrarDatos();
        supervisor.mostrarDatos();
        obrero.mostrarDatos();

        // Mostrar estadísticas
        System.out.println();
        Empleado.mostrarEstadisticas();

        // Mostrar total
        System.out.println("Total de empleados: " + Empleado.obtenerTotal());
    }
}


// =====================================================
// CLASE ABSTRACTA EMPLEADO
// =====================================================

abstract class Empleado {

    protected int id;
    protected String nombre;
    protected double salarioBase;

    // Atributos estáticos
    private static int totalEmpleados = 0;
    private static int proximoId = 1;

    // Constructor
    public Empleado(String nombre, double salarioBase) {
        this.id = proximoId;
        this.nombre = nombre;
        this.salarioBase = salarioBase;

        proximoId++;
        totalEmpleados++;
    }

    // Métodos abstractos
    public abstract double calcularSalario();

    public abstract void mostrarDatos();

    // Métodos estáticos
    public static int obtenerTotal() {
        return totalEmpleados;
    }

    public static void mostrarEstadisticas() {
        System.out.println("================================");
        System.out.println("         ESTADISTICAS");
        System.out.println("================================");
        System.out.println("Total de empleados: " + totalEmpleados);
        System.out.println("Proximo ID: " + proximoId);
    }
}


// =====================================================
// CLASE GERENTE
// =====================================================

class Gerente extends Empleado {

    private double bono;

    public Gerente(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }

    @Override
    public void mostrarDatos() {
        System.out.println();
        System.out.println("--- GERENTE ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario base: $" + salarioBase);
        System.out.println("Bono: $" + bono);
        System.out.println("Salario total: $" + calcularSalario());
    }
}


// =====================================================
// CLASE SUPERVISOR
// =====================================================

class Supervisor extends Empleado {

    private double incentivo;

    public Supervisor(String nombre, double salarioBase, double incentivo) {
        super(nombre, salarioBase);
        this.incentivo = incentivo;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + incentivo;
    }

    @Override
    public void mostrarDatos() {
        System.out.println();
        System.out.println("--- SUPERVISOR ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario base: $" + salarioBase);
        System.out.println("Incentivo: $" + incentivo);
        System.out.println("Salario total: $" + calcularSalario());
    }
}


// =====================================================
// CLASE OBRERO
// =====================================================

class Obrero extends Empleado {

    private int horasExtra;
    private double pagoHoraExtra;

    public Obrero(
            String nombre,
            double salarioBase,
            int horasExtra,
            double pagoHoraExtra) {

        super(nombre, salarioBase);
        this.horasExtra = horasExtra;
        this.pagoHoraExtra = pagoHoraExtra;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasExtra * pagoHoraExtra);
    }

    @Override
    public void mostrarDatos() {
        System.out.println();
        System.out.println("--- OBRERO ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario base: $" + salarioBase);
        System.out.println("Horas extra: " + horasExtra);
        System.out.println("Pago por hora extra: $" + pagoHoraExtra);
        System.out.println("Salario total: $" + calcularSalario());
    }
}