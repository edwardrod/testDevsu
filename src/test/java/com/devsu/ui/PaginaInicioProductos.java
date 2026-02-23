package com.devsu.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaInicioProductos {

    public static final Target PRODUCTO_SAMSUNG_S6 = Target.the("Producto Samsung Galaxy S6")
            .locatedBy("//a[contains(text(), 'Samsung galaxy s6')]");

    public static final Target PRODUCTO_NEXUS_6 = Target.the("Producto Nexus 6")
            .locatedBy("//a[contains(text(), 'Nexus 6')]");

    public static final Target BOTON_CARRITO = Target.the("Botón Carrito")
            .locatedBy("//a[contains(text(), 'Cart')]");

    public static final Target BOTON_HOME = Target.the("Botón Home")
            .locatedBy("//a[@class='nav-link' and @href='index.html']");        
}
