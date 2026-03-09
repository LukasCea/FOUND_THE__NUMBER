package model
import exception.*
import kotlin.jvm.Throws

class EsdevinarNumero {
    private var numeroAEndevinar: Int
    private var videsRestants: Int
    private var numeroAccertado: Boolean
    private var numerosUtilitzats: MutableList<Int>
    constructor() {
            this.numeroAEndevinar = (0..100).random()
            this.videsRestants = 5
            this.numeroAccertado = false
            this.numerosUtilitzats = mutableListOf()
    }
    @Throws(exceptionNoNumeroValido::class, exceptionNumeroForaRang::class)
    fun endevinarNumero(numeroIntroducido: Int?): String {
        //Comprovar que el numero introducido es un numero valido y esta dentro del rango permitido, si no es asi se lanzan las excepciones correspondientes. Ademas se comprueba que el numero introducido no se ha introducido antes, si se ha introducido antes se le dice al usuario que pruebe con otro numero, si no se ha introducido antes se añade a la lista de numeros utilizados para futuras comprobaciones.
        if (numeroIntroducido == null) {
            throw exceptionNoNumeroValido()
        }else if (numeroIntroducido !in 0..100) {
            throw exceptionNumeroForaRang()
        }else{
            if (numerosUtilitzats.contains(numeroIntroducido)) {
                return "Ya has introducido este numero, prueba con otro"
            }else {
                numerosUtilitzats.add(numeroIntroducido) //Si no entra en ninguno de los otros else o if es porque el numero introducido es valido y no se ha introducido antes, por lo que se añade a la lista de numeros utilizados
            }
        }
        var resposta: String
       if (numeroIntroducido == this.numeroAEndevinar) {
           this.numeroAccertado = true
           resposta = "Has acertado! El numero era $numeroAEndevinar \n Joc Reiniciat! Torna a posar un numero o tanca la aplicacio"

           this.reiniciarPartida()
       } else if (numeroIntroducido < this.numeroAEndevinar) {
           if (this.videsRestants > 1) {
               this.videsRestants--
               resposta = "Estas por debajo, te quedan $videsRestants intentos"
           }else {
               resposta = "Has perdido! El numero era $numeroAEndevinar. \n Joc Reiniciat! Torna a posar un numero o tanca la aplicacio"
               this.reiniciarPartida()
           }
       } else {
           if (this.videsRestants > 1) {
               this.videsRestants--
               resposta = "Estas por encima, te quedan $videsRestants intentos"
           }else {
               resposta = "Has perdido! El numero era $numeroAEndevinar. \n Joc Reiniciat! Torna a posar un numero o tanca la aplicacio"
               this.reiniciarPartida()
           }
       }
    return resposta
}
    fun reiniciarPartida() {
        this.videsRestants = 5
        this.numeroAccertado = false
        this.numeroAEndevinar = (0..100).random()
        this.numerosUtilitzats = mutableListOf()
    }
    fun puntajePartida(): Int {
        return this.videsRestants * 200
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
    fun guardarPartidaAcabada(): EsdevinarNumero {
        val partidaGuardada = EsdevinarNumero()
        partidaGuardada.numeroAEndevinar = this.numeroAEndevinar
        partidaGuardada.videsRestants = this.videsRestants
        partidaGuardada.numeroAccertado = this.numeroAccertado
        partidaGuardada.numerosUtilitzats = this.numerosUtilitzats.toMutableList()
        return partidaGuardada
    }
}