

package com.nttdata.questions;

import com.nttdata.pages.PurchasePage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

@AllArgsConstructor
public class PurchaseQuestion implements Question<String> {

    private final Target item;

    public static PurchaseQuestion mensajeConfirmacion(Target item) {
        return new PurchaseQuestion(item);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(item).answeredBy(actor);
    }
}