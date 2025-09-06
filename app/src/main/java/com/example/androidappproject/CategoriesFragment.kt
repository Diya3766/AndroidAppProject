package com.example.androidappproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CategoriesFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CategoriesFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CategoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_categories, container, false)
        recyclerView = view.findViewById(R.id.recyclerViewCategories)

        // Load categories from string-array
        val categoryNames = resources.getStringArray(R.array.remedy_categories)
        Toast.makeText(requireContext(), "Loaded ${categoryNames.size} categories", Toast.LENGTH_SHORT).show()

        val categoryList = categoryNames.map { name ->
            // Assign icons manually (map name → drawable)
            when (name) {
                "Skin Care" -> Category(name, R.drawable.img_12)
                "Infection" -> Category(name, R.drawable.img_13)
                "Diabetes" -> Category(name, R.drawable.img_14)
                "Infertility" -> Category(name, R.drawable.img_15)
                "Hair Care" -> Category(name, R.drawable.haircare)
                "Liver" -> Category(name, R.drawable.liver)
                "Thyroid" -> Category(name, R.drawable.thyroid)
                "Weight Loss" -> Category(name, R.drawable.weightloss)
                "Stomach Issues" -> Category(name, R.drawable.stomach)
                "General Wellness" -> Category(name, R.drawable.wellness)
                "Muscles" -> Category(name, R.drawable.muscles)
                "Heart" -> Category(name, R.drawable.heart)
                "Oral Care" -> Category(name, R.drawable.oral)
                else -> Category(name, R.drawable.ic_launcher_foreground)
            }
        }

        adapter = CategoryAdapter(categoryList) { category ->
            Toast.makeText(requireContext(), "Clicked: ${category.name}", Toast.LENGTH_SHORT).show()
            // here you can navigate to remedies list fragment
        }

        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        recyclerView.adapter = adapter

        return view
    }
}
//    companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment CategoriesFragment.
//         */
//        // TODO: Rename and change types and number of parameters
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            CategoriesFragment().apply {
//                arguments = Bundle().apply {
//                    putString(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
//                }
//            }
//    }
//}