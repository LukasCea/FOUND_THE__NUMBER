package view

import controller.*
import controller.respostaAdivinarNumero
import javafx.application.Application
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.control.*
import javafx.scene.layout.VBox
import javafx.stage.Stage
import model.TemaVentana
import kotlin.collections.addAll


/**
 * @Requisitos: que el numero a buscar este entre 0 y 100,
 * con 5 intentos para adivinar el numero secreto,
 * que las interaciones de la aplicacion minimas deben de ser "Has acertado" o "estas por debajo/arriba (extras permitidos),
 * al acabar la partida (da igual como) debe poder seguir jugando (Jugar de nuevo),
 * hacer controlador de errores,
 * se deben de poder guardar los numeros de esa partida para impedir que el usuario repita numeros,
 * crear un ENUM para poner modo claro o modo oscuro para la interficie grafica
 */
class VistaEncuentraNumero: Application() {
    override fun start(p0: Stage) {
        val mensage: Label = Label("Pon numero entre 0 y 100")
        val introInt: TextField = TextField()
        introInt.promptText = "Introduce aquí tu numero..." // la funcion de esto es para que se ve un mensajito en el textField
        val boton: Button = Button("Click me")
        val texto: Label = Label()

        val missatgePista: Label = Label()
        missatgePista.style = "-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: blue;"

        //esto debe de salir cuando se acabe la partida.
        val textoInfo: Label = Label("Este nombre se guardara junto a tu puntuacion!")
        val userTag: TextField = TextField()
        userTag.promptText = "Introduce tu name tag..."
        val confirmarUserTag: Button = Button("Confirmar name tag")

        //Dropdown para elegir el modo claro o oscuro
        val desplegableColorBackground = ComboBox<TemaVentana>()
        //Agregamos los valores del enum al desplegable
        desplegableColorBackground.items.addAll(TemaVentana.values())
        //Ponemos un valor por defecto
        desplegableColorBackground.value = TemaVentana.CLAR
        //Boton para mostrar el ranking de jugadores
        val botonRanking: Button = Button("Ver Ranking")
        //Contenedor para que el usuario introduzca su name tag antes de empezar a jugar
        val contenedorUserTag: VBox = VBox(10.0)
        contenedorUserTag.padding = Insets(10.0)
        contenedorUserTag.children.addAll(
            textoInfo,
            userTag,
            confirmarUserTag,
            texto,
            botonRanking
        )

        //Contenedor principal que primero mostrara el contenedor del name tag y una vez confirmado se eliminara ese contenedor y se añadiran los elementos del juego
        val contenedorVerticalPrincipal: VBox = VBox(10.0)
        contenedorVerticalPrincipal.padding = Insets(10.0)
        contenedorVerticalPrincipal.children.addAll(
            contenedorUserTag

        )

        confirmarUserTag.onMouseClicked = EventHandler {
            val userTagIntroducido = userTag.text
            if (crearNuevoJugador(userTagIntroducido)) {
                contenedorVerticalPrincipal.children.remove(contenedorUserTag) // Elimina el contenedor del name tag una vez confirmado
                contenedorVerticalPrincipal.children.addAll(
                    mensage,
                    introInt,
                    missatgePista,
                    boton,
                    botonRanking,
                    desplegableColorBackground
                ) // Agrega los elementos del juego después de confirmar el name tag
            }else{
                texto.text = "Por favor, introduce un name tag válido."
            }
        }

        //Boton que muestra el ranking
        botonRanking.setOnAction {
            val ranking = obtenerRankingTexto()
            val alert = Alert(Alert.AlertType.INFORMATION)
            alert.title = "Ranking de Jugadores"
            alert.headerText = "Top Jugadores"
            alert.contentText = ranking
            alert.showAndWait()
        }

        boton.onMouseClicked = EventHandler {
            val numeroEsdevinatUsuari=introInt.text.toIntOrNull()
            val resposta = respostaAdivinarNumero(numeroEsdevinatUsuari)


            missatgePista.text = resposta

            // Limpia el TextField después de cada intento
            introInt.clear()
        }
        desplegableColorBackground.setOnAction {
            val colorTriat = desplegableColorBackground.value
            p0.scene.root.style = "-fx-background-color: ${colorTriat.colorFondo};"

            // Aplica el color de text a tots els Labels
            p0.scene.root.lookupAll(".label").forEach {
                if (it is Label) it.style = "-fx-text-fill: ${colorTriat.colorTexto};"
            }
        }

        // Event onMouseEntered
        boton.onMouseEntered = EventHandler {
            boton.style = "-fx-background-color: lightblue; -fx-cursor: hand;"
        }

        // Event onMouseExited
        boton.onMouseExited = EventHandler {
            boton.style = ""
        }

        // Event onKeyPressed per al TextField
        introInt.onKeyPressed = EventHandler { event ->
            if (event.code.toString() == "ENTER") {
                boton.fire()
            }
        }

        // Event onMouseReleased per al botó de confirmar
        confirmarUserTag.onMouseReleased = EventHandler {
            confirmarUserTag.style = "-fx-background-color: lightgreen;"
        }

        boton.style = """
            -fx-background-color: #4CAF50;
            -fx-text-fill: white;
            -fx-font-size: 16px;
            -fx-padding: 10px 20px;
            -fx-background-radius: 5px;
        """.trimIndent()

        botonRanking.style = """
            -fx-background-color: #2196F3;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 8px 16px;
            -fx-background-radius: 5px;
        """.trimIndent()

        val escenario: Scene = Scene(contenedorVerticalPrincipal,400.0, 400.0)
        p0.title = "Encuentra el numero"
        p0.scene = escenario
        p0.show()
    }
}