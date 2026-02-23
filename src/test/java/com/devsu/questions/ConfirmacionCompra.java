package com.devsu.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import com.devsu.ui.PaginaCarrito;

public class ConfirmacionCompra implements Question<String> {

	@Override
	public String answeredBy(Actor actor) {
		return Text.of(PaginaCarrito.MENSAJE_CONFIRMACION).answeredBy(actor);
	}

	public static ConfirmacionCompra mensaje() {
		return new ConfirmacionCompra();
	}
}
