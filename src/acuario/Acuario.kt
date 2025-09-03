package acuario

import kotlin.math.PI

// Clase base Acuario
open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    init { println("Inicializando acuario") }

    // Constructor secundario
    constructor(numeroDePeces: Int) : this() {
        val tanque = numeroDePeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }

    // Propiedad volumen con getter y setter
    open var volumen: Int
        get() = (ancho * alto * largo) / 1000
        set(valor) { alto = (valor * 1000) / (ancho * largo) }

    open val forma = "rectángulo"

    // Agua = 90% del volumen
    open var agua: Double = 0.0
        get() = volumen * 0.9

    fun imprimirTamano() {
        println("Forma: $forma")
        println("Ancho: $ancho cm  Largo: $largo cm  Alto: $alto cm")
        println("Volumen: $volumen l  Agua: $agua l (${agua / volumen * 100.0}% lleno)")
        println("---------------------------------------------------")
    }
}

// Subclase TanqueTorre (cilíndrico)
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override var volumen: Int
        get() = ((ancho / 2.0) * (largo / 2.0) * alto * PI / 1000).toInt()
        set(valor) {
            alto = ((valor * 1000 / PI) / ((ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override var agua = volumen * 0.8
    override val forma = "cilindro"
}
