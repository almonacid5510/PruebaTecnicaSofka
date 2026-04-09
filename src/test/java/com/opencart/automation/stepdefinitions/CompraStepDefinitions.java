package com.opencart.automation.stepdefinitions;

import com.opencart.automation.tasks.FinalizarCompra;
import com.opencart.automation.tasks.AgregarAlCarrito;
import com.opencart.automation.userinterfaces.CheckoutPage;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

// Estos imports son críticos para que el 'seeThat' y el 'isVisible' funcionen
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.containsString;

public class CompraStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario abre la página de OpenCart")
    public void abrirPaginaOpenCart() {
        theActorCalled("Juan Almonacid").wasAbleTo(
                Open.url("http://opencart.abstracta.us/")
        );
    }

    @Cuando("agrega {string} al carrito")
    public void agregarAlCarrito(String producto) {
        theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(producto)
        );
    }

    @Y("procede al checkout completando los datos de invitado")
    public void completarCheckout() {
        theActorInTheSpotlight().attemptsTo(
                FinalizarCompra.enLaTienda()
        );
    }

    @Entonces("debería ver el mensaje de confirmación {string}")
    public void verificarConfirmacion(String mensajeEsperado) {
        // 1. Forzamos una espera a que el título o un elemento de la página de éxito aparezca
        // Esto evita que lea el texto de la página anterior
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CheckoutPage.MENSAJE_CONFIRMACION, isVisible())
                        .forNoMoreThan(30).seconds()
        );

        theActorInTheSpotlight().should(
                seeThat("El mensaje de éxito final",
                        actor -> CheckoutPage.MENSAJE_CONFIRMACION.resolveFor(actor).getText(),
                        containsString(mensajeEsperado))
        );
    }
}