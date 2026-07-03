import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SistemaAtencionPacientes {

    public static void main(String[] args) {
        SistemaTurnos sistema = new SistemaTurnos();
        Scanner sc = new Scanner(System.in);

        // ---- DEMOSTRACIÓN AUTOMÁTICA DEL FLUJO ----
        System.out.println("=== INICIO DE SIMULACIÓN: CENTRO DE SALUD ===\n");

        // 1. Registro de pacientes (llegan y forman fila)
        sistema.registrarPaciente(new Paciente("Ana Torres", "1102345678", 34, "Dolor de cabeza"));
        sistema.registrarPaciente(new Paciente("Luis Pérez", "0987654321", 60, "Control de presión arterial"));
        sistema.registrarPaciente(new Paciente("María Chávez", "1710233445", 8, "Fiebre"));
        sistema.registrarPaciente(new Paciente("Carlos Ruiz", "1755443322", 45, "Dolor abdominal"));

        System.out.println();
        sistema.mostrarEstado();
        System.out.println();

        // 2. Atención de pacientes en orden de llegada
        sistema.atenderSiguientePaciente();
        sistema.atenderSiguientePaciente();

        System.out.println();
        sistema.mostrarEstado();
        System.out.println();

        // 3. Llega un nuevo paciente mientras el sistema sigue operando
        sistema.registrarPaciente(new Paciente("Elena Ríos", "1899887766", 29, "Vacunación"));

        // 4. Se atiende al resto
        sistema.atenderSiguientePaciente();
        sistema.atenderSiguientePaciente();
        sistema.atenderSiguientePaciente();

        // 5. Intento de atender cuando ya no hay pacientes
        sistema.atenderSiguientePaciente();

        System.out.println("\n=== FIN DE LA SIMULACIÓN ===");
        sc.close();
    }
}

/**
 * Clase que modela a un paciente del centro de salud.
 * Cada paciente tiene un número de turno asignado automáticamente
 * al momento de ser creado/registrado.
 */
class Paciente {

    // Contador estático para generar el número de turno de forma automática
    private static int contadorTurnos = 0;

    private final int numeroTurno;
    private final String nombre;
    private final String cedula;
    private final int edad;
    private final String motivoConsulta;

    public Paciente(String nombre, String cedula, int edad, String motivoConsulta) {
        this.numeroTurno = ++contadorTurnos;
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.motivoConsulta = motivoConsulta;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public int getEdad() {
        return edad;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    @Override
    public String toString() {
        return "Turno #" + numeroTurno + " - " + nombre +
                " (Cédula: " + cedula + ", Edad: " + edad + " años)" +
                " | Motivo: " + motivoConsulta;
    }
}

/**
 * Clase que administra la fila de espera y la atención de los
 * pacientes utilizando una Cola (Queue) como estructura de datos.
 */
class SistemaTurnos {

    private final Queue<Paciente> filaEspera;
    private int totalAtendidos;

    public SistemaTurnos() {
        this.filaEspera = new LinkedList<>();
        this.totalAtendidos = 0;
    }

    /**
     * Registra un nuevo paciente: lo agrega al final de la cola,
     * simulando su llegada a la sala de espera.
     */
    public void registrarPaciente(Paciente paciente) {
        filaEspera.offer(paciente);
        System.out.println("[REGISTRO] " + paciente.getNombre() +
                " ha sido registrado con el turno #" + paciente.getNumeroTurno() +
                ". Pacientes en espera: " + filaEspera.size());
    }

    /**
     * Atiende al paciente que se encuentra al frente de la cola,
     * es decir, el que lleva más tiempo esperando.
     */
    public void atenderSiguientePaciente() {
        Paciente paciente = filaEspera.poll(); // extrae y elimina el primero de la cola

        if (paciente == null) {
            System.out.println("[INFO] No hay pacientes en espera. La sala de espera está vacía.");
            return;
        }

        totalAtendidos++;
        System.out.println("[ATENCIÓN] Ahora se atiende a: " + paciente);
        System.out.println("           Pacientes restantes en espera: " + filaEspera.size());
    }

    /**
     * Muestra el estado actual del sistema: cuántos pacientes
     * esperan y quién es el próximo a ser atendido.
     */
    public void mostrarEstado() {
        System.out.println("---- ESTADO ACTUAL DEL SISTEMA ----");
        System.out.println("Pacientes en espera: " + filaEspera.size());
        System.out.println("Pacientes atendidos hasta el momento: " + totalAtendidos);
        if (!filaEspera.isEmpty()) {
            System.out.println("Próximo en ser atendido: " + filaEspera.peek());
        }
        System.out.println("------------------------------------");
    }
}