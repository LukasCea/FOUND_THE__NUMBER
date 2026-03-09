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

        //Contenedor para que el usuario introduzca su name tag antes de empezar a jugar
        val contenedorUserTag: VBox = VBox(10.0)
        contenedorUserTag.padding = Insets(10.0)
        contenedorUserTag.children.addAll(textoInfo, userTag, confirmarUserTag,texto)

        //Contenedor principal que primero mostrara el contenedor del name tag y una vez confirmado se eliminara ese contenedor y se añadiran los elementos del juego
        val contenedorVerticalPrincipal: VBox = VBox(10.0)
        contenedorVerticalPrincipal.padding = Insets(10.0)
        contenedorVerticalPrincipal.children.addAll(
            contenedorUserTag
        )

        confirmarUserTag.onMouseClicked = EventHandler {
            val userTagIntroducido = userTag.text
            if (comprovarUserTag(userTagIntroducido)) {
                contenedorVerticalPrincipal.children.remove(contenedorUserTag) // Elimina el contenedor del name tag una vez confirmado
                contenedorVerticalPrincipal.children.addAll(mensage, introInt, boton, desplegableColorBackground) // Agrega los elementos del juego después de confirmar el name tag
            }else{
                texto.text = "Por favor, introduce un name tag válido."
            }
        }

        boton.onMouseClicked = EventHandler {
            val numeroEsdevinatUsuari=introInt.text.toIntOrNull()
            texto.text = respostaAdivinarNumero(numeroEsdevinatUsuari)
        }
        desplegableColorBackground.setOnAction {
            val colorTriat = desplegableColorBackground.value
            p0.scene.root.style = "-fx-background-color: ${colorTriat.colorFondo};"

            // Aplica el color de text a tots els Labels
            p0.scene.root.lookupAll(".label").forEach {
                if (it is Label) it.style = "-fx-text-fill: ${colorTriat.colorTexto};"
            }
        }

        val escenario: Scene = Scene(contenedorVerticalPrincipal,400.0, 400.0)
        p0.title = "Encuentra el numero"
        p0.scene = escenario
        p0.show()
    }
}