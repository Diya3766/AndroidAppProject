package com.example.androidappproject

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import com.google.firebase.firestore.FirebaseFirestore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import java.util.Calendar

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment() {

    private lateinit var db: FirebaseFirestore
    private lateinit var dailyTipText: TextView
    private lateinit var tvSeeAll: TextView   // "See all" for categories

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        db = FirebaseFirestore.getInstance()
 addDailyTipsToFirestore()

        // ✅ Find Daily Tip TextView
        dailyTipText = view.findViewById(R.id.dailyTipText)

        // ✅ "See All" for categories
        tvSeeAll = view.findViewById(R.id.tvSeeAll)

        // 👉 Fetch daily tip from Firestore
        fetchDailyTip()

        // 👉 Handle click on "See all" to open CategoriesFragment
        tvSeeAll.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_activity, CategoriesFragment()) // change to your container id if needed
                .addToBackStack(null)
                .commit()
        }

        return view
    }



    /**
     * Fetch daily tip from Firestore
     */
    private fun fetchDailyTip() {
        db.collection("daily_tips")
            .get()
            .addOnSuccessListener { result ->
                if (!result.isEmpty) {
                    // Convert to list of tips
                    val tips = result.documents.mapNotNull { it.getString("tip") }

                    // Pick today's tip based on day of year
                    val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
                    val dailyTip = tips[dayOfYear % tips.size]

                    dailyTipText.text = dailyTip
                } else {
                    dailyTipText.text = "No tips available for today."
                }
            }
            .addOnFailureListener {
                dailyTipText.text = "Failed to load tip. Please try again later."
            }
    }
    private fun addDailyTipsToFirestore() {
        val db = FirebaseFirestore.getInstance()

        // Create a list of tips
        val tips = listOf(
            "Drink warm water with lemon every morning to boost digestion.",
            "Practice 10 minutes of deep breathing to reduce stress.",
            "Take a short walk after meals to improve metabolism.",
            "Get at least 7-8 hours of sleep to support overall health.",
            "Eat seasonal fruits to boost immunity naturally.",
            "Stretch your body for 5 minutes after waking up.",
            "Avoid skipping breakfast for better energy levels.",
            "Stay hydrated – aim for at least 8 glasses of water daily."
        )

        for (tip in tips) {
            val tipData = hashMapOf(
                "tip" to tip
            )

            db.collection("daily_tips")
                .add(tipData)
                .addOnSuccessListener {
                    Log.d("Firestore", "Tip added successfully!")
                }
                .addOnFailureListener { e ->
                    Log.e("Firestore", "Error adding tip", e)
                }
        }
    }

    // object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment HomeFragment.
         */
        // TODO: Rename and change types and number of parameters
      //  @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HomeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }}

