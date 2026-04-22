import enums.TipoNotificacion;
import factory.NotificacionFactory;
import model.NotificacionApp.Plataforma;
import service.ServicioNotificaciones;

import java.util.List;

/**
 * Punto de entrada del sistema de notificaciones universitario.
 * Demuestra los cuatro escenarios y los tres medios de comunicación.
 */
public class Main {

    public static void main(String[] args) {

        ServicioNotificaciones servicio = new ServicioNotificaciones();

        System.out.println("████████████████████████████████████████████████");
        System.out.println("   SISTEMA DE NOTIFICACIONES — UNIVERSIDAD       ");
        System.out.println("████████████████████████████████████████████████\n");

        // ── 1. Publicación de calificaciones → Email con adjunto ──────────────────
        var emailCalif = NotificacionFactory.crearEmailConAdjunto(
            "NTF-001",
            "María González",
            "Estimada María, sus calificaciones del periodo 2025-1 ya están disponibles. " +
            "Puede consultarlas en el portal académico o en el archivo adjunto.",
            TipoNotificacion.PUBLICACION_CALIFICACIONES,
            "maria.gonzalez@estudiantes.edu.co",
            "📊 Calificaciones Periodo 2025-1 Disponibles",
            "calificaciones_2025_1.pdf"
        );

        // ── 2. Recordatorio de pago de matrícula → SMS ────────────────────────────
        var smsPago = NotificacionFactory.crearSMS(
            "NTF-002",
            "Carlos Pérez",
            "UNIVERSIDAD: Su pago de matricula vence el 30/04/2025. " +
            "Valor: $2.850.000. Evite recargos. Info: 601-3456789",
            TipoNotificacion.RECORDATORIO_PAGO_MATRICULA,
            "+573001234567",
            "Claro Colombia"
        );

        // ── 3. Cancelación de clase → App Móvil (Android) ─────────────────────────
        var appCancelacion = NotificacionFactory.crearNotificacionApp(
            "NTF-003",
            "Grupo Ingeniería de Software — 7mo semestre",
            "La clase de Arquitectura de Software del día de hoy (martes 22/04) " +
            "ha sido cancelada. Se reprogramará la semana siguiente.",
            TipoNotificacion.AVISO_CANCELACION_CLASE,
            "fcm_token_grupo_7mo_abc123xyz",
            Plataforma.ANDROID,
            "ic_clase_cancelada",
            true
        );

        // ── 4. Confirmación de inscripción a evento → Email ───────────────────────
        var emailEvento = NotificacionFactory.crearEmail(
            "NTF-004",
            "Ana Rodríguez",
            "¡Hola Ana! Tu inscripción al Congreso Internacional de IA 2025 " +
            "ha sido confirmada. Fecha: 15 al 17 de mayo. Lugar: Auditorio Principal.",
            TipoNotificacion.CONFIRMACION_INSCRIPCION_EVENTO,
            "ana.rodriguez@docentes.edu.co",
            "✅ Inscripción Confirmada — Congreso IA 2025"
        );

        // ── 5. Recordatorio de pago → App Móvil (iOS) ────────────────────────────
        var appPago = NotificacionFactory.crearNotificacionApp(
            "NTF-005",
            "Luis Martínez",
            "⏰ Recuerda: tu pago de matrícula vence en 3 días. " +
            "Ingresa a la app para realizarlo.",
            TipoNotificacion.RECORDATORIO_PAGO_MATRICULA,
            "apns_token_luis_martinez_456def",
            Plataforma.IOS,
            "ic_alerta_pago",
            false
        );

        // ── Despacho en lote ──────────────────────────────────────────────────────
        servicio.despacharLote(List.of(
            emailCalif,
            smsPago,
            appCancelacion,
            emailEvento,
            appPago
        ));

        // ── Reporte final ─────────────────────────────────────────────────────────
        servicio.imprimirReporte();

        // ── Consulta por destinatario ─────────────────────────────────────────────
        System.out.println("  Notificaciones para 'Ana Rodríguez':");
        servicio.obtenerPorDestinatario("Ana Rodríguez")
                .forEach(n -> System.out.printf("    → [%s] %s — %s%n",
                        n.getCodigo(), n.getTipo(), n.getEstado()));
    }
}
