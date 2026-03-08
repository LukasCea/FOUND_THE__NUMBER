package controller

import exception.exceptionNoNumeroValido
import exception.exceptionNumeroForaRang
import model.EsdevinarNumero
import org.example.*

private var esdevinarNumero = EsdevinarNumero()
fun adivinarNumero(numeroIntroducido: Int?): String {
    var resposta: String
        try {
            resposta = esdevinarNumero.endevinarNumero(numeroIntroducido)
        }catch (e: exceptionNumeroForaRang){
            resposta = "$RED_BOLD ERROR: ${e.message.toString()} $RESET"
        }catch (e: exceptionNoNumeroValido){
            resposta = "$RED_BOLD ERROR: ${e.message.toString()} $RESET"
        }
    return resposta
}
