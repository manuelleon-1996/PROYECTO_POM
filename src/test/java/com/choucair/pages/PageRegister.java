package com.choucair.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PageRegister {

    public static final Target TX_NOMBRE = Target.the("TX PRIMER NOMBRE").located(By.xpath("//input[contains(@id, 'FirstName')]"));

    public static final Target TX_APELLIDO = Target.the("TX APELLIDO").located(By.xpath("//input[contains(@id, 'LastName')]"));

    public static final Target TX_CORREO = Target.the("TX CORREO").located(By.xpath("//input[contains(@id, 'Email')]"));

    public static final Target TX_COMPANIA = Target.the("TX CORREO").located(By.xpath("//input[contains(@id, 'Company')]"));

    public static final Target TX_CONTRASENA = Target.the("TX DE PRIMERA CONTRASEÑA").located(By.xpath("//label[contains(text(), 'Password:')]//parent::div//child::input"));

    public static final Target TX_SEGUNDA_CONTRASENA = Target.the("TX DE SEGUNDA CONTRASEÑA").located(By.xpath("//label[contains(text(), 'Confirm password:')]//parent::div//child::input"));

    public static final Target BT_REGISTRO = Target.the("BT DE REGISTRO").located(By.xpath("//button[contains(@id, 'register-button')]"));

    //public static final Target  MSJ_REGISTRO_EXITOSO = Target.the("MSG DE REGISTRO EXITOSO").located(By.xpath("//div[contains(text(), 'Your registration completed')]"));
}
