package io.alexsander.cashflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.TransactionType
import io.alexsander.cashflow.domain.usecase.GetAllExpensesUseCase
import io.alexsander.cashflow.domain.usecase.GetAllIncomesUseCase
import io.alexsander.cashflow.presentation.ui.components.common.utils.calculateDateRange
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.LocalTime

data class ReportPageState(
  val expenses: List<Expense> = listOf(),
  val incomes: List<Income> = listOf(),
  val dateStart: LocalDateTime = LocalDateTime.now(),
  val dateEnd: LocalDateTime = LocalDateTime.now(),
  val avgPerDay: Double = 0.0,
  val totalInRange: Double = 0.0,
  val type: TransactionType = TransactionType.EXPENSE
)

class ReportPageViewModel(
    private val page: Int,
    val recurrence: Recurrence,
    private val transactionType: TransactionType,
    private val getAllExpensesUseCase: GetAllExpensesUseCase,
    private val getAllIncomesUseCase: GetAllIncomesUseCase
) : ViewModel() {
  private val _uiState = MutableStateFlow(ReportPageState(type = transactionType))
  val uiState: StateFlow<ReportPageState> = _uiState.asStateFlow()

  init {
    loadData()
  }

  private fun loadData() {
    viewModelScope.launch(Dispatchers.IO) {
      val (start, end, daysInRange) = calculateDateRange(recurrence, page)

      val totalAmount: Double
      val filteredExpenses: List<Expense>
      val filteredIncomes: List<Income>

      if (transactionType == TransactionType.EXPENSE) {
        val allExpenses = getAllExpensesUseCase().first()
        filteredExpenses = allExpenses.filter { expense ->
          (expense.date.toLocalDate().isAfter(start) && expense.date.toLocalDate()
            .isBefore(end)) || expense.date.toLocalDate()
            .isEqual(start) || expense.date.toLocalDate().isEqual(end)
        }
        filteredIncomes = emptyList()
        totalAmount = filteredExpenses.sumOf { it.amount }
      } else {
        val allIncomes = getAllIncomesUseCase().first()
        filteredIncomes = allIncomes.filter { income ->
          (income.date.toLocalDate().isAfter(start) && income.date.toLocalDate()
            .isBefore(end)) || income.date.toLocalDate()
            .isEqual(start) || income.date.toLocalDate().isEqual(end)
        }
        filteredExpenses = emptyList()
        totalAmount = filteredIncomes.sumOf { it.amount }
      }

      val avgPerDay: Double = if (daysInRange > 0) totalAmount / daysInRange else 0.0

      viewModelScope.launch(Dispatchers.Main) {
        _uiState.update { currentState ->
          currentState.copy(
            dateStart = LocalDateTime.of(start, LocalTime.MIN),
            dateEnd = LocalDateTime.of(end, LocalTime.MAX),
            expenses = filteredExpenses,
            incomes = filteredIncomes,
            avgPerDay = avgPerDay,
            totalInRange = totalAmount
          )
        }
      }
    }
  }
}
