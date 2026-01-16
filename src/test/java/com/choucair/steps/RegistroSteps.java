package com.choucair.steps;

import com.choucair.models.RegistroDatos;
import com.choucair.pages.PageRegister;
import com.choucair.questions.MensajeRegistro;
import com.choucair.tasks.AbrirPagina;
import com.choucair.tasks.DiligenciarDatos;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.core.IsEqual.equalTo;

public class RegistroSteps {

    @Managed(driver = "chrome")
    WebDriver driver;

    Actor actor = Actor.named("QA Tester");

    @Before
    public void preparar() {
        actor.can(BrowseTheWeb.with(driver));
    }

    @Dado("que el usuario ingresa al home de nopEcommerce y va a la opcion de registro")
    public void que_el_usuario_ingresa_al_home_de_nop_ecommerce_y_va_a_la_opcion_de_registro() {
        actor.attemptsTo(
                AbrirPagina.en("https://demo.nopcommerce.com/register")
        );
    }
    @Cuando("diligencia todos los datos de registro.")
    public void diligencia_todos_los_datos_de_registro(List<RegistroDatos> datos) {
        RegistroDatos registro = datos.get(0);

        actor.attemptsTo(
                DiligenciarDatos.con(registro)
        );

    }
    @Entonces("debería poder ver un mensaje de registro exitoso.")
    public void debería_poder_ver_un_mensaje_de_registro_exitoso() {
        actor.should(
                seeThat(
                        MensajeRegistro.es(PageRegister.BT_REGISTRO),
                        equalTo("REGISTER")
                )
        );
    }


}

