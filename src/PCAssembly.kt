class PCAssembly {
    private val components = mutableMapOf<String, PCComponent>()

    fun add(component: PCComponent) {
        components[component.type] = component
    }

    val totalPrice: Int get() = components.values.sumOf { it.price }

    fun show() {
        println("                    ВАША СБОРКА ПК")
        println("${"Компонент".padEnd(15)} │ Наименование                               │ Цена")
        println("─".repeat(80))

        val order = listOf("Процессор", "Видеокарта", "Опер. память", "Блок питания", "Мат. плата", "Накопитель")
        for (type in order) {
            val comp = components[type]
            if (comp != null) {
                println(comp)
            } else {
                println("${type.padEnd(15)} │ — не выбрано —                           │")
            }
        }

        println("─".repeat(80))
        println("${"ИТОГО:"} ${totalPrice} р")
    }
}