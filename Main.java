import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador: Implementar la segmentación de clientes

        // 1. Generar datos de clientes (simulados)
        List<Cliente> clientes = generarDatosClientes();

        // 2. **TODO: Implementar la lógica de segmentación de clientes**
        //    - Recibir la lista de clientes como entrada.
        //    - Segmentar a los clientes basándose en su comportamiento de compra (ej. categoriaFavorita).
        //    - Devolver un Map<String, List<Cliente>> donde la clave es el nombre del segmento
        //      y el valor es la lista de clientes en ese segmento.
        Map<String, List<Cliente>> segmentos = segmentarClientes(clientes);

        // 3. Imprimir los segmentos (ya implementado)
        imprimirSegmentos(segmentos);
    }

    // Método para generar datos de clientes (NO MODIFICAR)
    static List<Cliente> generarDatosClientes() {
        List<Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente("1", "Juan", "Electrónicos"));
        clientes.add(new Cliente("2", "Maria", "Ropa"));
        clientes.add(new Cliente("3", "Pedro", "Electrónicos"));
        clientes.add(new Cliente("4", "Ana", "Libros"));
        clientes.add(new Cliente("5", "Luis", "Ropa"));
        clientes.add(new Cliente("6", "Sofia", "Hogar"));
        clientes.add(new Cliente("7", "Carlos", "Electrónicos"));
        clientes.add(new Cliente("8", "Elena", "Libros"));
        return clientes;
    }

    // **TODO: Implementar este método**
    static Map<String, List<Cliente>> segmentarClientes(List<Cliente> clientes) {
        //  Implementa la lógica de segmentación aquí
        //  Este es el principal reto
        return null; //  Devolver el resultado de la segmentación
    }

    // Método para imprimir los segmentos (NO MODIFICAR)
    static void imprimirSegmentos(Map<String, List<Cliente>> segmentos) {
        if (segmentos == null) {
            System.out.println("La segmentación no ha sido implementada.");
            return;
        }

        for (Map.Entry<String, List<Cliente>> entry : segmentos.entrySet()) {
            System.out.println("Segmento: " + entry.getKey());
            for (Cliente cliente : entry.getValue()) {
                System.out.println("  - " + cliente);
            }
        }
    }
}

// Clase Cliente (NO MODIFICAR)
class Cliente {
    String id;
    String nombre;
    String categoriaFavorita;

    public Cliente(String id, String nombre, String categoriaFavorita) {
        this.id = id;
        this.nombre = nombre;
        this.categoriaFavorita = categoriaFavorita;
    }

    public String getCategoriaFavorita() {
        return categoriaFavorita;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", categoriaFavorita='" + categoriaFavorita + '\'' +
                '}';
    }
}