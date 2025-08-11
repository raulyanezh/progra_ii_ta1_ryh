package com.example.ta1_ry

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import com.example.ta1_ry.model.CuentaMesa
import com.example.ta1_ry.model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Formateador de moneda chilena
    private val formatoPesos = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    // Datos del menú
    private val pastel = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)

    // Cuenta de la mesa
    private lateinit var cuentaMesa: CuentaMesa

    // Vistas
    private lateinit var edtCantidadPastel: EditText
    private lateinit var edtCantidadCazuela: EditText
    private lateinit var txtSubtotalPastel: TextView
    private lateinit var txtSubtotalCazuela: TextView
    private lateinit var switchPropina: Switch
    private lateinit var txtTotalSinPropina: TextView
    private lateinit var txtPropina: TextView
    private lateinit var txtTotalConPropina: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar cuenta
        cuentaMesa = CuentaMesa()

        // Vincular vistas
        edtCantidadPastel = findViewById(R.id.edtCantidadPastel)
        edtCantidadCazuela = findViewById(R.id.edtCantidadCazuela)
        txtSubtotalPastel = findViewById(R.id.txtSubtotalPastel)
        txtSubtotalCazuela = findViewById(R.id.txtSubtotalCazuela)
        switchPropina = findViewById(R.id.switchPropina)
        txtTotalSinPropina = findViewById(R.id.txtTotalSinPropina)
        txtPropina = findViewById(R.id.txtPropina)
        txtTotalConPropina = findViewById(R.id.txtTotalConPropina)

        // Listeners para cambios de cantidad
        edtCantidadPastel.addTextChangedListener(crearTextWatcher())
        edtCantidadCazuela.addTextChangedListener(crearTextWatcher())

        // Listener para cambio en switch de propina
        switchPropina.setOnCheckedChangeListener { _, _ ->
            actualizarTotales()
        }
    }

    // TextWatcher genérico para ambos EditText
    private fun crearTextWatcher(): TextWatcher {
        return object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarTotales()
            }
            override fun afterTextChanged(s: Editable?) {}
        }
    }

    // Actualiza subtotales y totales
    private fun actualizarTotales() {
        val cantPastel = edtCantidadPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = edtCantidadCazuela.text.toString().toIntOrNull() ?: 0

        // Reiniciar cuenta con estado de propina
        cuentaMesa = CuentaMesa(aceptaPropina = switchPropina.isChecked)

        // Agregar ítems a la cuenta
        if (cantPastel > 0) cuentaMesa.agregarItem(pastel, cantPastel)
        if (cantCazuela > 0) cuentaMesa.agregarItem(cazuela, cantCazuela)

        // Mostrar subtotales
        txtSubtotalPastel.text = formatoPesos.format(pastel.precio * cantPastel)
        txtSubtotalCazuela.text = formatoPesos.format(cazuela.precio * cantCazuela)

        // Mostrar totales
        txtTotalSinPropina.text = "Comida: ${formatoPesos.format(cuentaMesa.calculaTotalSinPropina())}"
        txtPropina.text = "Propina: ${formatoPesos.format(cuentaMesa.calcularPropina())}"
        txtTotalConPropina.text = "TOTAL: ${formatoPesos.format(cuentaMesa.calculaTotalConPropina())}"
    }
}
