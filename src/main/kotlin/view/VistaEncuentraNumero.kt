package view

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


/**
 * @Requisitos: que el numero a buscar este entre 0 y 100,
 * con 5 intentos para adivinar el numero secreto,
 * que las interaciones de la aplicacion solo puede ser "Has acertado" o "estas por debajo/arriba"
 */
class VistaEncuentraNumero: Application() {
    override fun start(p0: Stage) {
        val mensage: Label = Label("El numero esta entre 0 y 100")
        val introInt: TextField = TextField()
        introInt.promptText = "Introduce aquí tu numero..." // la funcion de esto es para que se ve un mensajito en el textField
        val boton: Button = Button("Click me")
        val texto: Label = Label()


        val contenedorVertical: VBox = VBox(10.0)
        contenedorVertical.padding = Insets(10.0)
        contenedorVertical.children.addAll(
            mensage,
            introInt,
            boton,
            texto
        )

        boton.onMouseClicked = EventHandler {
            texto.text = "Todavia no hago nada importante :'("
        }

        val escenario: Scene = Scene(contenedorVertical,300.0, 300.0)
        p0.title = "Encuentra el numero"
        p0.scene = escenario
        p0.show()
    }
}