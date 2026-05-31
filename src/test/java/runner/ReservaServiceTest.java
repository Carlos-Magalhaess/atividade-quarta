package runner;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import reserva.ReservaService;

public class ReservaServiceTest {

    @Test
    void deveReservarCarroEmBeloHorizonte() {

        ReservaService service = new ReservaService();

        String resultado = service.reservar(
                "Belo Horizonte",
                "Av. Afonso Pena");

        assertEquals("Motorista a caminho", resultado);
    }

    @Test
    void deveReservarCarroEmContagem() {

        ReservaService service = new ReservaService();

        String resultado = service.reservar(
                "Contagem",
                "Rua das Flores");

        assertEquals("Motorista a caminho", resultado);
    }

    @Test
    void deveRetornarForaDeCobertura() {

        ReservaService service = new ReservaService();

        String resultado = service.reservar(
                "São Paulo",
                "Av. Paulista");

        assertEquals("Área fora de cobertura", resultado);
    }
}