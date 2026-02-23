package com.devsu.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class AceptarAlerta implements Interaction {

    public static AceptarAlerta aceptar() {
        return Tasks.instrumented(AceptarAlerta.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            BrowseTheWeb.as(actor).getDriver().switchTo().alert().accept();
        } catch (Exception e) {
        }
    }
}
