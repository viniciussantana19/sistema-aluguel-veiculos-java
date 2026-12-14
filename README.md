# Sistema de Aluguel de Veículos 🚗

Projeto desenvolvido em Java com o objetivo de praticar e consolidar conceitos de Programação Orientada a Objetos (POO), interfaces e injeção de dependência.

A aplicação simula um sistema de aluguel de veículos, permitindo informar o modelo do veículo, o período de locação e os valores cobrados por hora ou por dia. Com base nessas informações, o sistema calcula o pagamento básico, os impostos e o valor total da fatura.

## 🚀 Funcionalidades

- Cadastro do modelo do veículo.
- Definição das datas e horários de retirada e devolução.
- Configuração dos preços por hora e por dia.
- Cálculo automático do período de locação.
- Cálculo do pagamento básico conforme a duração do aluguel.
- Aplicação de impostos conforme as regras implementadas.
- Geração da fatura com os valores calculados.

## 🛠️ Tecnologias e conceitos utilizados

- Java
- Programação Orientada a Objetos (POO).
- Encapsulamento.
- Interfaces.
- Implementação de interfaces.
- Polimorfismo.
- Injeção de dependência pelo construtor.
- Composição entre objetos.
- Manipulação de datas com `LocalDateTime`.
- Cálculo de intervalos com `Duration`.
- Formatação de datas com `DateTimeFormatter`.

## 📂 Estrutura do projeto

```text
src
├── application
│   └── Program.java
│
└── model
    ├── entities
    │   ├── Vehicle.java
    │   ├── CarRental.java
    │   └── Invoice.java
    │
    └── service
        ├── RentalService.java
        ├── TaxService.java
        └── BrazilTaxService.java
