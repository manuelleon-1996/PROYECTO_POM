#language: es

@test
Característica: Registro exitoso de cliente en nopEcommerce

  Yo, como usuario de la pagina de Utest, necesito registrarme para adquirir nuevas habilidades
  y conocimientos en testing.

  Escenario: El usuario deberia poder ver un mensaje de registro exitoso al llenar el formulario de registro.

    Dado que el usuario ingresa al home de nopEcommerce y va a la opcion de registro
    Cuando diligencia todos los datos de registro.
      | nombre    | apellido  | correo                 | compania    | contrasena |
      | Manuel    | leon      |leonba002@gmail.com  | davivienda  | Cambio1a   |
    Entonces debería poder ver un mensaje de registro exitoso.
