object ComponentCatalog {
    val items: Map<String, List<PCComponent>> = mapOf(
        "CPU" to listOf(
            PCComponent("Процессор","Intel Core i5-13400F",18500),
            PCComponent("Процессор","AMD Ryzen 5 7600",22000),
            PCComponent("Процессор","Intel Core i7-13700K",39000),
            PCComponent("Процессор","AMD Ryzen 7 7700X",35000)
        ),
        "GPU" to listOf(
            PCComponent("Видеокарта","NVIDIA RTX 4060 8GB",36000),
            PCComponent("Видеокарта","NVIDIA RTX 4070 12GB",55000),
            PCComponent("Видеокарта","AMD RX 7800 XT 16GB",52000)
        ),
        "RAM" to listOf(
            PCComponent("Опер. память","16 ГБ DDR4 3200MHz",20985),
            PCComponent("Опер. память","32 ГБ DDR4 3600MHz",42000),
            PCComponent("Опер. память","32 ГБ DDR5 6000MHz",91000)
        ),
        "PSU" to listOf(
            PCComponent("Блок питания","550W 80+ Bronze",5500),
            PCComponent("Блок питания","750W 80+ Gold",8500),
            PCComponent("Блок питания","850W 80+ Gold Modular",11000)
        ),
        "Motherboard" to listOf(
            PCComponent("Мат. плата","B760 (Intel)",11000),
            PCComponent("Мат. плата","Z790 (Intel)",22000),
            PCComponent("Мат. плата","B650 (AMD)",14000)
        ),
        "Storage" to listOf(
            PCComponent("Накопитель","1 ТБ NVMe SSD",6500),
            PCComponent("Накопитель","2 ТБ NVMe SSD",12000),
            PCComponent("Накопитель","1 ТБ SSD + 2 ТБ HDD",9500)
        )
    )
    fun getComponents(key: String): List<PCComponent> =
        items.getValue(key)
}