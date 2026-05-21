package com.example.lab1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener

class InputFragment : Fragment() {

    private lateinit var etQuestion: EditText
    private lateinit var rgDifficulty: RadioGroup
    private lateinit var rgType: RadioGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setFragmentResultListener("requestKey") { _, bundle ->
            val shouldClear = bundle.getBoolean("clear", false)
            if (shouldClear) {
                etQuestion.setText("")
                rgDifficulty.clearCheck()
                rgType.clearCheck()
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_input, container, false)

        etQuestion = view.findViewById(R.id.etQuestion)
        rgDifficulty = view.findViewById(R.id.rgDifficulty)
        rgType = view.findViewById(R.id.rgType)
        val btnOk = view.findViewById<Button>(R.id.btnOk)
        val btnOpen = view.findViewById<Button>(R.id.btnOpen)

        btnOk.setOnClickListener {
            val questionText = etQuestion.text.toString().trim()
            val selectedDifficultyId = rgDifficulty.checkedRadioButtonId
            val selectedTypeId = rgType.checkedRadioButtonId

            if (questionText.isEmpty() || selectedDifficultyId == -1 || selectedTypeId == -1) {
                Toast.makeText(context, "Будь ласка, заповніть всі дані та оберіть опції", Toast.LENGTH_SHORT).show()
            } else {
                val selectedDifficulty = view.findViewById<RadioButton>(selectedDifficultyId).text.toString()
                val selectedType = view.findViewById<RadioButton>(selectedTypeId).text.toString()

                val resultString = """
                    Питання: $questionText
                    Складність: $selectedDifficulty
                    Тип: $selectedType
                """.trimIndent()

                saveToFile(resultString)

                val resultFragment = ResultFragment.newInstance(resultString)
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, resultFragment)
                    .addToBackStack(null)
                    .commit()
            }
        }

        btnOpen.setOnClickListener {
            val intent = android.content.Intent(activity, DataActivity::class.java)
            startActivity(intent)
        }

        return view
    }

    private fun saveToFile(data: String) {
        try {
            val fileOutputStream = context?.openFileOutput("lab3_storage.txt", android.content.Context.MODE_APPEND)
            val dataWithSeparator = data + "\n\n------------------------\n\n"
            fileOutputStream?.write(dataWithSeparator.toByteArray())
            fileOutputStream?.close()

            Toast.makeText(context, "Дані успішно збережено у сховище!", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Помилка при збереженні даних", Toast.LENGTH_SHORT).show()
        }
    }
}