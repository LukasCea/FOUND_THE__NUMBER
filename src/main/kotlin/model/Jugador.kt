package model

class Jugador:Comparable<Jugador> {
    private var userTag: String
    private var partidasJugadas: MutableList<EsdevinarNumero>
    private var partidasGanadas: Int
    private var puntuacionTotal: Int
    constructor(userTag: String, partidasJugadas: MutableList<EsdevinarNumero>) {
        this.userTag = userTag
        this.partidasJugadas = partidasJugadas
        this.partidasGanadas = cuantitatPartidesGanades()
        this.puntuacionTotal = calcularPuntuacionTotal()
    }

    private fun calcularPuntuacionTotal(): Int {
        var puntsTotals = 0
        if (this.partidasJugadas.isNotEmpty()) {
            for (partida in this.partidasJugadas) {
                puntsTotals+=partida.puntajePartida()
            }
        }
        return puntsTotals
    }

    private fun cuantitatPartidesGanades(): Int {
        var partidesGanades = 0
        if (this.partidasJugadas.isNotEmpty()) {
            for (partida in this.partidasJugadas) {
                if (partida.getNumeroAccertado()){
                    partidesGanades ++
                }
            }
        }
        return partidesGanades
    }
    override fun compareTo(other: Jugador): Int {
        var result: Int
        if (this.puntuacionTotal != other.puntuacionTotal) {
            result = this.puntuacionTotal - other.puntuacionTotal
        } else if (this.partidasGanadas != other.partidasGanadas) {
            result = this.partidasGanadas - other.partidasGanadas
        } else {
            result = this.userTag.compareTo(other.userTag)
        }
        return -result // Invertimos el resultado para ordenar de mayor a menor
    }
    fun getUserTag(): String {
        return userTag
    }
    fun getPuntuacionTotal(): Int {
        return this.puntuacionTotal
    }
    fun afegirPartida(partida: EsdevinarNumero){
        this.partidasJugadas.add(partida)
        this.puntuacionTotal = this.calcularPuntuacionTotal()
        this.partidasGanadas = this.cuantitatPartidesGanades()

    }
    fun getPartidesJugades():MutableList<EsdevinarNumero>  {
        return this.partidasJugadas
    }

}