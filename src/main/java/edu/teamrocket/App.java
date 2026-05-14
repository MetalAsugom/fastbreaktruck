package edu.teamrocket;

import edu.teamrocket.behaviour.FastBreakTruck;
import edu.teamrocket.domain.Desayuno;

public class App {

	public static void main(String[] args) {

		/**
		 * Desayuno Eyeholes
		 */

		Desayuno eyeDes = FastBreakTruck.prepararEyeHoles();
		System.out.println("\nNo abras la caja de Eyeholes!");
		eyeDes.mostrarItems();
		System.out.print("Precio pedido: " + eyeDes.getCoste());

		/**
		 * Desayuno Smiggles
		 */
		
		Desayuno smigDes = FastBreakTruck.prepararSmiggles();
		System.out.println("\nSmiggles per als nins!");
		smigDes.mostrarItems();
		System.out.print("Precio pedido: " + smigDes.getCoste());

		/**
		 * Plumbus
		 */
	}
}
