package model;

import enums.EstadoNotificacion;
import enums.TipoNotificacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase abstracta base para todas las notificaciones del sistema universitario.
 * Define los atributos comunes y el contrato que cada medio de envío debe cumplir.
 */
public abstract class Notificacion {

    // ─── Atributos comunes ───────────────────────────────────────────────────────
    private final String codigo;
    private final String destinatario;
    private final String mensaje;
    private final TipoNotificacion tipo;
    private final LocalDateTime fechaEnvio;
    private EstadoNotificacion estado;

    // ─── Constructor ─────────────────────────────────────────────────────────────
    public Notificacion(String codigo,
                        String destinatario,
                        String mensaje,
                        TipoNotificacion tipo) {
        this.codigo       = codigo;
        this.destinatario = destinatario;
        this.mensaje      = mensaje;
        this.tipo         = tipo;
        this.fechaEnvio   = LocalDateTime.now();
        this.estado       = EstadoNotificacion.PENDIENTE;
    }

    // ─── Métodos abstractos (contrato para subclases) ────────────────────────────

    /**
     * Ejecuta el envío según el medio concreto.
     * Cada subclase implementa la lógica particular de su canal.
     */
    public abstract void enviar();

    /**
     * Devuelve el nombre del medio de comunicación utilizado.
     */
    public abstract String getMedio();

    /**
     * Muestra los detalles adicionales propios del canal.
     */
    public abstract String getDetallesEspecificos();

    // ─── Métodos concretos ───────────────────────────────────────────────────────

    /**
     * Genera un resumen completo de la notificación.
     */
    public String resumen() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format(
            """
            ╔══════════════════════════════════════════════╗
              NOTIFICACIÓN UNIVERSITARIA
            ╠══════════════════════════════════════════════╣
              Código        : %s
              Medio         : %s
              Tipo          : %s
              Destinatario  : %s
              Fecha envío   : %s
              Estado        : %s
            ╠══════════════════════════════════════════════╣
              Mensaje:
              %s
            ╠══════════════════════════════════════════════╣
              Detalles del canal:
              %s
            ╚══════════════════════════════════════════════╝
            """,
            codigo,
            getMedio(),
            tipo,
            destinatario,
            fmt.format(fechaEnvio),
            estado,
            mensaje,
            getDetallesEspecificos()
        );
    }

    // ─── Getters ─────────────────────────────────────────────────────────────────
    public String getCodigo()           { return codigo; }
    public String getDestinatario()     { return destinatario; }
    public String getMensaje()          { return mensaje; }
    public TipoNotificacion getTipo()   { return tipo; }
    public LocalDateTime getFechaEnvio(){ return fechaEnvio; }
    public EstadoNotificacion getEstado(){ return estado; }

    // ─── Setter de estado ────────────────────────────────────────────────────────
    protected void setEstado(EstadoNotificacion estado) {
        this.estado = estado;
    }
}
