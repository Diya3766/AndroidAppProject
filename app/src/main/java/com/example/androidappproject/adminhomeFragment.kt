package com.example.androidappproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [adminhomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class adminhomeFragment : Fragment() {
    private lateinit var db: FirebaseFirestore
    private lateinit var remediesCount: TextView
    private lateinit var categoriesCount: TextView

    private var remediesListener: ListenerRegistration? = null
    private var categoriesListener: ListenerRegistration? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_adminhome, container, false)

        db = FirebaseFirestore.getInstance()
        remediesCount = view.findViewById(R.id.remediesCount)
        categoriesCount = view.findViewById(R.id.categoriesCount)

        startListening()

        return view
    }

    private fun startListening() {
        // Real-time remedies count
        remediesListener = db.collection("Remedies")
            .addSnapshotListener { snapshot, e ->
                if (e == null && snapshot != null) {
                    remediesCount.text = "Remedies: ${snapshot.size()}"
                }
            }

        // Real-time categories count
        categoriesListener = db.collection("categories")
            .addSnapshotListener { snapshot, e ->
                if (e == null && snapshot != null) {
                    categoriesCount.text = "Categories: ${snapshot.size()}"
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        remediesListener?.remove()
        categoriesListener?.remove()
    }
}
