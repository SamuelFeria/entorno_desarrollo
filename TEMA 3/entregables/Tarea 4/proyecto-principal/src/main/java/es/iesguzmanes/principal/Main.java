package es.iesguzmanes.principal;

import es.iesguzmanes.utiles.Calculadora;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
	 private static final Logger logger = LogManager.getLogger(Main.class);
	 
	public static void main(String[] args) {
		
		 int resultado = Calculadora.sumar(2, 3);
	        logger.info("El resultado de sumar(2, 3) es {}", resultado);

	        logger.error("Este es un error provocado a propósito");
	}

}
