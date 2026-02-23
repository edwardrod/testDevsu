package com.devsu.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductTargetFactory {

    public static Target forProduct(Actor actor, String producto) {
        if (producto == null) {
            return Target.the("Producto desconocido").locatedBy("//a[contains(@class,'hrefch')]");
        }

        String xpath = "//a[contains(text(), '" + producto + "')]";
        try {
            int found = BrowseTheWeb.as(actor).getDriver().findElements(By.xpath(xpath)).size();
            if (found == 0) {
                throw new RuntimeException("Producto no encontrado: " + producto);
            }
        } catch (RuntimeException re) {
            throw re;
        } catch (Exception e) {
            throw new RuntimeException("Error verificando producto: " + producto, e);
        }

        return Target.the("Producto: " + producto).locatedBy(xpath);
    }
}
