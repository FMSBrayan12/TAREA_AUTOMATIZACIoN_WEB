

package com.nttdata.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class PurchasePage extends PageObject {

    public static final Target INP_NAME = Target.the("Campo de texto para el nombre")
            .located(By.id("name"));

    public static final Target INP_COUNTRY = Target.the("Campo de texto para el país")
            .located(By.id("country"));

    public static final Target INP_CITY = Target.the("Campo de texto para la ciudad")
            .located(By.id("city"));

    public static final Target INP_CARD = Target.the("Campo de texto para la tarjeta")
            .located(By.id("card"));

    public static final Target INP_MONTH = Target.the("Campo de texto para el mes")
            .located(By.id("month"));

    public static final Target INP_YEAR = Target.the("Campo de texto para el año")
            .located(By.id("year"));

    public static final Target BTN_PURCHASE = Target.the("Botón Purchase")
            .located(By.xpath("//button[text()='Purchase']"));

    public static final Target MSG_CONFIRMACION = Target.the("Mensaje de confirmación de compra")
            .located(By.xpath("//h2[text()='Thank you for your purchase!']"));
}
