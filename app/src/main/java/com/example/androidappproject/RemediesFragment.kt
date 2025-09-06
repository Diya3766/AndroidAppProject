package com.example.androidappproject

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.firestore.FirebaseFirestore
import android.app.DatePickerDialog
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
// * A simple [Fragment] subclass.
// * Use the [RemediesFragment.newInstance] factory method to
// * create an instance of this fragment.
// */
//class RemediesFragment : Fragment() {
//    private lateinit var recyclerView: RecyclerView
//    private lateinit var adapter: RemedyAdapter
//    private lateinit var remedyList: MutableList<Remedy>
//    private lateinit var db: FirebaseFirestore
//    private lateinit var btnAddRemedy: Button
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        return inflater.inflate(R.layout.fragment_remedies, container, false)
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        recyclerView = view.findViewById(R.id.recyclerView)
//        remedyList = mutableListOf()
//        db = FirebaseFirestore.getInstance()
//
//
//        recyclerView.layoutManager = LinearLayoutManager(requireContext())
//       adapter = RemedyAdapter(remedyList,
//            onUpdate = { remedy -> showUpdateDialog(remedy) },
//            onDelete = { remedy -> showDeleteDialog(remedy) },
//           onItemClick = {remedy ->
//               val bundle = Bundle().apply {
//                   putString("remedy", remedy.remedy)
//                   putString("date", remedy.date)
//                   putString("description", remedy.description)
//                   putString("ingredients", remedy.ingredients)
//                   putString("category", remedy.category)
//                   putString("imageUrl", remedy.imageUrl)
//                   putString("id", remedy.id)
//               }
//               val detailsFragment = fragment_remedy_details()
//               detailsFragment.arguments = bundle
//
//               parentFragmentManager.beginTransaction()
//                   .replace(R.id.fragment_container, detailsFragment)
//                   .addToBackStack(null)
//                   .commit()
//
//           }
//
//        )
//        recyclerView.adapter = adapter
//
//        val floatingActionButton = view.findViewById<FloatingActionButton>(R.id.fabAdd)
//        floatingActionButton.setOnClickListener {
//           showAddRemedyDialogue()
//        }
//
//        fetchRemedies()
//    }
//    private fun showAddRemedyDialogue() {
//        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialogue_add_remedy, null)
////val dialogBuilder = AlertDialog.Builder(requireContext()).setView(dialogView).setTitle("Add Remedy")
//
//        val spinner = dialogView.findViewById<Spinner>(R.id.etCategory)
//
//        val adapter = ArrayAdapter.createFromResource(
//            requireContext(),
//            R.array.remedy_categories, // defined in strings.xml
//            android.R.layout.simple_spinner_item
//        )
//        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
//        spinner.adapter = adapter
//
//        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
//        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
//        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
//        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
////       val etCategory = dialogView.findViewById<spinner>(R.id.etCategory)
//        val categoryPosition = adapter.getPosition(remedy.category)
//        spinner.setSelection(categoryPosition)
//
//
//
////  DatePickerDialog
//        etDate.setOnClickListener {
//            val calendar = Calendar.getInstance()
//            val datePicker = DatePickerDialog(
//                requireContext(),
//                { _, year, month, dayOfMonth ->
//                    etDate.setText("$dayOfMonth/${month + 1}/$year")
//                },
//                calendar.get(Calendar.YEAR),
//                calendar.get(Calendar.MONTH),
//                calendar.get(Calendar.DAY_OF_MONTH)
//            )
//            datePicker.show()
//        }
//        val dialogBuilder = AlertDialog.Builder(requireContext())
//            .setView(dialogView)
//            .setCancelable(false)
//            .setPositiveButton("Add") { dialogInterface, _ ->
//                val remedyText = etRemedy.text.toString()
//                val dateText = etDate.text.toString()
//                val descriptionText = etDescription.text.toString()
//                val ingredientsText = etIngredients.text.toString()
//                val categoryText = spinner.selectedItem.toString()
//
//                if (remedyText.isNotEmpty() && dateText.isNotEmpty() &&
//                    descriptionText.isNotEmpty() && ingredientsText.isNotEmpty() &&
//                    categoryText.isNotEmpty()
//                ) {
//                    val newRemedy = Remedy(
//                        remedy = remedyText,
//                        date = dateText,
//                        description = descriptionText,
//                        ingredients = ingredientsText,
//                        category = categoryText,
//
//                    )
//
//                    db.collection("Remedies")
//                        .add(newRemedy)
//                        .addOnSuccessListener { documentReference ->
//                            newRemedy.id = documentReference.id
//                            remedyList.add(newRemedy)
//                            adapter.notifyItemInserted(remedyList.size - 1)
//                            Toast.makeText(requireContext(), "Remedy Added", Toast.LENGTH_SHORT).show()
//                        }
//                        .addOnFailureListener {
//                            Toast.makeText(requireContext(), "Failed to add", Toast.LENGTH_SHORT).show()
//                        }
//                } else {
//                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
//                }
//                dialogInterface.dismiss()
//            }
//
//            .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
//
//        val dialog = dialogBuilder.create()
//        dialog.show()
//    }
//
//
//    private fun fetchRemedies() {
//        db.collection("Remedies")
////            .whereEqualTo()
//            .get()
//            .addOnSuccessListener { result ->
//                remedyList.clear()
//                for (document in result) {
//                    val remedy = document.toObject(Remedy::class.java)
//                    remedy.id = document.id
//                    remedyList.add(remedy)
//                }
//                adapter.notifyDataSetChanged()
//            }
//    }
//
//    private fun showUpdateDialog(remedy: Remedy) {
//        val dialogView = LayoutInflater.from(requireContext())
//            .inflate(R.layout.dialogue_add_remedy, null)
//
//        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
//        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
//        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
//        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
////        val etCategory = dialogView.findViewById<EditText>(R.id.etCategory)
//
//        etRemedy.setText(remedy.remedy)
//        etDate.setText(remedy.date)
//        etDescription.setText(remedy.description)
//        etIngredients.setText(remedy.ingredients)
////        etCategory.setText(remedy.category)
//
//// DatePickerDialog
//        etDate.setOnClickListener {
//            val calendar = Calendar.getInstance()
//            val datePicker = DatePickerDialog(
//                requireContext(),
//                { _, year, month, dayOfMonth ->
//                    etDate.setText("$dayOfMonth/${month + 1}/$year")
//                },
//                calendar.get(Calendar.YEAR),
//                calendar.get(Calendar.MONTH),
//                calendar.get(Calendar.DAY_OF_MONTH)
//            )
//            datePicker.show()
//        }
//
//        AlertDialog.Builder(requireContext())
//            .setTitle("Update Remedy")
//            .setView(dialogView)
//            .setPositiveButton("Update") { _, _ ->
//                val updatedData = mapOf(
//                    "remedy" to etRemedy.text.toString(),
//                    "date" to etDate.text.toString(),
//                    "description" to etDescription.text.toString(),
//                    "ingredients" to etIngredients.text.toString(),
//                    "category" to spinner.selectedItem.toString()
//                )
//
//                db.collection("Remedies").document(remedy.id!!)
//                    .update(updatedData)
//                    .addOnSuccessListener {
//                        Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show()
//                        fetchRemedies()
//                    }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
//
//    private fun showDeleteDialog(remedy: Remedy) {
//        AlertDialog.Builder(requireContext())
//            .setTitle("Delete Remedy")
//            .setMessage("Are you sure you want to delete this remedy?")
//            .setPositiveButton("Delete") { _, _ ->
//                db.collection("Remedies").document(remedy.id!!)
//                    .delete()
//                    .addOnSuccessListener {
//                        Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
//                        fetchRemedies()
//                    }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//
//        // object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment HomeFragment.
//         */
//        // TODO: Rename and change types and number of parameters
//        //  @JvmStatic
//        //   fun newInstance(param1: String, param2: String) =
//        //      HomeFragment().apply {
//        // arguments = Bundle().apply {
//        //  putString(ARG_PARAM1, param1)
//        //    putString(ARG_PARAM2, param2)
//
//
//
//    }
//}
//
//
//
//
//
//
//   // override fun onCreateView(
//     //   inflater: LayoutInflater, container: ViewGroup?,
//     //   savedInstanceState: Bundle?
//   // ): View? {
//        // Inflate the layout for this fragment
//     //   return inflater.inflate(R.layout.fragment_home, container, false)
//  //  }
//
//
//
//
//Second Code
//class RemediesFragment : Fragment() {
//    private lateinit var recyclerView: RecyclerView
//    private lateinit var adapter: RemedyAdapter
//    private lateinit var remedyList: MutableList<Remedy>
//    private lateinit var db: FirebaseFirestore
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        return inflater.inflate(R.layout.fragment_remedies, container, false)
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        recyclerView = view.findViewById(R.id.recyclerView)
//        remedyList = mutableListOf()
//        db = FirebaseFirestore.getInstance()
//
//        recyclerView.layoutManager = LinearLayoutManager(requireContext())
//        adapter = RemedyAdapter(remedyList,
//            onUpdate = { remedy -> showUpdateDialog(remedy) },
//            onDelete = { remedy -> showDeleteDialog(remedy) },
//            onItemClick = { remedy ->
//                val bundle = Bundle().apply {
//                    putString("remedy", remedy.remedy)
//                    putString("date", remedy.date)
//                    putString("description", remedy.description)
//                    putString("ingredients", remedy.ingredients)
//                    putString("category", remedy.category)
//                    putString("imageUrl", remedy.imageUrl)
//                    putString("id", remedy.id)
//                }
//                val detailsFragment = fragment_remedy_details()
//                detailsFragment.arguments = bundle
//
//                parentFragmentManager.beginTransaction()
//                    .replace(R.id.nav_host_fragment_activity, detailsFragment)
//                    .addToBackStack(null)
//                    .commit()
//            }
//        )
//        recyclerView.adapter = adapter
//
//        val fabAdd = view.findViewById<FloatingActionButton>(R.id.fabAdd)
//        fabAdd.setOnClickListener {
//            showAddRemedyDialogue()
//        }
//
//        fetchRemedies()
//    }
//
//    private fun showAddRemedyDialogue() {
//        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialogue_add_remedy, null)
//
//        val spinner = dialogView.findViewById<Spinner>(R.id.spCategory)
//        val spinnerAdapter = ArrayAdapter<String>(
//            requireContext(),
//            android.R.layout.simple_spinner_dropdown_item,
////            R.array.remedy_categories,
//            resources.getStringArray(R.array.remedy_categories)
//            )
//        spinner.adapter = spinnerAdapter
//
//        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
//        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
//        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
//        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
//
//        etDate.setOnClickListener {
//            val calendar = Calendar.getInstance()
//            val datePicker = DatePickerDialog(
//                requireContext(),
//                { _, year, month, dayOfMonth ->
//                    etDate.setText("$dayOfMonth/${month + 1}/$year")
//                },
//                calendar.get(Calendar.YEAR),
//                calendar.get(Calendar.MONTH),
//                calendar.get(Calendar.DAY_OF_MONTH)
//            )
//            datePicker.show()
//        }
//        val dialogBuilder = AlertDialog.Builder(requireContext())
//            .setView(dialogView)
//            .setCancelable(false)
//            .setPositiveButton("Add") { dialogInterface, _ ->
//                val remedyText = etRemedy.text.toString()
//                val dateText = etDate.text.toString()
//                val descriptionText = etDescription.text.toString()
//                val ingredientsText = etIngredients.text.toString()
//                val categoryText = spinner.selectedItem.toString()
//
//                if (remedyText.isNotEmpty() && dateText.isNotEmpty() &&
//                    descriptionText.isNotEmpty() && ingredientsText.isNotEmpty() &&
//                    categoryText.isNotEmpty()
//                ) {
//                    val newRemedy = Remedy(
//                        remedy = remedyText,
//                        date = dateText,
//                        description = descriptionText,
//                        ingredients = ingredientsText,
//                        category = categoryText
//                    )
//
//                    db.collection("Remedies")
//                        .add(newRemedy)
//                        .addOnSuccessListener { documentRef ->
//                            newRemedy.id = documentRef.id
//                            remedyList.add(newRemedy)
//                            adapter.notifyItemInserted(remedyList.size - 1)
//                            recyclerView.scrollToPosition(remedyList.size - 1)
//                            Toast.makeText(requireContext(), "Remedy Added", Toast.LENGTH_SHORT).show()
//                        }
//                        .addOnFailureListener {
//                            Toast.makeText(requireContext(), "Failed to add", Toast.LENGTH_SHORT).show()
//                        }
//                } else {
//                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
//                }
//                dialogInterface.dismiss()
//            }
//            .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
//
//        val dialog = dialogBuilder.create()
//        dialog.show()
//    }
//
//    private fun fetchRemedies() {
//        db.collection("Remedies")
//            .get()
//            .addOnSuccessListener { result ->
//                remedyList.clear()
//                for (document in result) {
//                    val remedy = document.toObject(Remedy::class.java)
//                    remedy.id = document.id
//                    remedyList.add(remedy)
//                }
//                adapter.notifyDataSetChanged()
//            }
//    }
//
//    private fun showUpdateDialog(remedy: Remedy) {
//        val dialogView = LayoutInflater.from(requireContext())
//            .inflate(R.layout.dialogue_add_remedy, null)
//
//        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
//        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
//        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
//        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
//        val spinner = dialogView.findViewById<Spinner>(R.id.spCategory)
//
//        val spinnerAdapter = ArrayAdapter.createFromResource(
//            requireContext(),
//            R.array.remedy_categories,
//            android.R.layout.simple_spinner_item
//        )
//        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
//        spinner.adapter = spinnerAdapter
//
//        // Set previous values
//        etRemedy.setText(remedy.remedy)
//        etDate.setText(remedy.date)
//        etDescription.setText(remedy.description)
//        etIngredients.setText(remedy.ingredients)
//        val categoryPosition = spinnerAdapter.getPosition(remedy.category)
//        spinner.setSelection(categoryPosition)
//
//        etDate.setOnClickListener {
//            val calendar = Calendar.getInstance()
//            val datePicker = DatePickerDialog(
//                requireContext(),
//                { _, year, month, dayOfMonth ->
//                    etDate.setText("$dayOfMonth/${month + 1}/$year")
//                },
//                calendar.get(Calendar.YEAR),
//                calendar.get(Calendar.MONTH),
//                calendar.get(Calendar.DAY_OF_MONTH)
//            )
//            datePicker.show()
//        }
//
//        AlertDialog.Builder(requireContext())
//            .setTitle("Update Remedy")
//            .setView(dialogView)
//            .setPositiveButton("Update") { _, _ ->
//                val updatedData = mapOf(
//                    "remedy" to etRemedy.text.toString(),
//                    "date" to etDate.text.toString(),
//                    "description" to etDescription.text.toString(),
//                    "ingredients" to etIngredients.text.toString(),
//                    "category" to spinner.selectedItem.toString()
//                )
//
//                remedy.id?.let { id ->
//                    db.collection("Remedies").document(id)
//                        .update(updatedData)
//                        .addOnSuccessListener {
//                            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show()
//                            fetchRemedies()
//                        }
//                }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
//
//    private fun showDeleteDialog(remedy: Remedy) {
//        AlertDialog.Builder(requireContext())
//            .setTitle("Delete Remedy")
//            .setMessage("Are you sure you want to delete this remedy?")
//            .setPositiveButton("Delete") { _, _ ->
//                remedy.id?.let { id ->
//                    db.collection("Remedies").document(id)
//                        .delete()
//                        .addOnSuccessListener {
//                            Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
//                            fetchRemedies()
//                        }
//                }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
//}
//Third code
//class RemediesFragment : Fragment() {
//    private lateinit var recyclerView: RecyclerView
//    private lateinit var adapter: RemedyAdapter
//    private lateinit var remedyList: MutableList<Remedy>
//    private lateinit var db: FirebaseFirestore
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        return inflater.inflate(R.layout.fragment_remedies, container, false)
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        recyclerView = view.findViewById(R.id.recyclerView)
//        remedyList = mutableListOf()
//        db = FirebaseFirestore.getInstance()
//
//        recyclerView.layoutManager = LinearLayoutManager(requireContext())
//        adapter = RemedyAdapter(remedyList,
//            onUpdate = { remedy -> showUpdateDialog(remedy) },
//            onDelete = { remedy -> showDeleteDialog(remedy) },
//            onItemClick = { remedy ->
//                val bundle = Bundle().apply {
//                    putString("remedy", remedy.remedy)
//                    putString("date", remedy.date)
//                    putString("description", remedy.description)
//                    putString("ingredients", remedy.ingredients)
//                    putString("category", remedy.category)
//                    putString("imageUrl", remedy.imageUrl)
//                    putString("id", remedy.id)
//                }
//                val detailsFragment = fragment_remedy_details()
//                detailsFragment.arguments = bundle
//
//                parentFragmentManager.beginTransaction()
//                    .replace(R.id.nav_host_fragment_activity, detailsFragment)
//                    .addToBackStack(null)
//                    .commit()
//            }
//        )
//        recyclerView.adapter = adapter
//
//        val fabAdd = view.findViewById<FloatingActionButton>(R.id.fabAdd)
//        fabAdd.setOnClickListener {
//            showAddRemedyDialog()
//        }
//
//        fetchRemedies()
//    }
//
//    private fun showAddRemedyDialog() {
//        val dialogView = LayoutInflater.from(requireContext())
//            .inflate(R.layout.dialogue_add_remedy, null)
//
//        val spinner = dialogView.findViewById<Spinner>(R.id.spCategory)
//        val spinnerAdapter = ArrayAdapter(
//            requireContext(),
//            android.R.layout.simple_spinner_dropdown_item,
//            resources.getStringArray(R.array.remedy_categories)
//        )
//        spinner.adapter = spinnerAdapter
//
//        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
//        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
//        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
//        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
//
//        etDate.setOnClickListener {
//            val calendar = Calendar.getInstance()
//            val datePicker = DatePickerDialog(
//                requireContext(),
//                { _, year, month, dayOfMonth ->
//                    etDate.setText("$dayOfMonth/${month + 1}/$year")
//                },
//                calendar.get(Calendar.YEAR),
//                calendar.get(Calendar.MONTH),
//                calendar.get(Calendar.DAY_OF_MONTH)
//            )
//            datePicker.show()
//        }
//
//        val dialogBuilder = AlertDialog.Builder(requireContext())
//            .setView(dialogView)
//            .setCancelable(false)
//            .setPositiveButton("Add") { dialogInterface, _ ->
//                val remedyText = etRemedy.text.toString().trim()
//                val dateText = etDate.text.toString().trim()
//                val descriptionText = etDescription.text.toString().trim()
//                val ingredientsText = etIngredients.text.toString().trim()
//                val categoryText = spinner.selectedItem.toString()
//
//                if (remedyText.isNotEmpty() && dateText.isNotEmpty() &&
//                    descriptionText.isNotEmpty() && ingredientsText.isNotEmpty() &&
//                    categoryText.isNotEmpty()
//                ) {
//                    val remedyId = db.collection("Remedies").document().id
//
//                    val newRemedyMap = hashMapOf(
//                        "id" to remedyId,
//                        "remedy" to remedyText,
//                        "date" to dateText,
//                        "description" to descriptionText,
//                        "ingredients" to ingredientsText,
//                        "category" to categoryText,
//                        "imageUrl" to "",
//
//                        // ⭐ Default values
//                        "ratingSum" to 0.0,
//                        "ratingCount" to 0L,
//                        "avgRating" to 0.0,
//                        "favoritesCount" to 0L
//                    )
//
//                    db.collection("Remedies").document(remedyId)
//                        .set(newRemedyMap)
//                        .addOnSuccessListener {
//                            Toast.makeText(requireContext(), "Remedy Added", Toast.LENGTH_SHORT).show()
//
//                            val remedyObj = Remedy(
//                                id = remedyId,
//                                remedy = remedyText,
//                                date = dateText,
//                                description = descriptionText,
//                                ingredients = ingredientsText,
//                                category = categoryText,
//                                imageUrl = ""
//                            )
//                            remedyList.add(remedyObj)
//                            adapter.notifyItemInserted(remedyList.size - 1)
//                            recyclerView.scrollToPosition(remedyList.size - 1)
//                        }
//                        .addOnFailureListener {
//                            Toast.makeText(requireContext(), "Failed to add", Toast.LENGTH_SHORT).show()
//                        }
//                } else {
//                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
//                }
//                dialogInterface.dismiss()
//            }
//            .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
//
//        dialogBuilder.create().show()
//    }
//
//    private fun fetchRemedies() {
//        db.collection("Remedies")
//            .get()
//            .addOnSuccessListener { result ->
//                remedyList.clear()
//                for (document in result) {
//                    val remedy = document.toObject(Remedy::class.java)
//                    remedy.id = document.id
//                    remedyList.add(remedy)
//                }
//                adapter.notifyDataSetChanged()
//            }
//    }
//
//    private fun showUpdateDialog(remedy: Remedy) {
//        val dialogView = LayoutInflater.from(requireContext())
//            .inflate(R.layout.dialogue_add_remedy, null)
//
//        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
//        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
//        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
//        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
//        val spinner = dialogView.findViewById<Spinner>(R.id.spCategory)
//
//        val spinnerAdapter = ArrayAdapter.createFromResource(
//            requireContext(),
//            R.array.remedy_categories,
//            android.R.layout.simple_spinner_item
//        )
//        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
//        spinner.adapter = spinnerAdapter
//
//        // Pre-fill old values
//        etRemedy.setText(remedy.remedy)
//        etDate.setText(remedy.date)
//        etDescription.setText(remedy.description)
//        etIngredients.setText(remedy.ingredients)
//        val categoryPosition = spinnerAdapter.getPosition(remedy.category)
//        spinner.setSelection(categoryPosition)
//
//        etDate.setOnClickListener {
//            val calendar = Calendar.getInstance()
//            val datePicker = DatePickerDialog(
//                requireContext(),
//                { _, year, month, dayOfMonth ->
//                    etDate.setText("$dayOfMonth/${month + 1}/$year")
//                },
//                calendar.get(Calendar.YEAR),
//                calendar.get(Calendar.MONTH),
//                calendar.get(Calendar.DAY_OF_MONTH)
//            )
//            datePicker.show()
//        }
//
//        AlertDialog.Builder(requireContext())
//            .setTitle("Update Remedy")
//            .setView(dialogView)
//            .setPositiveButton("Update") { _, _ ->
//                val updatedData = mapOf(
//                    "remedy" to etRemedy.text.toString(),
//                    "date" to etDate.text.toString(),
//                    "description" to etDescription.text.toString(),
//                    "ingredients" to etIngredients.text.toString(),
//                    "category" to spinner.selectedItem.toString()
//                )
//
//                remedy.id?.let { id ->
//                    db.collection("Remedies").document(id)
//                        .update(updatedData)
//                        .addOnSuccessListener {
//                            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show()
//                            fetchRemedies()
//                        }
//                }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
//
//    private fun showDeleteDialog(remedy: Remedy) {
//        AlertDialog.Builder(requireContext())
//            .setTitle("Delete Remedy")
//            .setMessage("Are you sure you want to delete this remedy?")
//            .setPositiveButton("Delete") { _, _ ->
//                remedy.id?.let { id ->
//                    db.collection("Remedies").document(id)
//                        .delete()
//                        .addOnSuccessListener {
//                            Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
//                            fetchRemedies()
//                        }
//                }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
//}
class RemediesFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RemedyAdapter
    private lateinit var remedyList: MutableList<Remedy>
    private lateinit var db: FirebaseFirestore

    // ⭐ Add admin check variable
    private var isAdmin: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_remedies, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        remedyList = mutableListOf()
        db = FirebaseFirestore.getInstance()

        // ⭐ Read from SharedPreferences (save "isAdmin" when user logs in)
        val sharedPref = activity?.getSharedPreferences("userPrefs", AppCompatActivity.MODE_PRIVATE)
        isAdmin = sharedPref?.getBoolean("isAdmin", false) ?: false

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = RemedyAdapter(
            list = remedyList,
            isAdmin = isAdmin,   // ⭐ pass admin flag to adapter
            onUpdate = { remedy -> showUpdateDialog(remedy) },
            onDelete = { remedy -> showDeleteDialog(remedy) },
            onItemClick = { remedy ->
                val bundle = Bundle().apply {
                    putString("remedy", remedy.remedy)
                    putString("date", remedy.date)
                    putString("description", remedy.description)
                    putString("ingredients", remedy.ingredients)
                    putString("category", remedy.category)
                    putString("imageUrl", remedy.imageUrl)
                    putString("id", remedy.id)
                }
                val detailsFragment = fragment_remedy_details()
                detailsFragment.arguments = bundle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.nav_host_fragment_activity, detailsFragment)
                    .addToBackStack(null)
                    .commit()
            }
        )
        recyclerView.adapter = adapter

        // ⭐ Only admins see the "Add" FAB
        val fabAdd = view.findViewById<FloatingActionButton>(R.id.fabAdd)
        if (isAdmin) {
            fabAdd.visibility = View.VISIBLE
            fabAdd.setOnClickListener { showAddRemedyDialog() }
        } else {
            fabAdd.visibility = View.GONE
        }

        fetchRemedies()
    }

    private fun showAddRemedyDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialogue_add_remedy, null)

        val spinner = dialogView.findViewById<Spinner>(R.id.spCategory)
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            resources.getStringArray(R.array.remedy_categories)
        )
        spinner.adapter = spinnerAdapter

        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)

        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                requireContext(),
                { _, year, month, dayOfMonth ->
                    etDate.setText("$dayOfMonth/${month + 1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        val dialogBuilder = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setCancelable(false)
            .setPositiveButton("Add") { dialogInterface, _ ->
                val remedyText = etRemedy.text.toString().trim()
                val dateText = etDate.text.toString().trim()
                val descriptionText = etDescription.text.toString().trim()
                val ingredientsText = etIngredients.text.toString().trim()
                val categoryText = spinner.selectedItem.toString()

                if (remedyText.isNotEmpty() && dateText.isNotEmpty() &&
                    descriptionText.isNotEmpty() && ingredientsText.isNotEmpty() &&
                    categoryText.isNotEmpty()
                ) {
                    val remedyId = db.collection("Remedies").document().id

                    val newRemedyMap = hashMapOf(
                        "id" to remedyId,
                        "remedy" to remedyText,
                        "date" to dateText,
                        "description" to descriptionText,
                        "ingredients" to ingredientsText,
                        "category" to categoryText,
                        "imageUrl" to "",
                        "ratingSum" to 0.0,
                        "ratingCount" to 0L,
                        "avgRating" to 0.0,
                        "favoritesCount" to 0L
                    )

                    db.collection("Remedies").document(remedyId)
                        .set(newRemedyMap)
                        .addOnSuccessListener {
                            Toast.makeText(requireContext(), "Remedy Added", Toast.LENGTH_SHORT).show()

                            val remedyObj = Remedy(
                                id = remedyId,
                                remedy = remedyText,
                                date = dateText,
                                description = descriptionText,
                                ingredients = ingredientsText,
                                category = categoryText,
                                imageUrl = ""
                            )
                            remedyList.add(remedyObj)
                            adapter.notifyItemInserted(remedyList.size - 1)
                            recyclerView.scrollToPosition(remedyList.size - 1)
                        }
                        .addOnFailureListener {
                            Toast.makeText(requireContext(), "Failed to add", Toast.LENGTH_SHORT).show()
                        }
                } else {
                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                }
                dialogInterface.dismiss()
            }
            .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }

        dialogBuilder.create().show()
    }

    private fun fetchRemedies() {
        db.collection("Remedies")
            .get()
            .addOnSuccessListener { result ->
                remedyList.clear()
                for (document in result) {
                    val remedy = document.toObject(Remedy::class.java)
                    remedy.id = document.id
                    remedyList.add(remedy)
                }
                adapter.notifyDataSetChanged()
            }
    }

    private fun showUpdateDialog(remedy: Remedy) {
        if (!isAdmin) return  // ⭐ Prevent access for non-admins

        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialogue_add_remedy, null)

        val etRemedy = dialogView.findViewById<EditText>(R.id.etRemedy)
        val etDate = dialogView.findViewById<EditText>(R.id.etDate)
        val etDescription = dialogView.findViewById<EditText>(R.id.etDescription)
        val etIngredients = dialogView.findViewById<EditText>(R.id.etIngredients)
        val spinner = dialogView.findViewById<Spinner>(R.id.spCategory)

        val spinnerAdapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.remedy_categories,
            android.R.layout.simple_spinner_item
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = spinnerAdapter

        etRemedy.setText(remedy.remedy)
        etDate.setText(remedy.date)
        etDescription.setText(remedy.description)
        etIngredients.setText(remedy.ingredients)
        val categoryPosition = spinnerAdapter.getPosition(remedy.category)
        spinner.setSelection(categoryPosition)

        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                requireContext(),
                { _, year, month, dayOfMonth ->
                    etDate.setText("$dayOfMonth/${month + 1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Update Remedy")
            .setView(dialogView)
            .setPositiveButton("Update") { _, _ ->
                val updatedData = mapOf(
                    "remedy" to etRemedy.text.toString(),
                    "date" to etDate.text.toString(),
                    "description" to etDescription.text.toString(),
                    "ingredients" to etIngredients.text.toString(),
                    "category" to spinner.selectedItem.toString()
                )

                remedy.id?.let { id ->
                    db.collection("Remedies").document(id)
                        .update(updatedData)
                        .addOnSuccessListener {
                            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show()
                            fetchRemedies()
                        }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteDialog(remedy: Remedy) {
        if (!isAdmin) return  // ⭐ Prevent access for non-admins

        AlertDialog.Builder(requireContext())
            .setTitle("Delete Remedy")
            .setMessage("Are you sure you want to delete this remedy?")
            .setPositiveButton("Delete") { _, _ ->
                remedy.id?.let { id ->
                    db.collection("Remedies").document(id)
                        .delete()
                        .addOnSuccessListener {
                            Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
                            fetchRemedies()
                        }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}