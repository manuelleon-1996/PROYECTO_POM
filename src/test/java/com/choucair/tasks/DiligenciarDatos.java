package com.choucair.tasks;

import com.choucair.models.RegistroDatos;
import com.choucair.pages.PageRegister;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import com.choucair.utils.AuxiliarUI;

public class DiligenciarDatos implements Task {

    private final RegistroDatos datos;

    public DiligenciarDatos(RegistroDatos datos) {
        this.datos = datos;
    }

    public static DiligenciarDatos con(RegistroDatos datos) {
        return instrumented(DiligenciarDatos.class, datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        AuxiliarUI.write(actor, PageRegister.TX_NOMBRE, datos.getNombre(), " tx de primer nombre");
        AuxiliarUI.write(actor, PageRegister.TX_APELLIDO, datos.getApellido(), "tx de apellido");
        AuxiliarUI.write(actor, PageRegister.TX_CORREO, datos.getCorreo(), "tx de correo");
        AuxiliarUI.write(actor, PageRegister.TX_COMPANIA, datos.getCompania(), "tx de compañia");
        AuxiliarUI.write(actor, PageRegister.TX_CONTRASENA, datos.getContrasena(), "tx de contraseña");
        AuxiliarUI.write(actor, PageRegister.TX_SEGUNDA_CONTRASENA, datos.getContrasena(), "tx de segunda contraseña");
        //AuxiliarUI.clickElemento(actor, PageRegister.BT_REGISTRO, "botón de registro");
        AuxiliarUI.waitElemento(actor, PageRegister.BT_REGISTRO, 10, "botón de registro exitoso");
        String texto = AuxiliarUI.getTexto(actor, PageRegister.BT_REGISTRO, 10, "texto de botón de registro");
        String tex = "";
    }
//----------------------------------------------------------------------------------------------------------------------
}
