package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import reserva.ReservaService;

public class ReservaSteps {

    private String cidade;
    private String endereco;
    private String resultado;

    private ReservaService service = new ReservaService();

    @Given("que o passageiro está na cidade {string}")
    public void queOPassageiroEstaNaCidade(String cidade) {
        this.cidade = cidade;
    }

    @And("informa o endereço {string}")
    public void informaOEndereco(String endereco) {
        this.endereco = endereco;
    }

    @When("solicitar uma reserva")
    public void solicitarUmaReserva() {
        resultado = service.reservar(cidade, endereco);
    }

    @Then("deve receber a mensagem {string}")
    public void deveReceberAMensagem(String mensagemEsperada) {
        assertEquals(mensagemEsperada, resultado);
    }
}