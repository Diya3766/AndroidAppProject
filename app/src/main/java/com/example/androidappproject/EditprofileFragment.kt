package com.example.androidappproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [EditprofileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */


class EditprofileFragment : Fragment() {

    private lateinit var nameEdit: EditText
    private lateinit var emailEdit: EditText
    private lateinit var contactEdit: EditText
    private lateinit var passwordEdit: EditText
    private lateinit var saveButton: Button

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_editprofile, container, false)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Initialize views
        nameEdit = view.findViewById(R.id.editName)
        emailEdit = view.findViewById(R.id.editEmail)
        contactEdit = view.findViewById(R.id.editContact)
        passwordEdit = view.findViewById(R.id.editPassword)
        saveButton = view.findViewById(R.id.buttonSAVE)

        // 1️⃣ Load data from bundle (if available)
        arguments?.let { bundle ->
            nameEdit.setText(bundle.getString("username", ""))
            emailEdit.setText(bundle.getString("email", ""))
            contactEdit.setText(bundle.getString("contact", ""))
            passwordEdit.setText(bundle.getString("password", ""))
        }

        // 2️⃣ Optionally also load latest data from Firestore
        loadUserData()

        // Save button click
        saveButton.setOnClickListener {
            updateProfile()
        }
    }

    // 🔹 Fetch and pre-fill user data from Firestore
    private fun loadUserData() {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show()
            return
        }

        db.collection("Users").document(uid) // ✅ match ProfileFragment
            .get()
            .addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    nameEdit.setText(document.getString("username") ?: "")
                    emailEdit.setText(document.getString("email") ?: "")
                    contactEdit.setText(document.getString("phone") ?: "")
                    passwordEdit.setText(document.getString("password") ?: "")
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Failed to load profile: ${e.message}", Toast.LENGTH_SHORT)
                    .show()
            }
    }

    // 🔹 Update user data in Firestore
    private fun updateProfile() {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedData = hashMapOf(
            "username" to nameEdit.text.toString().trim(),
            "email" to emailEdit.text.toString().trim(),
            "phone" to contactEdit.text.toString().trim(),
            "password" to passwordEdit.text.toString().trim()
        )

        db.collection("Users").document(uid) // ✅ same collection name
            .set(updatedData, SetOptions.merge())
            .addOnSuccessListener {
                Toast.makeText(context, "Profile updated successfully ✅", Toast.LENGTH_SHORT).show()
                // Go back to ProfileFragment
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Failed to update: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}


   // companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment EditprofileFragment.
         */
        // TODO: Rename and change types and number of parameters
      //  @JvmStatic
      //  fun newInstance(param1: String, param2: String) =
       //     EditprofileFragment().apply {
            //    arguments = Bundle().apply {
               //     putString(ARG_PARAM1, param1)
                //    putString(ARG_PARAM2, param2)
             //   }
          //  }
   // }
