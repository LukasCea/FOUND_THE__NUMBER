package view

import controller.*
import controller.respostaAdivinarNumero
import javafx.application.Application
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.control.*
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.VBox
import javafx.stage.Stage
import model.TemaVentana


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
        //=== Declaracio elements ===

        //Mensatge principal
        val mensage: Label = Label("Pon numero entre 0 y 100")

        //Camp per que el usuari posi el numero que vol adivinar(Pot ser correcte o no)
        val posarNumero: TextField = TextField()
        posarNumero.promptText = "Introduce aquí tu numero..." // la funcion de esto es para que se ve un mensajito en el textField

        //Boto per fer una accio que gestionara el controlador
        val enviarNumero: Button = Button("Probar numero")
        //Campo para mostrar si el userTag es incorrecto mediante un evente
        val textoErrorUserTagInvalido: Label = Label()

        //Campo que mediante un evento i el controlador se mostrara si el numero a sido acertado o en caso contrario si es major o menor que el numero introduciodo i las vidas/intentos restantes
        val missatgePista: Label = Label()

        //esto debe de salir cuando se acabe la partida.
        val textoInfoNombrePuntuacion: Label = Label("Este nombre se guardara junto a tu puntuacion!")
        val userTag: TextField = TextField()
        userTag.promptText = "Introduce tu name tag..."
        val confirmarUserTag: Button = Button("Confirmar name tag")


        val botonTema = ToggleButton()
        val resourceSol = VistaEncuentraNumero::class.java.getResource("/light-mode.png")
        val resourceLuna = VistaEncuentraNumero::class.java.getResource("/dark-mode.png")

        if (resourceSol == null || resourceLuna == null) {
            println("ERROR: No se han encontrado las imágenes en src/main/resources")
        } else {
            val imgSol = Image(resourceSol.toExternalForm())
            val imgLuna = Image(resourceLuna.toExternalForm())


            //Configuramos los contenedores de imagen (ImageView)
            val iconLight = ImageView(imgSol).apply { fitWidth = 30.0; isPreserveRatio = true }
            val iconNight = ImageView(imgLuna).apply { fitWidth = 30.0; isPreserveRatio = true }
            botonTema.graphic = iconLight
            botonTema.style = "-fx-background-radius: 20; -fx-background-color: #e0e0e0;"


            botonTema.onMouseClicked = EventHandler {
                val escenario = p0.scene
                if (botonTema.isSelected) {
                    botonTema.graphic = iconNight
                    val tema = TemaVentana.NEGRE
                    escenario.root.style = "-fx-background-color: ${tema.colorFondo};"

                    escenario.root.lookupAll(".label").forEach {
                        if (it is Label) {
                            it.style = "-fx-text-fill: ${tema.colorTexto};"
                        }
                    }
                } else {
                    botonTema.graphic = iconLight
                    val tema = TemaVentana.CLAR
                    escenario.root.style = "-fx-background-color: ${tema.colorFondo};"

                    escenario.root.lookupAll(".label").forEach {
                        if (it is Label) {
                            it.style = "-fx-text-fill: ${tema.colorTexto};"
                        }
                    }
                }
            }
        }

        //Boton para mostrar el ranking de jugadores
        val botonRanking: Button = Button("Ver Ranking")

        //Contenedor para que el usuario introduzca su name tag antes de empezar a jugar
        val contenedorUserTag: VBox = VBox(10.0)
        contenedorUserTag.padding = Insets(10.0)
        contenedorUserTag.children.addAll(
            textoInfoNombrePuntuacion,
            userTag,
            confirmarUserTag,
            textoErrorUserTagInvalido,
            botonRanking
        )

        //Contenedor principal que primero mostrara el contenedor del name tag y una vez confirmado se eliminara ese contenedor y se añadiran los elementos del juego
        val contenedorVerticalPrincipal: VBox = VBox(10.0)
        contenedorVerticalPrincipal.padding = Insets(10.0)
        contenedorVerticalPrincipal.children.addAll(
            contenedorUserTag
        )

        //=== Events ===

        //Confirmar usuario en caso de que el controlador lo accepte se mostrara el juego
        confirmarUserTag.onMouseClicked = EventHandler {
            val userTagIntroducido = userTag.text
            if (crearNuevoJugador(userTagIntroducido)) {
                contenedorVerticalPrincipal.children.remove(contenedorUserTag) // Elimina el contenedor del name tag una vez confirmado
                contenedorVerticalPrincipal.children.addAll(
                    mensage,
                    posarNumero,
                    missatgePista,
                    enviarNumero,
                    botonRanking,
                    botonTema
                ) // Agrega los elementos del juego después de confirmar el name tag
            }else{
                textoErrorUserTagInvalido.text = "Por favor, introduce un name tag válido."
            }
        }

        //Si se presina enter tambien se ejecutara igual que el evente anterior
        userTag.onKeyPressed = EventHandler { event ->
            if (event.code.toString() == "ENTER") {
                val userTagIntroducido = userTag.text
                if (crearNuevoJugador(userTagIntroducido)) {
                    contenedorVerticalPrincipal.children.remove(contenedorUserTag) // Elimina el contenedor del name tag una vez confirmado
                    contenedorVerticalPrincipal.children.addAll(
                        mensage,
                        posarNumero,
                        missatgePista,
                        enviarNumero,
                        botonRanking,
                        botonTema
                    ) // Agrega los elementos del juego después de confirmar el name tag
                }else{
                    textoErrorUserTagInvalido.text = "Por favor, introduce un name tag válido."
                }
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

        // Event onMouseReleased per al botó de confirmar
        confirmarUserTag.onMouseEntered = EventHandler {
            confirmarUserTag.style = """
            -fx-background-color: #7EFAC4;
            -fx-text-fill: #000000;
            -fx-font-size: 14px;
            -fx-padding: 8px 16px;
            -fx-background-radius: 5px;
            -fx-cursor: hand;"""
        }

        //Si el mouse deixa de estar a sobre per alguna rao torna al style default pero aixo es fa aquest event
        confirmarUserTag.onMouseExited = EventHandler {
            confirmarUserTag.style = """
            -fx-background-color: #2196F3;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 8px 16px;
            -fx-background-radius: 5px;"""
        }

        //Al pasar el mouse per sobre del boto per enviar numero cambiara de color
        enviarNumero.onMouseEntered = EventHandler {
            enviarNumero.style = """
            -fx-background-color: #7EFAC4;
            -fx-text-fill: #000000;
            -fx-font-size: 14px;
            -fx-padding: 8px 16px;
            -fx-background-radius: 5px;
            -fx-cursor: hand;"""
        }

        enviarNumero.onMouseClicked = EventHandler {
            val numeroEsdevinatUsuari=posarNumero.text.toIntOrNull()
            val resposta = respostaAdivinarNumero(numeroEsdevinatUsuari)

            missatgePista.text = resposta

            // Limpia el TextField después de cada intento
            posarNumero.clear()
        }

        // Event per fer que si es presion enter tambe s'envia el numero introduit
        posarNumero.onKeyPressed = EventHandler { event ->
            if (event.code.toString() == "ENTER") {
                val numeroEsdevinatUsuari=posarNumero.text.toIntOrNull()
                val resposta = respostaAdivinarNumero(numeroEsdevinatUsuari)

                missatgePista.text = resposta

                // Limpia el TextField después de cada intento
                posarNumero.clear()
            }
        }

        //Si el mouse deixa de estar a sobre per alguna rao torna al style default pero aixo es fa aquest event
        enviarNumero.onMouseExited = EventHandler {
            enviarNumero.style = """
            -fx-background-color: #2196F3;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 8px 16px;
            -fx-background-radius: 5px;"""
        }


        //=== Styles === Mira esta guia --> https://platzi.com/blog/javafx-css-aplicar-estilos-css-en-javafx/
        missatgePista.style = "-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: blue;"

        confirmarUserTag.style="""
            -fx-background-color: #2196F3;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 8px 16px;
            -fx-background-radius: 5px;"""
        enviarNumero.style = """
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