package application;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.service.BrazilTaxService;
import model.service.RentalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Entre com os dados do aluguel:");
        System.out.println("Modelo do carro:");
        Vehicle vehicle = new Vehicle(sc.nextLine());
        System.out.println("Retirada (dd/MM/yyyy hh:mm):");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(),fmt);
        System.out.println("Retorno (dd/MM/yyyy hh:mm):");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(),fmt);

        System.out.println("Entre com o preço por hora:");
        double pricePerHour = sc.nextDouble();
        System.out.println("Entre com o preço por dia:");
        double pricePerDay = sc.nextDouble();

        CarRental carRental = new CarRental(start,finish,vehicle);

        RentalService rentalService = new RentalService(pricePerHour,pricePerDay, new BrazilTaxService());

        rentalService.processInvoice(carRental);

        System.out.println("FATURA:");

        System.out.println("Pagamento básico: "+ carRental.getInvoice().getBasicPayment());
        System.out.println("Imposto: "+carRental.getInvoice().getTax());
        System.out.println("Pagamento total:"+carRental.getInvoice().totalPayment());

    }
}
