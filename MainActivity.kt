package com.example.gastosingresos
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


sealed class TipoMovimiento(val nombre: String, val color: Color) {
    object Ingreso : TipoMovimiento("Ingreso", Color(0xFF2196F3))
    object Gasto : TipoMovimiento("Gasto", Color(0xFFF44336))
}

data class Movimiento(
    val tipo: TipoMovimiento,
    val monto: Double,
    val fecha: String,
    val hora: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppGastosIngresos()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppGastosIngresos() {
    val movimientos = obtenerMovimientosEjemplo()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Control de Ingresos y Gastos") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(12.dp)
        ) {
            items(movimientos) { mov ->
                MovimientoCard(mov)
            }
        }
    }
}

fun obtenerMovimientosEjemplo(): List<Movimiento> {
    return listOf(
        Movimiento(TipoMovimiento.Ingreso, 1000.0, "2025-08-28", "08:45"),
        Movimiento(TipoMovimiento.Gasto, 250.0, "2025-08-28", "13:10"),
        Movimiento(TipoMovimiento.Ingreso, 600.0, "2025-08-27", "11:20"),
        Movimiento(TipoMovimiento.Gasto, 150.0, "2025-08-27", "20:05")
    )
}
@Composable
fun MovimientoCard(mov: Movimiento) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = mov.tipo.color.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = mov.tipo.nombre,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = mov.tipo.color
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text("Monto: S/ ${mov.monto}", fontSize = 16.sp)
            Text("Fecha: ${mov.fecha}", fontSize = 14.sp)
            Text("Hora: ${mov.hora}", fontSize = 14.sp)
        }
    }
}
