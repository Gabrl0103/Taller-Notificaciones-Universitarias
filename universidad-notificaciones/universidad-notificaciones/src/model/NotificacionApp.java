package model;

import enums.EstadoNotificacion;
import enums.TipoNotificacion;

/**
 * Notificación enviada a través de la aplicación móvil universitaria.
 * Agrega información específica: token del dispositivo, plataforma (iOS/Android),
 * ícono de la notificación y si debe generar una alerta sonora.
 */
public class NotificacionApp extends Notificacion {

    public enum Plataforma { ANDROID, IOS }

    private final String tokenDispositivo;
    private final Plataforma plataforma;
    private final String icono;
    private final boolean alertaSonora;

    // ─── Constructor ─────────────────────────────────────────────────────────────
    public NotificacionApp(String codigo,
                           String destinatario,
                           String mensaje,
                           TipoNotificacion tipo,
                           String tokenDispositivo,
                           Plataforma plataforma,
                           String icono,
                           boolean alertaSonora) {
        super(codigo, destinatario, mensaje, tipo);
        this.tokenDispositivo = tokenDispositivo;
        this.plataforma       = plataforma;
        this.icono            = icono;
        this.alertaSonora     = alertaSonora;
    }

    // ─── Implementación del contrato ─────────────────────────────────────────────
    @Override
    public void enviar() {
        String servicioPush = (plataforma == Plataforma.ANDROID)
                ? "Firebase Cloud Messaging (FCM)"
                : "Apple Push Notification Service (APNs)";

        System.out.printf("[APP] Conectando con %s...%n", servicioPush);
        System.out.printf("[APP] Enviando push al token: %s [%s]%n",
                tokenDispositivo, plataforma);
        System.out.printf("[APP] Ícono: %s | Alerta sonora: %s%n",
                icono, alertaSonora ? "Sí" : "No");

        // Simulación de envío exitoso
        setEstado(EstadoNotificacion.ENVIADA);
        System.out.println("[APP] ✔ Notificación push enviada correctamente.\n");
    }

    @Override
    public String getMedio() {
        return "Notificación en App Móvil";
    }

    @Override
    public String getDetallesEspecificos() {
        return String.format(
            "Token       : %s%n  Plataforma  : %s%n  Ícono       : %s%n  Sonido      : %s",
            tokenDispositivo,
            plataforma,
            icono,
            alertaSonora ? "Activado" : "Silencioso"
        );
    }

    // ─── Getters propios ─────────────────────────────────────────────────────────
    public String getTokenDispositivo() { return tokenDispositivo; }
    public Plataforma getPlataforma()   { return plataforma; }
    public String getIcono()            { return icono; }
    public boolean isAlertaSonora()     { return alertaSonora; }
}
