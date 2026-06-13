package orduno.regina.gastoschart

import android.content.Context
import androidx.annotation.StringRes

data class Expense(
    @StringRes val categoryRes: Int,
    val amount: Double,
    @StringRes val dayOfWeekRes: Int
)

fun getSampleExpenses(): List<Expense> {
    return listOf(
        Expense(R.string.category_food,
            350.0, R.string.day_mon),
        Expense(R.string.category_transport,
            120.0, R.string.day_mon),
        Expense(R.string.category_food,
            280.0, R.string.day_tue),
        Expense(R.string.category_entertainment,
            500.0, R.string.day_tue),
        Expense(R.string.category_food,
            150.0, R.string.day_wed),
        Expense(R.string.category_health,
            800.0, R.string.day_wed),
        Expense(R.string.category_transport,
            90.0, R.string.day_thu),
        Expense(R.string.category_food,
            420.0, R.string.day_thu),
        Expense(R.string.category_entertainment,
            200.0, R.string.day_fri),
        Expense(R.string.category_food,
            310.0, R.string.day_fri),
        Expense(R.string.category_transport,
            150.0, R.string.day_sat),
        Expense(R.string.category_food,
            600.0, R.string.day_sat),
        Expense(R.string.category_entertainment,
            350.0, R.string.day_sun),
        Expense(R.string.category_health,
            250.0, R.string.day_sun),
    )
}

// Gastos totales por categoria
fun getExpensesByCategory(
    context: Context
): Map<String, Double> {
    return getSampleExpenses()
        .groupBy {
            context.getString(it.categoryRes)
        }
        .mapValues { (_, expenses) ->
            expenses.sumOf { it.amount }
        }
}
// Gastos totales por dia
fun getExpensesByDay(
    context: Context
): Map<String, Double> {
    val dayOrder = listOf(
        R.string.day_mon, R.string.day_tue,
        R.string.day_wed, R.string.day_thu,
        R.string.day_fri, R.string.day_sat,
        R.string.day_sun
    ).map { context.getString(it) }
    return getSampleExpenses()
        .groupBy {
            context.getString(it.dayOfWeekRes)
        }
        .mapValues { (_, expenses) ->
            expenses.sumOf { it.amount }
        }
        .toSortedMap(
            compareBy {
                dayOrder.indexOf(it)
            }
        )
}