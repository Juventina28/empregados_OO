package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Adress;
import entities.Department;
import entities.Employee;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Nome do departamento: ");
		String name = sc.next();
		System.out.print("Dia do pagamento: ");
		int payDay=sc.nextInt();
		System.out.print("Email: ");
		String email=sc.next();
		System.out.print("Telefone: ");
		String phone=sc.next();
		System.out.print("Quantos funcionários tem o departamento? ");
		
		Department dept = new Department(name, payDay, new Adress(email, phone));
		
		int quantity=sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=quantity;i++) {
			System.out.println("Dados do funcionário "+i+":");
			System.out.print("Nome: ");
			String nameF=sc.nextLine();
			System.out.print("Salário: ");
			double salary = sc.nextDouble();
			dept.addEmployee(new Employee(nameF, salary));
			sc.nextLine();
		}
		
		showReport(dept);
		sc.close();

	}
	
	public static void showReport(Department dept){
		
		
		System.out.println("FOLHA DE PAGAMENTO:");
		System.out.println("Departamento Vendas = "+dept.getName()+" R$ "+dept.payroll());
		System.out.println("Pagamento realizado no dia "+dept.getPayDay());
		System.out.println("Funcionários:");
		for(Employee d: dept.getEmployee()) {
			// Alternativa2 System.out.println(((Department) dept.getEmployee()).getName());
			System.out.println(d.getName());
		}
		System.out.println("Para dúvidas favor entrar em contato: " + dept.getAdress().getEmail());
		
	}

}
