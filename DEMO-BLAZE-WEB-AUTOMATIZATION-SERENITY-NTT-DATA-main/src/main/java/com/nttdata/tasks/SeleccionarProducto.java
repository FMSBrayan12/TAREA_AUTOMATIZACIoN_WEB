package com.nttdata.tasks;

import com.nttdata.pages.HomePage;
import com.nttdata.pages.ProductPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class SeleccionarProducto implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.PRIMER_PRODUCTO, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(HomePage.PRIMER_PRODUCTO)
        );

        // Pausa para evitar StaleElementReferenceException
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        actor.attemptsTo(
                Click.on(HomePage.PRIMER_PRODUCTO),
                // Esperar a que aparezca el botón "Add to cart" en la nueva página
                WaitUntil.the(ProductPage.BTN_ADD_TO_CART, isVisible()).forNoMoreThan(10).seconds()
        );
    }

    public static SeleccionarProducto delaLista() {
        return new SeleccionarProducto();
    }
}





