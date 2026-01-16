package com.choucair.utils;

import com.choucair.models.RegistroDatos;
import io.cucumber.java.DataTableType;

import java.util.Map;

public class DataTableTypeDefinitions {

    @DataTableType
    public RegistroDatos convert(Map<String, String> entry) {
        return new RegistroDatos(
                entry.get("nombre"),
                entry.get("apellido"),
                entry.get("correo"),
                entry.get("compania"),
                entry.get("contrasena")
        );
    }
}
