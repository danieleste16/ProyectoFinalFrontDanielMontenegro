Feature: Yo como usuario,
  quiero completar el formuario de utest.com
  y válidar el funcionaiento

  @RegisterUtest1
  Scenario Outline: Registrarse en UTest
    Given Accedo a la Pagina de UTest y hago clic en Join Now
    When Completo los campos de manera correcta <nombre> <apellido> <correo> <mes> <dia> <año> <codigoPostal> <pais>
    And Completo los campos de dispositivos de manera correcta <computador> <so> <idioma> <marcaCelular> <modelo> <osCelular>
    And Ingreso la contraseña, confirmo la contraseña y acepto los terminos <contrasena>
    Then Valido que se envie de manera correcta

    Examples:
      | nombre   | apellido     | correo                      | mes         | dia | año    | codigoPostal | pais    | computador | so           | idioma    | marcaCelular | modelo          | osCelular  | contrasena   |
      | 'Daniel' | 'Montenegro' | 'automationgft12@gmail.com' | 'September' | '3' | '1997' | '111632'     | 'Chile' | 'Jio OS'   | 'Jio OS 1.0' | 'English' | 'Apple'      | 'iPhone 15 Pro' | 'iOS 16.1' | 'QWEasd.654' |