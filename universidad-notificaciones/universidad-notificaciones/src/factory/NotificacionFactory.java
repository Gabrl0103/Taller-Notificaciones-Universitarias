package factory;

import enums.TipoNotificacion;
import model.*;
import model.NotificacionApp.Plataforma;

/**
 * Fábrica de notificaciones universitarias.
 *
 * Centraliza la creación de objetos Notificacion, desacoplando al cliente
 * de las clases concretas. Para agregar un nuevo medio de comunicación
 * solo se necesita:
 *   1. Crear la nueva subclase de Notificacion.
 *   2. Agregar un nuevo método crear*() en esta fábrica.
 * El resto del sistema no requiere cambios.
 */
public class NotificacionFactory {

    // ─── Privado para evitar instanciación ───────────────────────────────────────
    private NotificacionFactory() {}

    // ─── Creación de Email ────────────────────────────────────────────────────────

    public static NotificacionEmail crearEmail(String codigo,
                                               String destinatario,
                                               String mensaje,
                                               TipoNotificacion tipo,
                                               String email,
                                               String asunto) {
        return new NotificacionEmail(codigo, destinatario, mensaje, tipo, email, asunto);
    }

    public static NotificacionEmail crearEmailConAdjunto(String codigo,
                                                         String destinatario,
                                                         String mensaje,
                                                         TipoNotificacion tipo,
                                                         String email,
                                                         String asunto,
                                                         String adjunto) {
        return new NotificacionEmail(codigo, destinatario, mensaje, tipo,
                                     email, asunto, adjunto);
    }

    // ─── Creación de SMS ──────────────────────────────────────────────────────────

    public static NotificacionSMS crearSMS(String codigo,
                                           String destinatario,
                                           String mensaje,
                                           TipoNotificacion tipo,
                                           String telefono,
                                           String operador) {
        return new NotificacionSMS(codigo, destinatario, mensaje, tipo,
                                   telefono, operador);
    }

    // ─── Creación de App Móvil ────────────────────────────────────────────────────

    public static NotificacionApp crearNotificacionApp(String codigo,
                                                       String destinatario,
                                                       String mensaje,
                                                       TipoNotificacion tipo,
                                                       String token,
                                                       Plataforma plataforma,
                                                       String icono,
                                                       boolean sonido) {
        return new NotificacionApp(codigo, destinatario, mensaje, tipo,
                                   token, plataforma, icono, sonido);
    }

    /*
     * ── Extensibilidad ──────────────────────────────────────────────────────────
     * En el futuro, nuevos medios se incorporan aquí sin tocar el resto:
     *
     *   public static NotificacionWhatsApp crearWhatsApp(...) { ... }
     *   public static NotificacionTelegram crearTelegram(...)  { ... }
     */
}
