package view

import controller.adivinarNumero
import javafx.application.Application
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.VBox
import javafx.stage.Stage
import model.EsdevinarNumero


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
        val mensage: Label = Label("El numero esta entre 0 y 100")
        val introInt: TextField = TextField()
        introInt.promptText = "Introduce aquí tu numero..." // la funcion de esto es para que se ve un mensajito en el textField
        val boton: Button = Button("Click me")
        val texto: Label = Label()

        //esto debe de salir cuando se acabe la partida.
        val textoInfo: Label = Label("Este nombre se guardara junto a tu puntuacion!")
        val userTag: TextField = TextField()
        userTag.promptText = "Introduce tu name tag..."


        val contenedorVertical: VBox = VBox(10.0)
        contenedorVertical.padding = Insets(10.0)
        contenedorVertical.children.addAll(
            mensage,
            introInt,
            boton,
            texto
        )

        boton.onMouseClicked = EventHandler {
            val numeroEsdevinatUsuari=introInt.text.toIntOrNull()
            texto.text = adivinarNumero(numeroEsdevinatUsuari)
        }

        val escenario: Scene = Scene(contenedorVertical,300.0, 300.0)
        p0.title = "Encuentra el numero"
        p0.scene = escenario
        p0.show()
    }
}