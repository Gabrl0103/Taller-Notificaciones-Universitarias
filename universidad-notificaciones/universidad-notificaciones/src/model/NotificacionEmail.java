package model;

import enums.EstadoNotificacion;
import enums.TipoNotificacion;

/**
 * Notificación enviada por correo electrónico.
 * Agrega información específica del canal: dirección de email,
 * asunto y si tiene archivos adjuntos.
 */
public class NotificacionEmail extends Notificacion {

    private final String emailDestinatario;
    private final String asunto;
    private final boolean tieneAdjunto;
    private String nombreAdjunto; // Opcional, solo si tieneAdjunto = true

    // ─── Constructor sin adjunto ─────────────────────────────────────────────────
    public NotificacionEmail(String codigo,
                             String destinatario,
                             String mensaje,
                             TipoNotificacion tipo,
                             String emailDestinatario,
                             String asunto) {
        super(codigo, destinatario, mensaje, tipo);
        this.emailDestinatario = emailDestinatario;
        this.asunto            = asunto;
        this.tieneAdjunto      = false;
    }

    // ─── Constructor con adjunto ─────────────────────────────────────────────────
    public NotificacionEmail(String codigo,
                             String destinatario,
                             String mensaje,
                             TipoNotificacion tipo,
                             String emailDestinatario,
                             String asunto,
                             String nombreAdjunto) {
        super(codigo, destinatario, mensaje, tipo);
        this.emailDestinatario = emailDestinatario;
        this.asunto            = asunto;
        this.tieneAdjunto      = true;
        this.nombreAdjunto     = nombreAdjunto;
    }

    // ─── Implementación del contrato ─────────────────────────────────────────────
    @Override
    public void enviar() {
        System.out.println("[EMAIL] Conectando con servidor SMTP...");
        System.out.printf("[EMAIL] Enviando a: %s | Asunto: %s%n",
                emailDestinatario, asunto);

        if (tieneAdjunto) {
            System.out.printf("[EMAIL] Adjuntando archivo: %s%n", nombreAdjunto);
        }

        // Simulación de envío exitoso
        setEstado(EstadoNotificacion.ENVIADA);
        System.out.println("[EMAIL] ✔ Correo enviado correctamente.\n");
    }

    @Override
    public String getMedio() {
        return "Correo Electrónico";
    }

    @Override
    public String getDetallesEspecificos() {
        String adjunto = tieneAdjunto
                ? "Sí — " + nombreAdjunto
                : "No";
        return String.format(
            "Email       : %s%n  Asunto      : %s%n  Adjunto     : %s",
            emailDestinatario, asunto, adjunto
        );
    }

    // ─── Getters propios ─────────────────────────────────────────────────────────
    public String getEmailDestinatario() { return emailDestinatario; }
    public String getAsunto()            { return asunto; }
    public boolean isTieneAdjunto()      { return tieneAdjunto; }
    public String getNombreAdjunto()     { return nombreAdjunto; }
}
