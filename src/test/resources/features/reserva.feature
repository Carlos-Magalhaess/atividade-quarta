Feature: Reserva de carro

  Scenario: Reserva dentro da área de cobertura

    Given que o passageiro está na cidade "Belo Horizonte"
    And informa o endereço "Av. Afonso Pena"
    When solicitar uma reserva
    Then deve receber a mensagem "Motorista a caminho"

  Scenario: Reserva fora da área de cobertura

    Given que o passageiro está na cidade "São Paulo"
    And informa o endereço "Av. Paulista"
    When solicitar uma reserva
    Then deve receber a mensagem "Área fora de cobertura"