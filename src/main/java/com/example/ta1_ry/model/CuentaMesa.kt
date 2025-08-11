package com.example.ta1_ry.model

class CuentaMesa(val aceptaPropina: Boolean = true) {
    private val items = mutableListOf<ItemMesa>()

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        items.add(ItemMesa(itemMenu, cantidad))
    }

    fun agregarItem(itemMesa: ItemMesa) {
        items.add(itemMesa)
    }

    fun calculaTotalSinPropina(): Int {
        return items.sumOf { it.calcularSubtotal() }
    }

    fun calcularPropina(): Int {
        return if (aceptaPropina) (calculaTotalSinPropina() * 0.10).toInt() else 0
    }

    fun calculaTotalConPropina(): Int {
        return calculaTotalSinPropina() + calcularPropina()
    }
}
