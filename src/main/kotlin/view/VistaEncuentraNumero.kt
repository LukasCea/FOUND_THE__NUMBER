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

class VistaEncuentraNumero: Application() {
    override fun start(p0: Stage) {
        val mensage: Label = Label("La vaca lola") //relleno temporal
        val boton: Button = Button("Click me")


        val contenedorVertical: VBox = VBox(10.0)
        contenedorVertical.padding = Insets(10.0)
        contenedorVertical.children.addAll(
            mensage,
            boton
        )


        val escenario: Scene = Scene(contenedorVertical,300.0, 300.0)
        p0.title = "Encuentra el numero"
        p0.scene = escenario
        p0.show()
    }
}