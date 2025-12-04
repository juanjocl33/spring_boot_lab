package com.empresa.curso.ejerciciosbasicos.banco;


public class CuentaBanco {
	private String titular;
	private String numeroCuenta;
	private double saldo;
	private String tipo;
    //variable estática, tiene un valor común para todos los objetos, 
    //pero puede ser modificado
    private static String entidad = "BBVA";

	//CONSTRUCTOR, inicializa los atributos
	public CuentaBanco(String titular, String numeroCuenta, double saldo, String tipo) {
		this.titular = titular;
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.tipo = tipo;
	}

	//GETTERS Y SETTERS 
	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public static String getEntidad() {
		return entidad;
	}

	public static void setEntidad(String nuevaEntidad) {
		entidad = nuevaEntidad;
	}

	// Metodo transferir dinero
	public void transferirA(CuentaBanco destino, double transferencia) {
        //Verifica que el destino exista y no sea la misma cuenta
		if (destino == null || destino == this) {
			System.out.println("Tienes que elegir una cuenta destino válida");
		} else {
			if (transferencia <= 0) {
				System.out.println("La cantidad a transferir debe ser mayor que 0");
			} else {
                //Verifica que no envies más dinero del que tienes
				try	{
					if (this.getSaldo() >= transferencia) {
						this.setSaldo(this.getSaldo() - transferencia);
						destino.setSaldo(destino.getSaldo() + transferencia);
						System.out.println("Transferencia de " + transferencia + " de " + this.getTitular() + " a " + destino.getTitular());
					} else {
						throw new RuntimeException("Fondos insuficientes para transferir " + transferencia);
					}
				} catch (Exception e) {
					System.out.println("Nos quitan el pan");
				}
			}
		}
	}
}
