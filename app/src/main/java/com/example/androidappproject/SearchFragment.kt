package com.example.androidappproject

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [SearchFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class SearchFragment : Fragment() {
    private lateinit var searchEditText: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var remedyAdapter: RemedySearchAdapter
    private var remedyList = mutableListOf<Remedy>()
    private var filteredList = mutableListOf<Remedy>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_search, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        searchEditText = view.findViewById(R.id.searchEditText)
        recyclerView = view.findViewById(R.id.searchRecyclerView)

        // Setup adapter with empty onUpdate/onDelete and click toast
        remedyAdapter = RemedySearchAdapter(
            filteredList,
            onUpdate = {}, // Not needed in SearchFragment
            onDelete = {}, // Not needed in SearchFragment
            onItemClick = { remedy ->
                Toast.makeText(requireContext(), "Clicked: ${remedy.remedy}", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = remedyAdapter

        fetchAllRemediesFromFirestore()

        // Add listener to filter list as user types
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterRemedies(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun fetchAllRemediesFromFirestore() {
        FirebaseFirestore.getInstance().collection("Remedies")
            .get()
            .addOnSuccessListener { result ->
                remedyList.clear()
                for (document in result) {
                    val remedy = document.toObject(Remedy::class.java)
                    remedyList.add(remedy)
                }

                filteredList.clear()
                filteredList.addAll(remedyList)
                remedyAdapter.notifyDataSetChanged()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to fetch remedies", Toast.LENGTH_SHORT).show()
            }
    }

    private fun filterRemedies(query: String) {
        filteredList.clear()
        if (query.isEmpty()) {
            filteredList.addAll(remedyList)
        } else {
            val lowerQuery = query.lowercase()
            val matched = remedyList.filter {
                it.remedy.lowercase().contains(lowerQuery)
            }
            filteredList.addAll(matched)
        }
        remedyAdapter.notifyDataSetChanged()
    }
}

   // companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment SearchFragment.
         */
        // TODO: Rename and change types and number of parameters
     //   @JvmStatic
     //   fun newInstance(param1: String, param2: String) =
      //      SearchFragment().apply {
           //     arguments = Bundle().apply {
               //     putString(ARG_PARAM1, param1)
                 //   putString(ARG_PARAM2, param2)
              //  }
         //   }
 //   }
