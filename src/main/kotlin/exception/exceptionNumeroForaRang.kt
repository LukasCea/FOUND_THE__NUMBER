package exception

class exceptionNumeroForaRang: Exception {
    constructor(): this("Numero fuera de rango pon un numero del 1 al 100")
    constructor(missatge: String): super(missatge)
}