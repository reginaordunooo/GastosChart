package orduno.regina.gastoschart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberColumnCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.columnSeries
import com.patrykandpatrick.vico.compose.common.data.ExtraStore
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianValueFormatter

private val labelListKey = ExtraStore.Key<List<String>>()

@Composable
fun BarChartScreen() {
// Obtener el contexto para resolver strings
    val context = LocalContext.current
    val data = remember {
        getExpensesByCategory(context)
    }
    val categories = remember {
        data.keys.toList()
    }
    val values = remember {
        data.values.toList()
    }
    val modelProducer = remember {
        CartesianChartModelProducer()
    }
    LaunchedEffect(Unit) {
        modelProducer.runTransaction {
            columnSeries {
                series(values)
            }
            extras { extraStore ->
                extraStore[labelListKey] =
                    categories
            }
        }
    }
// Formatter para el eje X
    val bottomAxisFormatter =
        CartesianValueFormatter {
                context, x, _ ->
            context.model
                .extraStore[labelListKey]
                .getOrElse(x.toInt()) { "" }
        }
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
// TITULO desde strings.xml
        Text(
            text = stringResource(
                R.string.chart_title_category
            ),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(bottom = 8.dp)
        )
        CartesianChartHost(
            chart = rememberCartesianChart(
                rememberColumnCartesianLayer(),
                startAxis =
                    VerticalAxis.rememberStart(),
                bottomAxis =
                    HorizontalAxis.rememberBottom(
                        valueFormatter =
                            bottomAxisFormatter,
                    ),
            ),
            modelProducer = modelProducer,
            modifier = Modifier.height(300.dp),
        )
    }
}