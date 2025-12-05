data class PCComponent(
    val type: String,
    val name: String,
    val price: Int
) {
    override fun toString(): String =
        "${type.padEnd(15)} │ ${name.padEnd(40)} │ ${price} р"
}