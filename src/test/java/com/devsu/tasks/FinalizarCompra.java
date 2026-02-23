package com.devsu.tasks;

import com.devsu.ui.PaginaCarrito;
import com.devsu.ui.PaginaInicioProductos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class FinalizarCompra implements Task {

	private final String nombre;
	private final String pais;
	private final String ciudad;
	private final String tarjeta;
	private final String mes;
	private final String anno;

	public FinalizarCompra(String nombre, String pais, String ciudad, String tarjeta, String mes, String anno) {
		this.nombre = nombre;
		this.pais = pais;
		this.ciudad = ciudad;
		this.tarjeta = tarjeta;
		this.mes = mes;
		this.anno = anno;
	}

	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(PaginaInicioProductos.BOTON_CARRITO, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
				Click.on(PaginaInicioProductos.BOTON_CARRITO),
				WaitUntil.the(PaginaCarrito.BOTON_REALIZAR_ORDEN, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
				Click.on(PaginaCarrito.BOTON_REALIZAR_ORDEN),
				WaitUntil.the(PaginaCarrito.CAMPO_NOMBRE, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
				Enter.theValue(nombre).into(PaginaCarrito.CAMPO_NOMBRE),
				Enter.theValue(pais).into(PaginaCarrito.CAMPO_PAIS),
				Enter.theValue(ciudad).into(PaginaCarrito.CAMPO_CIUDAD),
				Enter.theValue(tarjeta).into(PaginaCarrito.CAMPO_NUMERO_TARJETA_CREDITO),
				Enter.theValue(mes).into(PaginaCarrito.CAMPO_MES_TC),
				Enter.theValue(anno).into(PaginaCarrito.CAMPO_ANO_TC),
				Click.on(PaginaCarrito.BOTON_COMPRAR)
		);
	}

	public static FinalizarCompra llenarFormularioPago(String nombre, String pais, String ciudad, String tarjeta, String mes, String anno) {
		return Tasks.instrumented(FinalizarCompra.class, nombre, pais, ciudad, tarjeta, mes, anno);
	}
}
