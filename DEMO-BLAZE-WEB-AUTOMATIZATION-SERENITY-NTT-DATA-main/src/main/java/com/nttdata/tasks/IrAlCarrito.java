

package com.nttdata.tasks;

import com.nttdata.pages.ProductPage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

@AllArgsConstructor
public class IrAlCarrito implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductPage.BTN_CART)
        );
    }

    public static IrAlCarrito deCompras() {
        return new IrAlCarrito();
    }
}