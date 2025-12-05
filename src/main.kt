fun main() {
    println("Сборка ПК")
    println("Выберите комплектующие или введите свои.")

    val assembly = PCAssembly()
    val order = arrayOf("CPU", "GPU", "RAM", "PSU", "Motherboard", "Storage")

    for (key in order) {
        chooseComponent(key, assembly)
    }

    assembly.show()

    println("\nГотово! Нажмите Enter для выхода...")
    readln()
}

private fun chooseComponent(key: String, assembly: PCAssembly) {
    val typeName = ComponentCatalog.getComponents(key)[0].type

    println("\n${typeName.uppercase()}:")
    println("1 – Выбрать из каталога")
    println("2 – Ввести вручную")
    print("Ваш выбор (1 или 2): ")

    when (readlnOrNull()?.trim()) {
        "1" -> {
            val list = requireNotNull(ComponentCatalog.items[key]) {
                "Нет комплектующих для типа $key"
            }
            println("\nДоступные варианты:")
            list.forEachIndexed { i, comp ->
                println(" ${i + 1}. ${comp.name.padEnd(35)} → ${comp.price} р")
            }
            print("\nВведите номер (1-${list.size}): ")
            val selectedIndex = readlnOrNull()?.toIntOrNull()

            if (selectedIndex != null && selectedIndex in 1..list.size) {
                assembly.add(list[selectedIndex - 1])
                return
            }
            println("Неверный номер → переходим к ручному вводу\n")
        }
    }
    print("Введите название: ")
    val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: "Не указано"
    print("Введите цену (руб): ")
    val price = readlnOrNull()?.toIntOrNull() ?: 0
    assembly.add(PCComponent(typeName, name, price))
}