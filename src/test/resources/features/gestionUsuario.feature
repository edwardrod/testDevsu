Feature: Habilitar y validar el acceso de usuarios mediante registro y autenticación

Background:
  * url 'https://api.demoblaze.com'

@Signup
Scenario Outline: Crear una cuenta de usuario exitosamente
  Given path 'signup'
  * def usuarioRandom = 'test' + (100 + Math.floor(Math.random() * 900000))
  And request { username: '#(usuarioRandom)', password: '<contrasena>' }
  When method post
  Then status <codigo_respuesta_signup>

Examples:
  | contrasena | codigo_respuesta_signup |
  | dGVzdA==   | 200                     |

@Signup
Scenario Outline: Validar la regla de usuario existente al crear cuenta
  Given path 'signup'
  And request { username: '<usuario>', password: '<contrasena>' }
  When method post
  Then status <codigo_respuesta_signup>
  And match response.errorMessage == '<mensaje_respuesta_signup>'

Examples:
  | usuario | contrasena | codigo_respuesta_signup | mensaje_respuesta_signup   |
  | test1   | dGVzdA==   | 200                     | This user already exist. |

@Login
Scenario Outline: Iniciar sesión con credenciales válidas
  Given path 'login'
  And request { username: '<usuario>', password: '<contrasena>' }
  When method post
  Then status <codigo_http>
  And match response contains '<respuesta_esperada>'

Examples:
  | usuario | contrasena | codigo_http | respuesta_esperada |
  | test    | dGVzdA==   | 200         | Auth_token:        |

@Login
Scenario Outline: Iniciar sesión con credenciales inválidas
  Given path 'login'
  And request { username: '<usuario>', password: '<contrasena>' }
  When method post
  Then status <codigo_http>
  And match response.errorMessage == '<mensaje_error>'

Examples:
  | usuario | contrasena   | codigo_http | mensaje_error    |
  | test    | cGFzc3cwcmQ= | 200         | Wrong password.  |
 