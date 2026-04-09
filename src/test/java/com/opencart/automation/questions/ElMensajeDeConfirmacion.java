package com.opencart.automation.questions;

import com.opencart.automation.userinterfaces.CheckoutPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class ElMensajeDeConfirmacion {
    public static Question<String> es() {
        // Quitamos la palabra 'Actor' y dejamos solo 'actor' en minúscula
        return actor -> Text.of(CheckoutPage.MENSAJE_CONFIRMACION).answeredBy(actor);
    }
    public class CheckoutPage {
        // Agrega esta línea exactamente así:
        public static final Target MENSAJE_CONFIRMACION = Target.the("Mensaje de orden exitosa")
                .locatedBy("//div[@id='content']/h1");
    }
}