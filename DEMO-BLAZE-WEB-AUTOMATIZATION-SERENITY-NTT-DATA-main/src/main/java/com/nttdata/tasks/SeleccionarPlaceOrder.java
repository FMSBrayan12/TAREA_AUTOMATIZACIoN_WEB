

package com.nttdata.tasks;

import com.nttdata.pages.CartPage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

@AllArgsConstructor
public class SeleccionarPlaceOrder implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.BTN_PLACE_ORDER, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CartPage.BTN_PLACE_ORDER)
        );
    }

    public static SeleccionarPlaceOrder paraComprar() {
        return new SeleccionarPlaceOrder();
    }
}
