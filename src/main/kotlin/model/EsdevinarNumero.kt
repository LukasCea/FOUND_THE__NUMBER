package model

import exception.exceptionNumeroForaRang

class EsdevinarNumero {
    private val numeroAEndevinar: Int
    private var videsRestants: Int
    private var numeroAccertado: Boolean
    constructor() {
            this.numeroAEndevinar = (0..100).random()
            this.videsRestants = 5
            this.numeroAccertado = false
    }

    fun endevinarNumero(numeroIntroducido: Int): String {
        if (numeroIntroducido !in 0..100) {
            throw exceptionNumeroForaRang()
        }else {
            if (numeroIntroducido == numeroAEndevinar) {
                this.numeroAccertado = true
                return "Has acertado! El numero era $numeroAEndevinar"
            } else if (numeroIntroducido < numeroAEndevinar) {
                this.videsRestants--
                return "Estas por debajo, te quedan $videsRestants intentos"
            } else {
                this.videsRestants--
                return "Estas por encima, te quedan $videsRestants intentos"
            }
        }
    }

    fun getNumeroAEndevinar(): Int {
        return this.numeroAEndevinar
    }

    fun getNumeroAccertado(): Boolean {
        return this.numeroAccertado
    }

    fun getVidesRestants(): Int {
        return this.videsRestants
    }
}