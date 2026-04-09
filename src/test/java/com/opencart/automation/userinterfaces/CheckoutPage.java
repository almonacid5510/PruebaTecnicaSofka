package com.opencart.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage {
    public static final Target BOTON_CARRITO_TOTAL = Target.the("Botón del carrito")
            .located(By.id("cart-total"));
    public static final Target LINK_CHECKOUT = Target.the("Enlace de Checkout")
            .located(By.xpath("//strong[contains(.,'Checkout')]"));

    // Paso 1: Checkout Options
    public static final Target RADIO_GUEST = Target.the("Opción Invitado")
            .located(By.xpath("//input[@value='guest']"));
    public static final Target BOTON_CONTINUE_STEP_1 = Target.the("Continuar Paso 1")
            .located(By.id("button-account"));
    public static final Target BOTON_CHECKOUT = Target.the("Botón de Checkout")
            .locatedBy("//a[contains(text(),'Checkout')]");

    // Paso 2: Billing Details
    public static final Target INPUT_FIRSTNAME = Target.the("Nombre").located(By.id("input-payment-firstname"));
    public static final Target INPUT_LASTNAME = Target.the("Apellido").located(By.id("input-payment-lastname"));
    public static final Target INPUT_EMAIL = Target.the("Email").located(By.id("input-payment-email"));
    public static final Target INPUT_TELEPHONE = Target.the("Teléfono").located(By.id("input-payment-telephone"));
    public static final Target INPUT_ADDRESS = Target.the("Dirección").located(By.id("input-payment-address-1"));
    public static final Target INPUT_CITY = Target.the("Ciudad").located(By.id("input-payment-city"));
    public static final Target INPUT_POSTCODE = Target.the("Código Postal").located(By.id("input-payment-postcode"));
    public static final Target SELECT_COUNTRY = Target.the("País").located(By.id("input-payment-country"));
    public static final Target SELECT_ZONE = Target.the("Selector de región")
            .located(By.id("input-payment-zone")); // ID estándar en el checkout de OpenCart
    public static final Target BOTON_CONTINUE_GUEST = Target.the("Continuar Invitado").located(By.id("button-guest"));

    // Paso 3 & 4: Delivery & Method
    public static final Target BOTON_CONTINUE_SHIPPING = Target.the("Continuar Envío").located(By.id("button-shipping-method"));
    public static final Target CHECK_TERMS = Target.the("Aceptar Términos").located(By.name("agree"));
    public static final Target BOTON_CONTINUE_PAYMENT = Target.the("Continuar Pago").located(By.id("button-payment-method"));

    // Paso 5: Confirmación
    public static final Target BOTON_CONFIRM = Target.the("Confirmar Orden").located(By.id("button-confirm"));

    // Mensaje de éxito final (Indispensable para la Question)
    public static final Target MENSAJE_CONFIRMACION = Target.the("Mensaje de confirmación")
            .locatedBy("#content h1");
    // O también: //div[@id='content']/h1
}