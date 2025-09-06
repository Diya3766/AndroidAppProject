package com.example.androidappproject

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ProfileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
//class ProfileFragment : Fragment() {
//    private lateinit var auth: FirebaseAuth
//    private lateinit var db: FirebaseFirestore
//
//    private lateinit var userName: TextView
//    private lateinit var usernameTV: TextView
//    private lateinit var emailTV: TextView
//    private lateinit var phoneTV: TextView
//    private lateinit var passwordTV: TextView
//
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        return inflater.inflate(R.layout.fragment_profile, container, false)
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//
//        // Initialize Firebase
//        auth = FirebaseAuth.getInstance()
//        db = FirebaseFirestore.getInstance()
//
//        // Connect with TextViews in XML layout
//        val usernameTV = view.findViewById<TextView>(R.id.profilename)
//        val emailTV = view.findViewById<TextView>(R.id.profilemail)
//        val phoneTV = view.findViewById<TextView>(R.id.profilecontact)
//        val passwordTV = view.findViewById<TextView>(R.id.passprofile)
//        val userName = view.findViewById<TextView>(R.id.userName)
//        val profile = view.findViewById<TextView>(R.id.profile)
//
//        val uid = auth.currentUser?.uid
//        if (uid != null) {
//            db.collection("Users").document(uid).get()
//                .addOnSuccessListener { document ->
//                    if (document != null && document.exists()) {
//                        val username = document.getString("username")
//                        val email = document.getString("email")
//                        val phone = document.getString("phone")
//                        val password = document.getString("password") // If you store it
//
//                        // Set values to TextViews
//                        usernameTV.text = username
//                        userName.text = username
//                        emailTV.text = email
//                        phoneTV.text = phone
//                        passwordTV.text = password ?: "***"  // Optional password hiding
//
//                        // Navigate to edit profile fragment on click
//                        profile.setOnClickListener {
//                            val editFragment = EditprofileFragment()
////                            val bundle = Bundle().apply {
////                                putString("name", username)
////                                putString("email", email)
////                                putString("contact", phone)
////                                putString("password", password)
////                            }
////                            editFragment.arguments = bundle
////                            parentFragmentManager.beginTransaction()
////                                .replace(R.id.fragment_container, editFragment)
////                                .addToBackStack(null)
////                                .commit()
//                            val bundle = Bundle().apply {
//                                putString("username", username)
//                                putString("email", email)
//                                putString("contact", phone)
//                                putString("password", password)
//                            }
//
//                            val editProfileFragment = EditprofileFragment()
//                            editProfileFragment.arguments = bundle
//
//
//                            findNavController().navigate(R.id.action_profileFragment_to_editProfileFragment, bundle)
//                        }
//
//                    } else {
//                        Toast.makeText(context, "Profile not found", Toast.LENGTH_SHORT).show()
//                    }
//                }
//                .addOnFailureListener {
//                    Toast.makeText(context, "Failed to load profile", Toast.LENGTH_SHORT).show()
//                }
//        }
//    }
//    }
//
class ProfileFragment : Fragment() {
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var userName: TextView
    private lateinit var usernameTV: TextView
    private lateinit var emailTV: TextView
    private lateinit var phoneTV: TextView
    private lateinit var passwordTV: TextView
    private lateinit var profileButton: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Connect with TextViews in XML layout
        usernameTV = view.findViewById(R.id.profilename)
        emailTV = view.findViewById(R.id.profilemail)
        phoneTV = view.findViewById(R.id.profilecontact)
        passwordTV = view.findViewById(R.id.passprofile)
        userName = view.findViewById(R.id.userName)
       profileButton = view.findViewById(R.id.editProfileButton)

        profileButton.setOnClickListener {

            val bundle = Bundle().apply {
                putString("username", usernameTV.text.toString())
                putString("email", emailTV.text.toString())
                putString("contact", phoneTV.text.toString())
                putString("password", passwordTV.text.toString())
            }
            findNavController().navigate(R.id.action_profileFragment_to_editUserFragment)
        }
        val uid = auth.currentUser?.uid
        if (uid != null) {
            db.collection("Users").document(uid).get()
                .addOnSuccessListener { document ->
                    if (document != null && document.exists()) {
                        val username = document.getString("username")
                        val email = document.getString("email")
                        val phone = document.getString("phone")
                        val password = document.getString("password") // If you store it

                        // Set values to TextViews
                        usernameTV.text = username
                        userName.text = username
                        emailTV.text = email
                        phoneTV.text = phone
                        passwordTV.text = password ?: "*"  // Optional password hiding

                        // Navigate to edit profile fragment on click


                    } else {
                        Toast.makeText(context, "Profile not found", Toast.LENGTH_SHORT).show()
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(context, "Failed to load profile", Toast.LENGTH_SHORT).show()
                }
        }
    }
}


  //  companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ProfileFragment.
         */
        // TODO: Rename and change types and number of parameters
      //  @JvmStatic
      //  fun newInstance(param1: String, param2: String) =
        //    ProfileFragment().apply {
              //  arguments = Bundle().apply {
               //     putString(ARG_PARAM1, param1)
               //     putString(ARG_PARAM2, param2)
            //    }
        //    }
   // }
//}