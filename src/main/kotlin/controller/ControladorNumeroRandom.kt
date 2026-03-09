package controller

import exception.exceptionNoNumeroValido
import exception.exceptionNumeroForaRang
import model.EsdevinarNumero
import model.Jugador
import org.example.*
import java.io.File
import java.util.PriorityQueue
import java.io.*
var rankingUsuaris: PriorityQueue<Jugador> = importarRankingUsuari()
var jugadorActual: Jugador? = null

private fun importarRankingUsuari(): PriorityQueue<Jugador> {
    val fitxer = File("./files/rankingUsuaris.bin")
    if (!fitxer.exists() || fitxer.length() == 0L) {
        println("No s'han trobat jugadors o el fitxer està buit. Es crearà un nou fitxer.")
        return PriorityQueue<Jugador>() // Retorna una PriorityQueue vacía con el comparador adecuado
    }
    return try {
        ObjectInputStream(FileInputStream(fitxer)).use { ois ->
            ois.readObject() as PriorityQueue<Jugador>
        }
    } catch (e: ClassNotFoundException) {
        println("Error: Class of a serialized object cannot be found: ${e.message}")
        PriorityQueue<Jugador>()
    } catch (e: InvalidClassException) {
        println("Error: Something is wrong with a class used by deserialization: ${e.message}")
        PriorityQueue<Jugador>()
    } catch (e: StreamCorruptedException) {
        println("Error: Control information in the stream is inconsistent: ${e.message}")
        PriorityQueue<Jugador>()
    } catch (e: OptionalDataException) {
        println("Error: Primitive data was found in the stream instead of objects: ${e.message}")
        PriorityQueue<Jugador>()
    } catch (e: FileNotFoundException) {
        println("Error: The file does not exist or cannot be opened for reading: ${e.message}")
        PriorityQueue<Jugador>()
    } catch (e: SecurityException) {
        println("Error: Security manager denies read access to the file: ${e.message}")
        PriorityQueue<Jugador>()
    } catch (e: IOException) {
        println("Error al importar correus i contrasenyes: ${e.message}")
        PriorityQueue<Jugador>()
    }
}

private fun exportarRankingJugadors(rankingJugadors: PriorityQueue<Jugador>) {
    val fitxer = File("./files/rankingUsuaris.bin")
    try {
        ObjectOutputStream(FileOutputStream(fitxer)).use { oos -> oos.writeObject(rankingJugadors) }
    } catch (e: SecurityException) {
        println("Error: Untrusted subclass illegally overrides security-sensitive methods: ${e.message}")
    } catch (e: java.io.InvalidClassException) {
        println("Error: Something is wrong with a class used by serialization: ${e.message}")
    } catch (e: java.io.NotSerializableException) {
        println("Error: Some object to be serialized does not implement Serializable interface: ${e.message}")
    } catch (e: java.io.FileNotFoundException) {
        println("Error: The file cannot be created or opened for writing: ${e.message}")
    } catch (e: IOException) {
        println("Error al exportar el ranking: ${e.message}")
    }
}
private var esdevinarNumero = EsdevinarNumero()
fun respostaAdivinarNumero(numeroIntroducido: Int?): String {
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
fun comprovarUsuarioExiste(userTag:String): Boolean {
    var valid= false
    if (rankingUsuaris.isEmpty()){
        valid=true
    }else{
        var pos = 0
        while (pos < rankingUsuaris.size && !valid) {
            if (userTag == rankingUsuaris.elementAt(pos).getUserTag()) {
                valid = true
            }
            pos++
        }
    }
    return valid
}

fun comprovarUserTag(userTagIntroducido:String): Boolean{
    var userTagValido: Boolean
    if (userTagIntroducido.isNotBlank() && comprovarUsuarioExiste(userTagIntroducido)) {
        val jugadorNuevo = Jugador(userTagIntroducido, mutableListOf())
        rankingUsuaris.add(jugadorNuevo) // Agrega el nuevo jugador al ranking
        jugadorActual=jugadorNuevo // Establece el nuevo jugador como el jugador actual
        userTagValido=true
        exportarRankingJugadors(rankingUsuaris) // Exporta el ranking actualizado después de agregar el nuevo jugador
    } else {
        userTagValido=false
    }
    return userTagValido
}
