package com.devsu.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaDetalleProducto {

    public static final Target BOTON_AGREGAR_AL_CARRITO = Target.the("Boton Agregar al Carrito")
            .locatedBy("//a[contains(text(), 'Add to cart')]");
}
