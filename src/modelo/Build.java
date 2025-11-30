package modelo;

import java.util.ArrayList;

public class Build {

    private int id;
    private String nombreBuild;
    private Usuario creador;
    private ArrayList<Componente> componentes;

    // Constructor vacio para Gson
    public Build() {
        this.componentes = new ArrayList<>();
    }

    public Build(int id, String nombreBuild, Usuario creador) {
        this.id = id;
        this.nombreBuild = nombreBuild;
        this.creador = creador;
        this.componentes = new ArrayList<>();
    }

    // agregacion se agregan componentes externos sin crearlos dentro
    public void agregarComponente(Componente componente) {
        componentes.add(componente);
    }

    public double calcularPrecioTotal() {
        double total = 0;
        for (Componente componente : componentes) {
            total += componente.getPrecio();
        }
        return total;
    }

    public void mostrarBuild() {
        System.out.println("=== Build: " + nombreBuild + " ===");
        System.out.println("ID: " + id);
        System.out.println("Creada por: " + creador.getNombre());
        System.out.println("Componentes:");
        for (Componente componente : componentes) {
            System.out.println(" - " + componente.getNombre() + " ($" + componente.getPrecio() + ")");
        }
        System.out.println("Total: $" + calcularPrecioTotal());
    }

    public String getInfoFormateada() {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append("             BUILD: ").append(nombreBuild).append("\n");
        sb.append("═══════════════════════════════════════\n\n");
        sb.append("ID Build: ").append(id).append("\n");
        sb.append("Creado por: ").append(creador != null ? creador.getNombre() : "N/A").append("\n\n");
        sb.append("───────── COMPONENTES ─────────\n\n");

        for (Componente c : componentes) {
            sb.append("• ").append(c.getTipo() != null ? c.getTipo() : c.getClass().getSimpleName()).append("\n");
            sb.append("  └─ ").append(c.getNombre()).append("\n");
            sb.append("     Precio: $").append(c.getPrecio()).append("\n\n");
        }

        sb.append("═══════════════════════════════════════\n");
        sb.append("PRECIO TOTAL: $").append(String.format("%.2f", calcularPrecioTotal())).append("\n");
        sb.append("═══════════════════════════════════════\n");

        return sb.toString();
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreBuild() {
        return nombreBuild;
    }

    public void setNombreBuild(String nombreBuild) {
        this.nombreBuild = nombreBuild;
    }

    public Usuario getCreador() {
        return creador;
    }

    public void setCreador(Usuario creador) {
        this.creador = creador;
    }

    public ArrayList<Componente> getComponentes() {
        return componentes;
    }

    public void setComponentes(ArrayList<Componente> componentes) {
        this.componentes = componentes;
    }
}
