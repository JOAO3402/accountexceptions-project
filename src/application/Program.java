package application;

import model.entities.Account;
import model.exceptions.DomainException;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        try{
            System.out.println("Entre com os dados da conta:");
            System.out.print("Numero da conta: ");
            int number = Integer.parseInt(sc.nextLine());
            System.out.print("Titular da conta: ");
            String holder = sc.nextLine();
            System.out.println("Saldo inicial: ");
            double balance = Double.parseDouble(sc.nextLine());
            System.out.println("Limite de saque: ");
            double withdrawLimit = Double.parseDouble(sc.nextLine());

            Account account = new Account(number, holder, balance, withdrawLimit);

            System.out.println("Entre com o valor para saque: ");
            double amount = Double.parseDouble(sc.nextLine());
            account.withdraw(amount);
            System.out.println(account);
        }
        catch (DomainException e){
            System.out.println("Erro no saque: " + e.getMessage());
        }
        catch(InputMismatchException e){
            System.out.println("Entrada inválida.");
        }
        catch(NumberFormatException e){
            System.out.println("Formato numérico inválido.");
        }
        catch (RuntimeException e){
            System.out.println("Erro inesperado.");
        }
    }
}
