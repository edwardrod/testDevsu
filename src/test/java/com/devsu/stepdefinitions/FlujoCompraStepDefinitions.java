package com.devsu.stepdefinitions;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import com.devsu.hooks.AbrirNavegador;
import com.devsu.questions.ConfirmacionCompra;
import com.devsu.tasks.AgregarProducto;
import com.devsu.tasks.FinalizarCompra;
import com.devsu.utils.Constantes;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.ensure.Ensure;

public class FlujoCompraStepDefinitions {

    @Given("el usuario accede al catalogo de productos en Demoblaze")
    public void usuarioAccedeAlCatalogo() {
        OnStage.theActorCalled(Constantes.Actor).attemptsTo(
            AbrirNavegador.abrirUrl(Constantes.URL)
        );
    }

    @When("selecciona el producto {string} y lo agrega al carrito")
    public void seleccionaProductoYAgregaAlCarrito(String producto) {
        theActorInTheSpotlight().attemptsTo(
            AgregarProducto.alCarrito(producto)
        );
    }


    @And("va al carrito e inicia el proceso de compra diligenciando el formulario con los datos:")
    public void iniciaProcesoCompraConDatos(DataTable datos) {
        java.util.Map<String, String> formulario = datos.asMap(String.class, String.class);

        theActorInTheSpotlight().attemptsTo(
            FinalizarCompra.llenarFormularioPago(
                formulario.get("Nombre"),
                formulario.get("Pais"),
                formulario.get("Ciudad"),
                formulario.get("Tarjeta"),
                formulario.get("Mes"),
                formulario.get("Anno")
            )
        );
    }

    @Then("el sistema presenta un mensaje de confirmacion exitoso")
    public void sistemaPresientaMensajeConfirmacion() {
        Ensure.that(theActorInTheSpotlight().asksFor(ConfirmacionCompra.mensaje()))
            .isEqualTo(Constantes.MENSAJE_CONFIRMACION_DE_COMPRA);
    }

}
