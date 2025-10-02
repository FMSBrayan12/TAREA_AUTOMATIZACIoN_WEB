

package com.nttdata.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class CartPage extends PageObject {

    public static final Target BTN_PLACE_ORDER = Target.the("Botón Place Order")
            .located(By.xpath("//button[text()='Place Order']"));
}
