

package com.nttdata.stepDefinitions;

import com.nttdata.pages.PurchasePage;
import com.nttdata.questions.PurchaseQuestion;
import com.nttdata.tasks.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.containsString;

public class CompraProductoStepDefinition {


    @When("selecciona un producto de la lista")
    public void seleccionaUnProductoDeLaLista() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SeleccionarProducto.delaLista()
        );
    }

    @When("añade el producto al carrito")
    public void anadeElProductoAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.yConfirmar()
        );
    }

    @When("va al carrito de compras")
    public void vaAlCarritoDeCompras() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IrAlCarrito.deCompras()
        );
    }

    @When("selecciona Place Order")
    public void seleccionaPlaceOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SeleccionarPlaceOrder.paraComprar()
        );
    }

    @When("completa el formulario de compra con nombre {string}, país {string}, ciudad {string}, tarjeta {string}, mes {string} y año {string}")
    public void completaElFormularioDeCompra(String nombre, String pais, String ciudad, String tarjeta, String mes, String anio) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletarFormularioCompra.conDatos(nombre, pais, ciudad, tarjeta, mes, anio)
        );
    }

    @When("hace clic en el botón Purchase")
    public void haceClicEnElBotonPurchase() {
        // Ya se hace click en Purchase dentro de CompletarFormularioCompra
    }

    @Then("se muestra el mensaje de confirmación {string}")
    public void seMuestraElMensajeDeConfirmacion(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(PurchaseQuestion.mensajeConfirmacion(PurchasePage.MSG_CONFIRMACION),
                        containsString(mensajeEsperado))
        );
    }
}
