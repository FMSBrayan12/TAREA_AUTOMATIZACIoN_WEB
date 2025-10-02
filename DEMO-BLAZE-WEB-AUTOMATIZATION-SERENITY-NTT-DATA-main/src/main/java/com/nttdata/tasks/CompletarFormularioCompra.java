package com.nttdata.tasks;


import com.nttdata.pages.PurchasePage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

@AllArgsConstructor
public class CompletarFormularioCompra implements Task {

    private final String nombre;
    private final String pais;
    private final String ciudad;
    private final String tarjeta;
    private final String mes;
    private final String anio;

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(PurchasePage.INP_NAME),
                Enter.theValue(pais).into(PurchasePage.INP_COUNTRY),
                Enter.theValue(ciudad).into(PurchasePage.INP_CITY),
                Enter.theValue(tarjeta).into(PurchasePage.INP_CARD),
                Enter.theValue(mes).into(PurchasePage.INP_MONTH),
                Enter.theValue(anio).into(PurchasePage.INP_YEAR),
                Click.on(PurchasePage.BTN_PURCHASE)
        );
    }

    public static CompletarFormularioCompra conDatos(String nombre, String pais, String ciudad,
                                                     String tarjeta, String mes, String anio) {
        return new CompletarFormularioCompra(nombre, pais, ciudad, tarjeta, mes, anio);
    }
}
