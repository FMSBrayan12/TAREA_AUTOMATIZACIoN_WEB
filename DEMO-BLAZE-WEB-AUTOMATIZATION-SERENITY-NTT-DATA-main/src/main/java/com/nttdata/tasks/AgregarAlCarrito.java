package com.nttdata.tasks;


import com.nttdata.pages.ProductPage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

@AllArgsConstructor
public class AgregarAlCarrito implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ProductPage.BTN_ADD_TO_CART, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(ProductPage.BTN_ADD_TO_CART)
        );

        // Esperar y aceptar la alerta
        try {
            Thread.sleep(1000);
            actor.attemptsTo(
                    net.serenitybdd.screenplay.actions.Switch.toAlert().andAccept()
            );
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static AgregarAlCarrito yConfirmar() {
        return new AgregarAlCarrito();
    }
}
