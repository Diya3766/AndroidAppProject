package com.example.androidappproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidappproject.user.CategoriesFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

//class MainActivity3 : AppCompatActivity() {
//    private lateinit var auth: FirebaseAuth
//    var btn: Button? = null
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main3)
//
//     //  btn =findViewById(R.id.BTN1)
//     //   btn?.setOnClickListener {
//       //     Toast.makeText(this, "Button clicked", Toast.LENGTH_SHORT).show()
//        //    val intent = Intent(this, MainActivity6::class.java)
//       //     startActivity(intent)
//auth = FirebaseAuth.getInstance()
//            val emailEditText: EditText = findViewById(R.id.emailEditText)
//            val passwordEditText: EditText = findViewById(R.id.passwordEditText)
//            val BTN1: Button = findViewById(R.id.BTN1)
//        val signUpText: TextView = findViewById(R.id.sgntxt)
//
//        signUpText.setOnClickListener {
//            val intent = Intent(this, MainActivity4::class.java)
//            startActivity(intent)
//        }
//
//
//
//            BTN1.setOnClickListener {
//                val email = emailEditText.text.toString()
//                val password = passwordEditText.text.toString()
//
//                auth.signInWithEmailAndPassword(email, password)
//                    .addOnCompleteListener(this) { task ->
//                        if (task.isSuccessful) {
//                            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
//                            startActivity(Intent(this,MainActivity6::class.java))
//                            finish()
//                        } else {
//                            Toast.makeText(this, "Authentication Failed", Toast.LENGTH_SHORT).show()
//                        }
//                    }
//            }
//
//
//        }
//    }
//
//
//class MainActivity3 : AppCompatActivity() {
//    private lateinit var auth: FirebaseAuth
//    private lateinit var db: FirebaseFirestore
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main3)
//
//        auth = FirebaseAuth.getInstance()
//        db = FirebaseFirestore.getInstance()
//
//        val emailEditText: EditText = findViewById(R.id.emailEditText)
//        val passwordEditText: EditText = findViewById(R.id.passwordEditText)
//        val BTN1: Button = findViewById(R.id.BTN1)
//        val signUpText: TextView = findViewById(R.id.sgntxt)
//
//        // Navigate to signup screen
//        signUpText.setOnClickListener {
//            val intent = Intent(this, MainActivity4::class.java)
//            startActivity(intent)
//        }
//
//        // Login Button
//        BTN1.setOnClickListener {
//            val email = emailEditText.text.toString().trim()
//            val password = passwordEditText.text.toString().trim()
//
//            if (email.isEmpty() || password.isEmpty()) {
//                Toast.makeText(this, "Please enter email & password", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener
//            }
//
//            auth.signInWithEmailAndPassword(email, password)
//                .addOnCompleteListener(this) { task ->
//                    if (task.isSuccessful) {
//                        val uid = auth.currentUser?.uid
//                        if (uid != null) {
//                            // ✅ Fetch user type from Firestore
//                            db.collection("Users").document(uid).get()
//                                .addOnSuccessListener { document ->
//                                    if (document.exists()) {
//                                        val type = document.getString("type")
//
//                                        if (type == "admin") {
//                                            // ✅ Open Admin Activity
//                                            val intent = Intent(this, MainActivity6::class.java)
//                                            intent.putExtra("userType","admin")
//                                            startActivity(intent)
//                                        } else {
//                                            // ✅ Open User Activity
//                                            val intent = Intent(this, MainActivity6::class.java)
//                                            intent.putExtra("userType","user")
//                                            startActivity(intent)
//                                        }
//                                        finish()
//                                    } else {
//                                        Toast.makeText(this, "User record not found", Toast.LENGTH_SHORT).show()
//                                    }
//                                }
//                                .addOnFailureListener {
//                                    Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
//                                }
//                        }
//                    } else {
//                        Toast.makeText(this, "Authentication Failed", Toast.LENGTH_SHORT).show()
//                    }
//                }
//        }
//    }
//}
class MainActivity3 : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val emailEditText: EditText = findViewById(R.id.emailEditText)
        val passwordEditText: EditText = findViewById(R.id.passwordEditText)
        val BTN1: Button = findViewById(R.id.BTN1)
        val signUpText: TextView = findViewById(R.id.sgntxt)

        // Navigate to signup screen
        signUpText.setOnClickListener {
            val intent = Intent(this, MainActivity4::class.java)
            startActivity(intent)
        }

        // Login Button
        BTN1.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email & password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        val uid = auth.currentUser?.uid
                        if (uid != null) {
                            // ✅ Fetch user type from Firestore
                            db.collection("Users").document(uid).get()
                                .addOnSuccessListener { document ->
                                    if (document.exists()) {
                                        val type = document.getString("type")

                                        // ✅ Save role in SharedPreferences
                                        val sharedPref = getSharedPreferences("userPrefs", MODE_PRIVATE)
                                        val editor = sharedPref.edit()

                                        if (type == "admin") {
                                            editor.putBoolean("isAdmin", true)
                                            editor.apply()

                                            // ✅ Open Admin Activity
                                            val intent = Intent(this, MainActivity6::class.java)
                                            intent.putExtra("userType", "admin")
                                            startActivity(intent)
                                        } else {
                                            editor.putBoolean("isAdmin", false)
                                            editor.apply()

                                            // ✅ Open User Activity
                                            val intent = Intent(this, MainActivity6::class.java)
                                            intent.putExtra("userType", "user")
                                            startActivity(intent)
                                        }

                                        finish()
                                    } else {
                                        Toast.makeText(this, "User record not found", Toast.LENGTH_SHORT).show()
                                    }
                                }
                                .addOnFailureListener {
                                    Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
                                }
                        }
                    } else {
                        Toast.makeText(this, "Authentication Failed", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}