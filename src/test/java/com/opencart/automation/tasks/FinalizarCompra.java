package com.opencart.automation.tasks;

import com.opencart.automation.userinterfaces.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FinalizarCompra implements Task {

    public static FinalizarCompra enLaTienda() {
        return instrumented(FinalizarCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // --- PASO 0: IR AL CHECKOUT ---
                // Abrimos el mini-carrito arriba a la derecha
                WaitUntil.the(CheckoutPage.BOTON_CARRITO_TOTAL, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.BOTON_CARRITO_TOTAL),

                // Clic en el link "Checkout" que aparece en el desplegable
                WaitUntil.the(CheckoutPage.LINK_CHECKOUT, isVisible()).forNoMoreThan(5).seconds(),
                Click.on(CheckoutPage.LINK_CHECKOUT),

                // --- PASO 1: OPCIONES DE CUENTA (INVITADO) ---
                // Esperamos a que cargue la página de checkout y seleccionamos Guest
                WaitUntil.the(CheckoutPage.RADIO_GUEST, isClickable()).forNoMoreThan(15).seconds(),
                Click.on(CheckoutPage.RADIO_GUEST),

                // Clic en Continuar para que se desplieguen los campos del formulario
                Click.on(CheckoutPage.BOTON_CONTINUE_STEP_1),

                // --- PASO 2: DATOS DE FACTURACIÓN ---
                // Esperamos a que el primer campo sea visible antes de escribir
                WaitUntil.the(CheckoutPage.INPUT_FIRSTNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue("Juan").into(CheckoutPage.INPUT_FIRSTNAME),
                Enter.theValue("Almonacid").into(CheckoutPage.INPUT_LASTNAME),
                Enter.theValue("juan.test" + System.currentTimeMillis() + "@mail.com").into(CheckoutPage.INPUT_EMAIL), // Email dinámico para evitar errores de duplicados
                Enter.theValue("3001234567").into(CheckoutPage.INPUT_TELEPHONE),
                Enter.theValue("Calle Falsa 123").into(CheckoutPage.INPUT_ADDRESS),
                Enter.theValue("Bogota").into(CheckoutPage.INPUT_CITY),
                Enter.theValue("110111").into(CheckoutPage.INPUT_POSTCODE),

                // Selección de País
                SelectFromOptions.byVisibleText("Colombia").from(CheckoutPage.SELECT_COUNTRY),

                // ESPERA CRÍTICA: La región tarda en cargar vía AJAX tras elegir el país
                WaitUntil.the(CheckoutPage.SELECT_ZONE, isClickable()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText("Bogota D.C.").from(CheckoutPage.SELECT_ZONE),

                Click.on(CheckoutPage.BOTON_CONTINUE_GUEST),

                // --- PASO 3: MÉTODO DE ENVÍO ---
                WaitUntil.the(CheckoutPage.BOTON_CONTINUE_SHIPPING, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.BOTON_CONTINUE_SHIPPING),

                // --- PASO 4: MÉTODO DE PAGO ---
                WaitUntil.the(CheckoutPage.CHECK_TERMS, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.CHECK_TERMS),
                Click.on(CheckoutPage.BOTON_CONTINUE_PAYMENT),

                // --- PASO FINAL: CONFIRMAR ---
                WaitUntil.the(CheckoutPage.BOTON_CONFIRM, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.BOTON_CONFIRM)
        );
    }
}