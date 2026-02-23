package com.devsu.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import com.devsu.ui.PaginaDetalleProducto;
import com.devsu.ui.PaginaInicioProductos;
import com.devsu.interactions.AceptarAlerta;
import com.devsu.utils.ProductTargetFactory;

public class AgregarProducto implements Task {

	private final String producto;

	public AgregarProducto(String producto) {
		this.producto = producto;
	}

	@Override
	public <T extends Actor> void performAs(T actor) {
		Target productoTarget = ProductTargetFactory.forProduct(actor, producto);

		actor.attemptsTo(
				WaitUntil.the(productoTarget, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
				Click.on(productoTarget),
				WaitUntil.the(PaginaDetalleProducto.BOTON_AGREGAR_AL_CARRITO, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
				Click.on(PaginaDetalleProducto.BOTON_AGREGAR_AL_CARRITO),
				AceptarAlerta.aceptar(),
				WaitUntil.the(PaginaInicioProductos.BOTON_HOME, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
				Click.on(PaginaInicioProductos.BOTON_HOME)
		);
	}

	public static AgregarProducto alCarrito(String producto) {
		return Tasks.instrumented(AgregarProducto.class, producto);
	}
}
