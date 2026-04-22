package service;

import enums.EstadoNotificacion;
import enums.TipoNotificacion;
import model.Notificacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio central de notificaciones.
 * Gestiona el registro, despacho y consulta de todas las notificaciones
 * emitidas por el sistema universitario.
 */
public class ServicioNotificaciones {

    private final List<Notificacion> historial = new ArrayList<>();

    // ─── Despacho ─────────────────────────────────────────────────────────────────

    /**
     * Registra y envía una notificación individual.
     */
    public void despachar(Notificacion notificacion) {
        historial.add(notificacion);
        System.out.println(notificacion.resumen());
        notificacion.enviar();
    }

    /**
     * Despacha un lote de notificaciones.
     */
    public void despacharLote(List<Notificacion> notificaciones) {
        System.out.println("══════════════════════════════════════════════");
        System.out.printf(" LOTE DE %d NOTIFICACIONES%n", notificaciones.size());
        System.out.println("══════════════════════════════════════════════\n");
        notificaciones.forEach(this::despachar);
    }

    // ─── Consultas ────────────────────────────────────────────────────────────────

    /**
     * Devuelve todas las notificaciones registradas.
     */
    public List<Notificacion> obtenerHistorial() {
        return Collections.unmodifiableList(historial);
    }

    /**
     * Filtra el historial por estado.
     */
    public List<Notificacion> obtenerPorEstado(EstadoNotificacion estado) {
        return historial.stream()
                .filter(n -> n.getEstado() == estado)
                .collect(Collectors.toList());
    }

    /**
     * Filtra el historial por tipo de notificación.
     */
    public List<Notificacion> obtenerPorTipo(TipoNotificacion tipo) {
        return historial.stream()
                .filter(n -> n.getTipo() == tipo)
                .collect(Collectors.toList());
    }

    /**
     * Filtra el historial por destinatario.
     */
    public List<Notificacion> obtenerPorDestinatario(String destinatario) {
        return historial.stream()
                .filter(n -> n.getDestinatario().equalsIgnoreCase(destinatario))
                .collect(Collectors.toList());
    }

    /**
     * Imprime un reporte resumido del historial completo.
     */
    public void imprimirReporte() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("       REPORTE DE NOTIFICACIONES ENVIADAS       ");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.printf("  Total registradas : %d%n", historial.size());

        for (EstadoNotificacion estado : EstadoNotificacion.values()) {
            long cantidad = historial.stream()
                    .filter(n -> n.getEstado() == estado)
                    .count();
            System.out.printf("  %-10s        : %d%n", estado, cantidad);
        }

        System.out.println("\n  Desglose por medio:");
        historial.stream()
                .collect(Collectors.groupingBy(Notificacion::getMedio, Collectors.counting()))
                .forEach((medio, qty) ->
                    System.out.printf("    %-35s: %d%n", medio, qty));

        System.out.println("══════════════════════════════════════════════\n");
    }
}
