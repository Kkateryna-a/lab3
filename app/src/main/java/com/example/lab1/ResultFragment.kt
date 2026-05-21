package com.example.lab1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)

        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnCancel = view.findViewById<Button>(R.id.btnCancel)

        val resultText = arguments?.getString(ARG_RESULT)
        tvResult.text = resultText

        btnCancel.setOnClickListener {
            val bundle = Bundle().apply { putBoolean("clear", true) }
            setFragmentResult("requestKey", bundle)

            parentFragmentManager.popBackStack()
        }

        return view
    }

    companion object {
        private const val ARG_RESULT = "ARG_RESULT"

        fun newInstance(result: String): ResultFragment {
            val fragment = ResultFragment()
            val args = Bundle()
            args.putString(ARG_RESULT, result)
            fragment.arguments = args
            return fragment
        }
    }
}