package com.devsu.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCarrito {

        public static final Target BOTON_REALIZAR_ORDEN = Target.the("Boton Realizar Orden")
            .locatedBy("//button[contains(text(), 'Place Order')]");

        public static final Target CAMPO_NOMBRE = Target.the("Campo Nombre")
            .locatedBy("#name");

        public static final Target CAMPO_PAIS = Target.the("Campo Pais")
            .locatedBy("#country");

        public static final Target CAMPO_CIUDAD = Target.the("Campo Ciudad")
            .locatedBy("#city");

        public static final Target CAMPO_NUMERO_TARJETA_CREDITO = Target.the("Campo Numero Tarjeta de Credito")
            .locatedBy("#card");

        public static final Target CAMPO_MES_TC = Target.the("Campo Mes Tarjeta de Credito")
            .locatedBy("#month");

        public static final Target CAMPO_ANO_TC = Target.the("Campo Ano Tarjeta de Credito")
            .locatedBy("#year");   
    
        public static final Target BOTON_COMPRAR = Target.the("Boton Comprar")
            .locatedBy("//button[contains(text(), 'Purchase')]");   
        
        public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación de compra")
			.locatedBy("//div[contains(@class,'sweet-alert') and contains(@class,'visible')]//h2");

}
