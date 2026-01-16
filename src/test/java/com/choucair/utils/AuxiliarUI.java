package com.choucair.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.TimeoutException;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AuxiliarUI {
    //----------------------------------------------------------------------------------------------------------------------
    public static  <T extends Actor> void clickElemento(T actor, Target boton, String descripcionBoton) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(boton, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(boton)
            );
        } catch (TimeoutException e) {
            throw new RuntimeException("No se pudo hacer clic en " + descripcionBoton + " porque no apareció en el tiempo esperado.", e);
        }
    }
    //----------------------------------------------------------------------------------------------------------------------
    public static <T extends Actor> void write(T actor, Target campo, String valor, String descripcionCampo) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(campo, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(valor).into(campo)
            );
        } catch (TimeoutException e) {
            throw new RuntimeException("No se presentó el campo para " + descripcionCampo + " en el tiempo esperado.", e);
        }
    }
    //----------------------------------------------------------------------------------------------------------------------
    public static <T extends Actor> void waitElemento(T actor, Target elemento, int segundos, String descripcionElemento) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(elemento, isVisible()).forNoMoreThan(segundos).seconds()
            );
        } catch (TimeoutException e) {
            throw new RuntimeException(
                    "El elemento '" + descripcionElemento + "' no se hizo visible en " + segundos + " segundos.",
                    e
            );
        }
    }
    //----------------------------------------------------------------------------------------------------------------------
    public static <T extends Actor> String getTexto(T actor, Target elemento, int segundos, String descripcionElemento) {
        try {
            // Primero esperamos a que sea visible
            actor.attemptsTo(
                    WaitUntil.the(elemento, isVisible()).forNoMoreThan(segundos).seconds()
            );

            // Luego devolvemos el texto
            return elemento.resolveFor(actor).getText();

        } catch (TimeoutException e) {
            throw new RuntimeException(
                    "No se pudo obtener el texto de '" + descripcionElemento +
                            "' porque el elemento no fue visible en " + segundos + " segundos.",
                    e
            );
        } catch (Exception e) {
            throw new RuntimeException(
                    "Ocurrió un error inesperado al obtener el texto de '" + descripcionElemento + "'.",
                    e
            );
        }
    }

}
