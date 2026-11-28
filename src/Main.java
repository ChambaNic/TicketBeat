import java.time.LocalDateTime;

import enumeraciones.EstadoBoleto;
import enumeraciones.EstadoCompra;
import enumeraciones.TipoBoleto;
import interfaces.IPagador;
import modelo.AdministracionEvento;
import modelo.AgenteSoporte;
import modelo.Boleto;
import modelo.Compra;
import modelo.Comprador;
import modelo.Evento;
import modelo.Funcion;
import modelo.Incidente;
import modelo.Organizador;
import modelo.Pago;
import modelo.PagoTarjeta;
import modelo.PoliticaDevolucion;
import modelo.Reserva;
import modelo.RestriccionCompra;

public class Main {
    public static void main(String[] args) {

        System.out.println("1. Registro de un evento y su funcion");
        Evento concierto = new Evento(
                1,
                "Noche de Rock",
                "Concierto en vivo",
                "Banda XYZ",
                "Rock",
                "ACTIVO"
        );

        Funcion funcion = new Funcion(
                100,
                LocalDateTime.now().plusDays(30),
                "Estadio Modelo",
                "DISPONIBLE"
        );
        System.out.println("Disponible para 2 boletos: " + funcion.verificarDisponibilidad(2));
        funcion.actualizarCupo(2);
        System.out.println("\n");

        System.out.println("2. Definicion de politica de devolucion y restriccion de compra");
        Organizador organizador = new Organizador(1, "Productora Andina", "org@productora.ec");
        PoliticaDevolucion politica = new PoliticaDevolucion(10, 15, true, true);
        RestriccionCompra restriccion = new RestriccionCompra(20, 4, true);

        organizador.definirPolitica(politica);
        organizador.definirRestriccion(restriccion);
        System.out.println("Devolucion permitida: " + politica.esDevolucionPermitida());
        System.out.println("\n");

        System.out.println("3. Compra y pago de boletos");
        Comprador comprador = new Comprador(1, "Ana Torres", "ana@correo.com", "Correo");

        int cantidadDeseada = 2;
        if (!restriccion.validarCantidad(cantidadDeseada)) {
            System.out.println("La cantidad seleccionada supera el limite permitido por el organizador.");
            return;
        }

        Boleto b1 = new Boleto(1001, TipoBoleto.VIP, 80.0, 1, EstadoBoleto.Disponible);
        Boleto b2 = new Boleto(1002, TipoBoleto.General, 35.0, 1, EstadoBoleto.Disponible);
        b1.bloquear();
        b2.bloquear();

        Compra compra = new Compra(500, LocalDateTime.now(), 115.0, EstadoCompra.Pendiente);
        System.out.println("Total calculado: $" + compra.calcularTotal());

        IPagador formaDePago = new PagoTarjeta();
        Pago pago = new Pago(900, 115.0, LocalDateTime.now(), "Pendiente", formaDePago);
        boolean pagado = pago.procesarPago();
        System.out.println("Pago procesado: " + pagado);

        compra.confirmarCompra();
        compra.generarBoletos();

        INotificador notificador = mensaje -> {
            System.out.println("Notificacion enviada: " + mensaje);
            return true;
        };
        notificador.enviar("Hola Ana Torres, tu compra #500 fue confirmada.");
        System.out.println("\n");

        System.out.println("4. Reserva de boletos");
        Boleto b3 = new Boleto(1003, TipoBoleto.AsientoReservado, 50.0, cantidadDeseada, EstadoBoleto.Disponible);
        b3.bloquear();

        Reserva reserva = new Reserva(
                700,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(24),
                "Pendiente",
                1
        );
        boolean reservado = reserva.crearReserva(1);
        System.out.println("Reserva creada: " + reservado);
        System.out.println("\n");

        System.out.println("5. Solicitud de devolucion de boletos");
        SolicitudDevolucion solicitud = new SolicitudDevolucion(800, "Imprevisto personal, no puedo asistir al concierto", "DEVOLUCION", "Pendiente", LocalDateTime.now());
        solicitud.crearSolicitud();
        solicitud.registrarOpcion(TipoBoleto.General);
        System.out.println("Solicitud de devolucion registrada.");
        System.out.println("\n");

        System.out.println("6. Gestion de incidentes y soporte al cliente");
        AdministracionEvento administracion = new AdministracionEvento(1, "Administracion Central");
        AgenteSoporte agente = new AgenteSoporte(1, "Carlos Mendez");

        Incidente incidente = new Incidente(1, "El reembolso no se refleja en la tarjeta", LocalDateTime.now(), "Abierto",
        "", comprador
);
        agente.atenderIncidente(incidente);
        agente.escalarIncidente(incidente);
        administracion.recibirIncidente(incidente);
        administracion.resolverIncidente(incidente);
        System.out.println("Gestion de incidente completada.");
        System.out.println("\n");

        System.out.println("7. Finalizacion del evento");
        concierto.actualizarEstado("FINALIZADO");
        System.out.println("Evento actualizado a FINALIZADO.");
    }
}