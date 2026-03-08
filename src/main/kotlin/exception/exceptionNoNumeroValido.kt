package exception

import java.lang.Exception

class exceptionNoNumeroValido: Exception {
    constructor(): this("Numero introducido no es un numero valido, pon un numero del 1 al 100")
    constructor(missatge: String): super(missatge)
}