package com.choucair.questions;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class MensajeRegistro implements Question<String> {

    private final Target elemento;

    public MensajeRegistro(Target elemento) {
        this.elemento = elemento;
    }

    public static MensajeRegistro es(Target elemento) {
        return new MensajeRegistro(elemento);
    }

    @Override
    public String answeredBy(Actor actor) {
        // devuelve el texto del elemento en pantalla
        return elemento.resolveFor(actor).getText();
    }
}
