package com.example.androidappproject

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore



// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [BMICalculatorFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
//class BMICalculatorFragment : Fragment() {
//    private lateinit var etAge: EditText
//    private lateinit var etWeight: EditText
//    private lateinit var etHeight: EditText
//    private lateinit var btnCalculate: Button
//    private lateinit var ivMale: ImageView
//    private lateinit var ivFemale: ImageView
//
//    private var selectedGender: String = "Male" // Default
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? = inflater.inflate(R.layout.fragment_b_m_i_calculator, container, false)
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        etAge = view.findViewById(R.id.etAge)
//        etWeight = view.findViewById(R.id.etWeight)
//        etHeight = view.findViewById(R.id.etHeight)
//        btnCalculate = view.findViewById(R.id.btnCalculate)
//        ivMale = view.findViewById(R.id.ivMale)
//        ivFemale = view.findViewById(R.id.ivFemale)
//
//        // Gender selection
//        ivMale.setOnClickListener {
//            selectedGender = "Male"
//            ivMale.setBackgroundResource(R.drawable.gender_selector_bg)
//            ivFemale.setBackgroundColor(Color.TRANSPARENT)
//        }
//
//        ivFemale.setOnClickListener {
//            selectedGender = "Female"
//            ivFemale.setBackgroundResource(R.drawable.gender_selector_bg)
//            ivMale.setBackgroundColor(Color.TRANSPARENT)
//        }
//
//        btnCalculate.setOnClickListener {
//            calculateBMI()
//        }
//    }
//
//    private fun calculateBMI() {
//        val weight = etWeight.text.toString().toFloatOrNull()
//        val height = etHeight.text.toString().toFloatOrNull()
//
//        if (weight == null || height == null || height == 0f) {
//            Toast.makeText(requireContext(), "Please enter valid values", Toast.LENGTH_SHORT).show()
//            return
//        }
//
//        val heightInMeters = height / 100
//        val bmi = weight / (heightInMeters * heightInMeters)
//        val category = when {
//            bmi < 18.5 -> "Underweight"
//            bmi < 25 -> "Normal weight"
//            bmi < 30 -> "Overweight"
//            else -> "Obesity"
//        }
//
//        val message = "Gender: $selectedGender\nBMI: %.2f\nCategory: $category".format(bmi)
//        AlertDialog.Builder(requireContext())
//            .setTitle("BMI Result")
//            .setMessage(message)
//            .setPositiveButton("OK", null)
//            .show()
//    }
//}
class BMICalculatorFragment : Fragment() {
    private lateinit var tvGreeting: TextView
    private lateinit var etAge: EditText
    private lateinit var etWeight: EditText
    private lateinit var etHeight: EditText
    private lateinit var btnCalculate: Button
    private lateinit var ivMale: ImageView
    private lateinit var ivFemale: ImageView

    private var selectedGender: String = "Male" // Default

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ✅ Inflate layout first
        val view = inflater.inflate(R.layout.fragment_b_m_i_calculator, container, false)

        // ✅ Initialize Views
        tvGreeting = view.findViewById(R.id.tvGreeting)
        etAge = view.findViewById(R.id.etAge)
        etWeight = view.findViewById(R.id.etWeight)
        etHeight = view.findViewById(R.id.etHeight)
        btnCalculate = view.findViewById(R.id.btnCalculate)
        ivMale = view.findViewById(R.id.ivMale)
        ivFemale = view.findViewById(R.id.ivFemale)

        // ✅ Load user name from Firestore
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid != null) {
            FirebaseFirestore.getInstance().collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener { document ->
                    if (document.exists()) {
                        val name = document.getString("name") ?: "There"
                        tvGreeting.text = "Hi, $name!"
                    } else {
                        tvGreeting.text = "Hi There!"
                    }
                }
                .addOnFailureListener {
                    tvGreeting.text = "Hi There!"
                }
        } else {
            tvGreeting.text = "Hi There!"
        }

        // ✅ Gender selection
        ivMale.setOnClickListener {
            selectedGender = "Male"
            ivMale.setBackgroundResource(R.drawable.gender_selector_bg)
            ivFemale.setBackgroundColor(Color.TRANSPARENT)
        }

        ivFemale.setOnClickListener {
            selectedGender = "Female"
            ivFemale.setBackgroundResource(R.drawable.gender_selector_bg)
            ivMale.setBackgroundColor(Color.TRANSPARENT)
        }

        // ✅ Calculate BMI
        btnCalculate.setOnClickListener {
            calculateBMI()
        }

        return view
    }

    private fun calculateBMI() {
        val weight = etWeight.text.toString().toFloatOrNull()
        val height = etHeight.text.toString().toFloatOrNull()

        if (weight == null || height == null || height == 0f) {
            Toast.makeText(requireContext(), "Please enter valid values", Toast.LENGTH_SHORT).show()
            return
        }

        val heightInMeters = height / 100
        val bmi = weight / (heightInMeters * heightInMeters)
        val category = when {
            bmi < 18.5 -> "Underweight"
            bmi < 25 -> "Normal weight"
            bmi < 30 -> "Overweight"
            else -> "Obesity"
        }

        val message = "Gender: $selectedGender\nBMI: %.2f\nCategory: $category".format(bmi)
        AlertDialog.Builder(requireContext())
            .setTitle("BMI Result")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}

   // companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment BMICalculatorFragment.
         */
        // TODO: Rename and change types and number of parameters
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            BMICalculatorFragment().apply {
//                arguments = Bundle().apply {
//                    putString(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
