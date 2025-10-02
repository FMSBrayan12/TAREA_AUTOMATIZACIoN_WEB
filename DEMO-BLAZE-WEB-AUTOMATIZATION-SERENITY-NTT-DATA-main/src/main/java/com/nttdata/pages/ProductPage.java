

package com.nttdata.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class ProductPage extends PageObject {



    public static final Target BTN_ADD_TO_CART = Target.the("Botón para añadir al carrito")
            .located(By.xpath("//a[text()='Add to cart']"));

    public static final Target BTN_CART = Target.the("Botón del carrito de compras")
            .located(By.id("cartur"));
}
