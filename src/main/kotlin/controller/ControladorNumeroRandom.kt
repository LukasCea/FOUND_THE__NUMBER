package controller

import exception.exceptionNoNumeroValido
import exception.exceptionNumeroForaRang
import javafx.scene.control.Alert
import model.EsdevinarNumero
import model.Jugador
import java.io.File
import java.util.PriorityQueue
import java.io.*
var rankingUsuaris: PriorityQueue<Jugador> = importarRankingUsuari()
var jugadorActual: Jugador? = null

private fun importarRankingUsuari(): PriorityQueue<Jugador> {
    val fitxer = File("./files/rankingUsuaris.bin")
    val ranking = PriorityQueue<Jugador>()
    if (!fitxer.exists() || fitxer.length() == 0L) {
        println("No s'han trobat jugadors o el fitxer està buit. Es crearà un nou fitxer.")
        fitxer.parentFile?.mkdirs()
        return ranking
    }
    if (fitxer.length() == 0L) {
        println("El fitxer està buit. Es crearà un ranking nou.")
        return ranking
    }
    try {
        DataInputStream(FileInputStream(fitxer)).use { dis ->
            val numJugadors = dis.readInt() // Llegeix quants jugadors hi ha
            repeat(numJugadors) {
                val userTag = dis.readUTF() // Llegeix el userTag
                val jugador = Jugador(userTag, mutableListOf())
                ranking.add(jugador)
            }
        }
    } catch (e: EOFException) {
        println("Fitxer corrupte o buit. Es crearà un de nou.")
        fitxer.delete() //Elimina el fitxer corrupte
        return PriorityQueue<Jugador>()
    } catch (e: ClassNotFoundException) {
        println("Error: Class of a serialized object cannot be found: ${e.message}")
        return PriorityQueue<Jugador>()
    } catch (e: InvalidClassException) {
        println("Error: Something is wrong with a class used by deserialization: ${e.message}")
        return PriorityQueue<Jugador>()
    } catch (e: StreamCorruptedException) {
        println("Error: Control information in the stream is inconsistent: ${e.message}")
        return PriorityQueue<Jugador>()
    } catch (e: OptionalDataException) {
        println("Error: Primitive data was found in the stream instead of objects: ${e.message}")
        return PriorityQueue<Jugador>()
    } catch (e: FileNotFoundException) {
        println("Error: The file does not exist or cannot be opened for reading: ${e.message}")
        return PriorityQueue<Jugador>()
    } catch (e: SecurityException) {
        println("Error: Security manager denies read access to the file: ${e.message}")
        return PriorityQueue<Jugador>()
    } catch (e: IOException) {
        println("Error al importar correus i contrasenyes: ${e.message}")
        return PriorityQueue<Jugador>()
    }
    return ranking
}

private fun exportarRankingJugadors(rankingJugadors: PriorityQueue<Jugador>) {
    val fitxer = File("./files/rankingUsuaris.bin")
    try {
        fitxer.parentFile?.mkdirs() // Crea la carpeta si no existeix

        DataOutputStream(FileOutputStream(fitxer)).use { dos ->
            dos.writeInt(rankingJugadors.size) // Escriu quants jugadors hi ha
            rankingJugadors.forEach { jugador ->
                dos.writeUTF(jugador.getUserTag()) // Escriu cada userTag
            }
        }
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

        // Detecta si ha guanyat o perdut per mostrar missatge visual
        if (resposta.contains("Has acertado")) {
            mostrarMissatgeVictoria()
        } else if (resposta.contains("Has perdido")) {
            mostrarMissatgeDerrota()
        }
    } catch (e: exceptionNumeroForaRang) {
        resposta = "ERROR: ${e.message}"
    } catch (e: exceptionNoNumeroValido) {
        resposta = "ERROR: ${e.message}"
    }
    return resposta
}

fun mostrarMissatgeVictoria() {
    val alert = Alert(Alert.AlertType.INFORMATION)
    alert.title = "VICTORIA"
    alert.headerText = "🎉🏆 HAS GUANYAT! 🏆🎉"
    alert.contentText = "Ets un crack! Has endevinat el número!\n\n🎊🎈🎁"
    alert.showAndWait()
}


fun mostrarMissatgeDerrota() {
    val alert = Alert(Alert.AlertType.ERROR)
    alert.title = "😢 Oh no..."
    alert.headerText = "HAS PERDUT"
    alert.contentText = "No passa res, torna-ho a intentar! 💪"
    alert.showAndWait()
}

fun comprovarUsuarioExiste(userTag:String): Boolean {
    var valid= true
    valid = if (rankingUsuaris.isEmpty()){
        false
    }else{
        rankingUsuaris.any { it.getUserTag() == userTag } //Compruva si hay un jugador con el mismo userTag en el ranking, si hay un jugador con el mismo userTag devuelve true, si no hay un jugador con el mismo userTag devuelve false
    }
    return valid
}

fun comprovarUserTag(userTagIntroducido:String): Boolean{
    var userTagValido: Boolean
    if (userTagIntroducido.isNotBlank() && !comprovarUsuarioExiste(userTagIntroducido)) {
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

fun obtenerRankingTexto(): String {
    if (rankingUsuaris.isEmpty()) {
        return "No hay jugadores en el ranking"
    }
    val sorted = rankingUsuaris.sortedDescending()
    return sorted.take(10).mapIndexed { index, jugador ->
        "${index + 1}. ${jugador.getUserTag()}"
    }.joinToString("\n")
}

