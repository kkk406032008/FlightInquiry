package com.example.flightinquiry.view.fragment

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.example.flightinquiry.R
import com.example.flightinquiry.databinding.DialogCalculatorBinding
import androidx.appcompat.app.AlertDialog
import com.example.flightinquiry.model.CurrencyRate
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable


class CalculatorDialogFragment : DialogFragment() {

    private var _binding: DialogCalculatorBinding? = null
    private val binding get() = _binding!!

    private var exchangeRate: Double = 1.0
    private var currency: String = ""
    private var expression = ""

    companion object {
        private const val ARG_RATE = "arg_exchange_rate"
        private const val ARG_CURRENCY = "arg_currency_name"

        fun newInstance(currencyRate: CurrencyRate): CalculatorDialogFragment {
            val fragment = CalculatorDialogFragment()
            val args = Bundle()
            args.putDouble(ARG_RATE, currencyRate.value)
            args.putString(ARG_CURRENCY, currencyRate.title)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        exchangeRate = arguments?.getDouble(ARG_RATE, 1.0) ?: 1.0
        currency = arguments?.getString(ARG_CURRENCY, "").toString()
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        _binding = DialogCalculatorBinding.inflate(LayoutInflater.from(context))

        val buttons = listOf(
            binding.btn0, binding.btn1, binding.btn2, binding.btn3,
            binding.btn4, binding.btn5, binding.btn6, binding.btn7,
            binding.btn8, binding.btn9, binding.btnPlus, binding.btnMinus,
            binding.btnMul, binding.btnDiv, binding.btnClear, binding.btnEqual
        )

        buttons.forEach { button ->
            button.setOnClickListener {
                handleClick((it as Button).text.toString())
            }
        }

        return AlertDialog.Builder(requireContext())
            .setView(binding.root)
            .setTitle("計算機（${currency}匯率：$exchangeRate）")
            .setPositiveButton("關閉", null)
            .create()
    }

    private fun handleClick(input: String) {
        when (input) {
            "=" -> {
                try {
                    val result = evaluateExpression(expression)
                    val converted = result * exchangeRate
                    binding.textResult.text = "${currency}: $result\n換算: $converted"
                    expression = result.toString()
                } catch (e: Exception) {
                    binding.textResult.text = "錯誤"
                    expression = ""
                }
            }
            "C" -> {
                expression = ""
                binding.textResult.text = ""
            }
            else -> {
                expression += input
                binding.textResult.text = expression
            }
        }
    }

    private fun evaluateExpression(expr: String): Double {
        val rhino = org.mozilla.javascript.Context.enter()
        rhino.optimizationLevel = -1
        return try {
            val scope: org.mozilla.javascript.Scriptable = rhino.initStandardObjects()
            val result = rhino.evaluateString(scope, expr, "JavaScript", 1, null)
            result.toString().toDouble()
        } catch (e: Exception) {
            0.0
        } finally {
            org.mozilla.javascript.Context.exit()
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}


