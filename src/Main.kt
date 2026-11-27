package concesionario

// 1. Interfaz (Comportamiento común)
interface Conducible {
    fun acelerar(incremento: Int)
    fun frenar()
}

// 2. Clase Abstracta (Plantilla base para componentes)
abstract class Motor {
    abstract val tipoCombustible: String
    abstract fun encender()
}

// 3. Clase Base abierta para Herencia (open), con constructor primario, init, getter y setter
open class Vehiculo(
    val marca: String,
    val modelo: String,
    open var velocidadActual: Int = 0
) : Conducible {

    init {
        println("Registrando vehículo: $marca $modelo")
    }

    // Constructor secundario
    constructor(marca: String) : this(marca, "Estándar", 0)

    // Getter y Setter personalizado (convierte km/h a millas por hora)
    open var velocidadMph: Double
        get() = velocidadActual * 0.621371
        set(valorMph) {
            velocidadActual = (valorMph / 0.621371).toInt()
        }

    open val categoria: String = "Automóvil Convencional"

    override fun acelerar(incremento: Int) {
        velocidadActual += incremento
        println("$marca $modelo aceleró a $velocidadActual km/h (${"%.1f".format(velocidadMph)} mph)")
    }

    override fun frenar() {
        velocidadActual = 0
        println("$marca $modelo se ha detenido.")
    }

    open fun mostrarFicha() {
        println("[$categoria] $marca $modelo | Velocidad: $velocidadActual km/h")
    }
}

// 4. Subclase que hereda de Vehiculo e implementa el Motor abstracto
class AutoElectrico(
    marca: String,
    modelo: String,
    var nivelBateria: Int = 100
) : Vehiculo(marca, modelo) {

    override val categoria: String = "Vehículo Eléctrico"

    // Implementación de la clase abstracta Motor
    val motorElectrico = object : Motor() {
        override val tipoCombustible: String = "Electricidad (Litio)"
        override fun encender() {
            println("Sistema silencioso activado. Batería al $nivelBateria%.")
        }
    }

    override fun acelerar(incremento: Int) {
        if (nivelBateria > 5) {
            nivelBateria -= 5
            super.acelerar(incremento)
            println("Batería restante: $nivelBateria%")
        } else {
            println("Batería baja, recargue el vehículo.")
        }
    }

    override fun mostrarFicha() {
        super.mostrarFicha()
        println("   -> Motor: ${motorElectrico.tipoCombustible} | Carga: $nivelBateria%")
    }
}

fun main() {
    println("=== SISTEMA DE CONCESIONARIO POO ===\n")

    // Prueba de constructor secundario y setter personalizado
    val autoBase = Vehiculo("Toyota")
    autoBase.mostrarFicha()
    autoBase.acelerar(60)
    autoBase.velocidadMph = 50.0 // Usa el setter para recalcular km/h desde mph
    autoBase.mostrarFicha()
    autoBase.frenar()

    println("\n------------------------------------\n")

    // Prueba de herencia, clase abstracta e interfaz
    val tesla = AutoElectrico("Tesla", "Model 3", nivelBateria = 85)
    tesla.motorElectrico.encender()
    tesla.mostrarFicha()
    tesla.acelerar(80)
    tesla.frenar()
}