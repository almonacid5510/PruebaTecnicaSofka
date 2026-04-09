package com.opencart.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {
    // El buscador de la página
    public static final Target SEARCH_INPUT = Target.the("Campo de búsqueda")
            .located(By.name("search"));

    public static final Target SEARCH_BUTTON = Target.the("Botón de búsqueda")
            .locatedBy(".btn-default.btn-lg");

    // El botón de "Add to Cart" del primer resultado que aparezca
    public static final Target ADD_TO_CART_BUTTON = Target.the("Botón agregar al carrito")
            .locatedBy("(//button[contains(@onclick, 'cart.add')])[1]");
}