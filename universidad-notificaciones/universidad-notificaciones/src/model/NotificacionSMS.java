package model;

import enums.EstadoNotificacion;
import enums.TipoNotificacion;

/**
 * Notificación enviada como mensaje de texto (SMS).
 * Agrega información específica: número de teléfono, operador
 * y límite de caracteres propio del canal.
 */
public class NotificacionSMS extends Notificacion {

    private static final int LIMITE_CARACTERES = 160;

    private final String numeroTelefono;
    private final String operadorTelefonia;

    // ─── Constructor ─────────────────────────────────────────────────────────────
    public NotificacionSMS(String codigo,
                           String destinatario,
                           String mensaje,
                           TipoNotificacion tipo,
                           String numeroTelefono,
                           String operadorTelefonia) {
        super(codigo, destinatario, mensaje, tipo);
        this.numeroTelefono    = numeroTelefono;
        this.operadorTelefonia = operadorTelefonia;

        validarLongitudMensaje(mensaje);
    }

    // ─── Validación específica del canal ─────────────────────────────────────────
    private void validarLongitudMensaje(String mensaje) {
        if (mensaje.length() > LIMITE_CARACTERES) {
            System.out.printf(
                "[SMS] ⚠ Advertencia: el mensaje excede %d caracteres (%d). " +
                "Se truncará al enviar.%n",
                LIMITE_CARACTERES, mensaje.length()
            );
        }
    }

    private String mensajeTruncado() {
        String msg = getMensaje();
        return msg.length() > LIMITE_CARACTERES
                ? msg.substring(0, LIMITE_CARACTERES)
                : msg;
    }

    // ─── Implementación del contrato ─────────────────────────────────────────────
    @Override
    public void enviar() {
        System.out.printf("[SMS] Conectando con operador: %s...%n", operadorTelefonia);
        System.out.printf("[SMS] Enviando a número: %s%n", numeroTelefono);
        System.out.printf("[SMS] Caracteres utilizados: %d/%d%n",
                mensajeTruncado().length(), LIMITE_CARACTERES);

        // Simulación de envío exitoso
        setEstado(EstadoNotificacion.ENVIADA);
        System.out.println("[SMS] ✔ Mensaje enviado correctamente.\n");
    }

    @Override
    public String getMedio() {
        return "Mensaje de Texto (SMS)";
    }

    @Override
    public String getDetallesEspecificos() {
        return String.format(
            "Teléfono    : %s%n  Operador    : %s%n  Caracteres  : %d/%d",
            numeroTelefono,
            operadorTelefonia,
            getMensaje().length(),
            LIMITE_CARACTERES
        );
    }

    // ─── Getters propios ─────────────────────────────────────────────────────────
    public String getNumeroTelefono()    { return numeroTelefono; }
    public String getOperadorTelefonia() { return operadorTelefonia; }
}
