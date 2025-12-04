package com.empresa.curso.ejerciciosbasicos.banco;

public class Banco {

	public static void main(String[] args) {
		
		// 3 objetos CuentaBanco distintos
		CuentaBanco Ob1 = new CuentaBanco("Juan Pérez", "001-12345-67", 5000, "Corriente");
		CuentaBanco Ob2 = new CuentaBanco("María García", "002-98765-43", 10000, "Ahorro");
		CuentaBanco Ob3 = new CuentaBanco("Carlos López", "003-55555-88", 2500, "Nómina");
	
		//Transferencias entre cuentas
		Ob1.transferirA(Ob3, 500);
		Ob3.transferirA(Ob2, 20000);
		CuentaBanco.setEntidad("CaixaBank");

		System.out.println("Saldo de " + Ob1.getTitular() + ": " + Ob1.getSaldo());
		System.out.println("Saldo de " + Ob2.getTitular() + ": " + Ob2.getSaldo());
		System.out.println("Saldo de " + Ob3.getTitular() + ": " + Ob3.getSaldo());
	}

}
