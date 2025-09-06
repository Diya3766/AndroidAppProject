package com.example.androidappproject

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView


import android.widget.RatingBar

import android.widget.Toast
import androidx.appcompat.content.res.AppCompatResources

import com.bumptech.glide.Glide
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import androidx.navigation.fragment.findNavController


// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [fragment_remedy_details.newInstance] factory method to
 * create an instance of this fragment.
 */
//class fragment_remedy_details : Fragment() {
//    // TODO: Rename and change types of parameters
//    private var param1: String? = null
//    private var param2: String? = null
//    private var remedy: String? = null
//    private var date: String? = null
//    private var description: String? = null
//    private var ingredients: String? = null
//    private var category: String? = null
//    private var imageUrl: String? = ""
//    private var id: String? = null
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        arguments?.let {
//            remedy = it.getString("remedy")
//            date = it.getString("date")
//            description = it.getString("description")
//            ingredients = it.getString("ingredients")
//            category = it.getString("category")
//            id = it.getString("id")
//            imageUrl = it.getString("imageUrl")
//
//        }
//
//
//        print("imgURL:$imageUrl")
//        Log.d("imgUrl",imageUrl.toString())
//    }
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        // Inflate the layout for this fragment
//        return inflater.inflate(R.layout.fragment_remedy_details, container, false)
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//        val remedy = arguments?.getString("remedy")
//        val date = arguments?.getString("date")
//        val description = arguments?.getString("description")
//        val ingredients = arguments?.getString("ingredients")
//        val category= arguments?.getString("category")
//        val imageUrl = arguments?.getString("imageUrl")
//
//
//
//
////        view.findViewById<TextView>(R.id.etRemedy).text = remedy
//        view.findViewById<TextView>(R.id.etDate).text = date
//        view.findViewById<TextView>(R.id.etDescription).text = description
//        view.findViewById<TextView>(R.id.etIngredients).text = ingredients
//        view.findViewById<TextView>(R.id.etCategory).text = category
//
//        val imageView = view.findViewById<ImageView>(R.id.remedyImage)
//      // Glide.with(this)
//
//      //     .load(imageUrl)
//      //     .into(imageView)
//
//      //  if (!imageUrl.isNullOrEmpty()){
//      //      Glide.with(requireContext())
//      //          .load(imageUrl)
//     //   }else{
//     //       Log.e("Glide", image Url )
//        }
//
//
//    }
//
//
//
//
//
//
//
//
//   // companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment fragment_remedy_details.
//         */
//        // TODO: Rename and change types and number of parameters
//       // @JvmStatic
//      //  fun newInstance(param1: String, param2: String) =
//           // fragment_remedy_details().apply {
//             //   arguments = Bundle().apply {
//                //    putString(ARG_PARAM1, param1)
//                //    putString(ARG_PARAM2, param2)
//             //   }
//         //   }
//   // }
//
//class fragment_remedy_details : Fragment() {
//
//    private val db by lazy { FirebaseFirestore.getInstance() }
//    private val auth by lazy { FirebaseAuth.getInstance() }
//
//    private var remedy: String? = null
//    private var date: String? = null
//    private var description: String? = null
//    private var ingredients: String? = null
//    private var category: String? = null
//    private var imageUrl: String? = ""
//    private var id: String? = null
//
//    private lateinit var ratingBar: RatingBar
//    private lateinit var tvAverageRating: TextView
//    private lateinit var btnFavorite: MaterialButton
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        arguments?.let {
//            remedy = it.getString("remedy")
//            date = it.getString("date")
//            description = it.getString("description")
//            ingredients = it.getString("ingredients")
//            category = it.getString("category")
//            id = it.getString("id")
//            imageUrl = it.getString("imageUrl")
//        }
//        Log.d("imgUrl", imageUrl.toString())
//    }
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        return inflater.inflate(R.layout.fragment_remedy_details, container, false)
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        // Bind Views
//        val tvRemedy = view.findViewById<TextView>(R.id.etRemedy)
//        val tvDate = view.findViewById<TextView>(R.id.etDate)
//        val tvDescription = view.findViewById<TextView>(R.id.etDescription)
//        val tvIngredients = view.findViewById<TextView>(R.id.etIngredients)
//        val tvCategory = view.findViewById<TextView>(R.id.etCategory)
//        val imageView = view.findViewById<ImageView>(R.id.remedyImage)
//
//        ratingBar = view.findViewById(R.id.ratingBar)
//        tvAverageRating = view.findViewById(R.id.tvAverageRating)
//        btnFavorite = view.findViewById(R.id.btnFavorite)
//
//        // Set data
//        tvRemedy.text = remedy
//        tvDate.text = date
//        tvDescription.text = description
//        tvIngredients.text = ingredients
//        tvCategory.text = category
//
//        // Load image with Glide
//        if (!imageUrl.isNullOrEmpty()) {
//            Glide.with(requireContext())
//                .load(imageUrl)
//                .placeholder(R.drawable.img_3) // fallback placeholder
//                .into(imageView)
//        } else {
//            imageView.setImageResource(R.drawable.img_3)
//        }
//
//        // Firestore rating + favorite
//        ensureSignedInThenInit()
//    }
//
//    private fun ensureSignedInThenInit() {
//        val user = auth.currentUser
//        if (user == null) {
//            auth.signInAnonymously()
//                .addOnSuccessListener { initRatingAndFavorite() }
//                .addOnFailureListener {
//                    Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
//                }
//        } else {
//            initRatingAndFavorite()
//        }
//    }
//
//    private fun initRatingAndFavorite() {
//        if (id.isNullOrEmpty()) return
//
//        // Observe aggregate rating fields
//        db.collection("remedies").document(id!!)
//        db.collection("remedies").document(id!!)
//            .addSnapshotListener { snap, _ ->
//                if (snap != null && snap.exists()) {
//                    val ratingSum = snap.getDouble("ratingSum") ?: 0.0
//                    val ratingCount = snap.getLong("ratingCount") ?: 0L
//                    val avg = if (ratingCount > 0) ratingSum / ratingCount else 0.0
//                    tvAverageRating.text = String.format("%.1f (%d)", avg, ratingCount)
//                }
//            }
//
//        loadUserRating()
//        loadUserFavorite()
//
//        // When user changes rating
//        ratingBar.setOnRatingBarChangeListener { _, value, fromUser ->
//            if (fromUser) submitRating(value.toInt())
//        }
//
//        // When user clicks favorite
//        btnFavorite.setOnClickListener { toggleFavorite() }
//    }
//
//    private fun loadUserRating() {
//        val uid = auth.currentUser!!.uid
//        db.collection("remedies").document(id!!)
//            .collection("ratings").document(uid)
//            .get()
//            .addOnSuccessListener { doc ->
//                val v = doc.getDouble("value") ?: 0.0
//                if (v > 0) ratingBar.rating = v.toFloat()
//            }
//    }
//
//    private fun submitRating(newValue: Int) {
//        val uid = auth.currentUser!!.uid
//        val remedyRef = db.collection("remedies").document(id!!)
//        val userRatingRef = remedyRef.collection("ratings").document(uid)
//
//        db.runTransaction { tr ->
//            val remedySnap = tr.get(remedyRef)
//            var ratingSum = remedySnap.getDouble("ratingSum") ?: 0.0
//            var ratingCount = remedySnap.getLong("ratingCount") ?: 0L
//
//            val userSnap = tr.get(userRatingRef)
//            val old = userSnap.getDouble("value")
//
//            if (old == null) {
//                ratingSum += newValue
//                ratingCount += 1
//            } else {
//                ratingSum += (newValue - old)
//            }
//
//            val avg = if (ratingCount > 0) ratingSum / ratingCount else 0.0
//
//            tr.update(remedyRef, mapOf(
//                "ratingSum" to ratingSum,
//                "ratingCount" to ratingCount,
//                "avgRating" to avg
//            ))
//            tr.set(userRatingRef, mapOf(
//                "value" to newValue,
//                "updatedAt" to FieldValue.serverTimestamp()
//            ), SetOptions.merge())
//
//            null
//        }.addOnFailureListener {
//            Toast.makeText(requireContext(), "Rating failed: ${it.message}", Toast.LENGTH_SHORT).show()
//        }
//    }
//
//    private fun loadUserFavorite() {
//        val uid = auth.currentUser!!.uid
//        val favRef = db.collection("remedies").document(id!!)
//            .collection("favorites").document(uid)
//
//        favRef.get().addOnSuccessListener { doc ->
//            updateFavoriteUI(doc.exists())
//        }
//    }
//
//    private fun toggleFavorite() {
//        val uid = auth.currentUser!!.uid
//        val remedyRef = db.collection("remedies").document(id!!)
//        val remedyFavRef = remedyRef.collection("favorites").document(uid)
//        val userFavRef = db.collection("users").document(uid)
//            .collection("favorites").document(id!!)
//
//        remedyFavRef.get().addOnSuccessListener { doc ->
//            val currentlyFav = doc.exists()
//
//            db.runBatch { b ->
//                if (currentlyFav) {
//                    b.delete(remedyFavRef)
//                    b.delete(userFavRef)
//                    b.update(remedyRef, "favoritesCount", FieldValue.increment(-1))
//                } else {
//                    val data = mapOf("createdAt" to FieldValue.serverTimestamp())
//                    b.set(remedyFavRef, data)
//                    b.set(userFavRef, data)
//                    b.update(remedyRef, "favoritesCount", FieldValue.increment(1))
//                }
//            }.addOnSuccessListener {
//                updateFavoriteUI(!currentlyFav)
//            }.addOnFailureListener {
//                Toast.makeText(requireContext(), "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }
//
//    private fun updateFavoriteUI(isFav: Boolean) {
//        if (isFav) {
//            btnFavorite.text = "Favourited"
//            btnFavorite.icon = AppCompatResources.getDrawable(requireContext(), R.drawable.ic_favorite_border_24)
//        } else {
//            btnFavorite.text = "Add to favourites"
//            btnFavorite.icon = AppCompatResources.getDrawable(requireContext(), R.drawable.ic_favorite_border_24)
//        }
//    }
//}
class fragment_remedy_details : Fragment() {

    private val db by lazy { FirebaseFirestore.getInstance() }
    private val auth by lazy { FirebaseAuth.getInstance() }

    private var remedy: String? = null
    private var date: String? = null
    private var description: String? = null
    private var ingredients: String? = null
    private var category: String? = null
    private var imageUrl: String? = ""
    private var id: String? = null

    private lateinit var ratingBar: RatingBar
    private lateinit var tvAverageRating: TextView
    private lateinit var btnFavorite: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            remedy = it.getString("remedy")
            date = it.getString("date")
            description = it.getString("description")
            ingredients = it.getString("ingredients")
            category = it.getString("category")
            id = it.getString("id")
            imageUrl = it.getString("imageUrl")
        }
        Log.d("imgUrl", imageUrl.toString())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_remedy_details, container, false)

}

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ✅ Back navigation
//        val btnBack = view.findViewById<ImageView>(R.id.btnBack)
//        btnBack.setOnClickListener {
//            findNavController().navigateUp() // Safe back navigation
        val btnBack = view.findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            Log.d("BackButton", "Clicked!")   // 👈 check if it prints
            findNavController().navigate(R.id.fragment_remedies)
        }



        // Bind Views
        val tvRemedy = view.findViewById<TextView>(R.id.etRemedy)
        val tvDate = view.findViewById<TextView>(R.id.etDate)
        val tvDescription = view.findViewById<TextView>(R.id.etDescription)
        val tvIngredients = view.findViewById<TextView>(R.id.etIngredients)
        val tvCategory = view.findViewById<TextView>(R.id.etCategory)
        val imageView = view.findViewById<ImageView>(R.id.remedyImage)

        ratingBar = view.findViewById(R.id.ratingBar)
        tvAverageRating = view.findViewById(R.id.tvAverageRating)
        btnFavorite = view.findViewById(R.id.btnFavorite)

        // Set data
        tvRemedy.text = remedy
        tvDate.text = date
        tvDescription.text = description
        tvIngredients.text = ingredients
        tvCategory.text = category

        // Load image with Glide
        if (!imageUrl.isNullOrEmpty()) {
            Glide.with(requireContext())
                .load(imageUrl)
                .placeholder(R.drawable.img_3) // fallback placeholder
                .into(imageView)
        } else {
            imageView.setImageResource(R.drawable.img_3)
        }

        // Firestore rating + favorite
        ensureSignedInThenInit()
    }

    private fun ensureSignedInThenInit() {
        val user = auth.currentUser
        if (user == null) {
            auth.signInAnonymously()
                .addOnSuccessListener { initRatingAndFavorite() }
                .addOnFailureListener {
                    Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
                }
        } else {
            initRatingAndFavorite()
        }
    }

    private fun initRatingAndFavorite() {
        if (id.isNullOrEmpty()) return

        // ✅ FIX: Always use the same collection name as RemediesFragment
        val remedyRef = db.collection("Remedies").document(id!!)

        // Observe aggregate rating fields
        remedyRef.addSnapshotListener { snap, _ ->
            if (snap != null && snap.exists()) {
                val ratingSum = snap.getDouble("ratingSum") ?: 0.0
                val ratingCount = snap.getLong("ratingCount") ?: 0L
                val avg = if (ratingCount > 0) ratingSum / ratingCount else 0.0
                tvAverageRating.text = String.format("%.1f (%d)", avg, ratingCount)
            }
        }

        loadUserRating()
        loadUserFavorite()

        // When user changes rating
        ratingBar.setOnRatingBarChangeListener { _, value, fromUser ->
            if (fromUser) submitRating(value.toInt())
        }

        // When user clicks favorite
        btnFavorite.setOnClickListener { toggleFavorite() }
    }

    private fun loadUserRating() {
        val uid = auth.currentUser!!.uid
        db.collection("Remedies").document(id!!)
            .collection("ratings").document(uid)
            .get()
            .addOnSuccessListener { doc ->
                val v = doc.getDouble("value") ?: 0.0
                if (v > 0) ratingBar.rating = v.toFloat()
            }
    }

    private fun submitRating(newValue: Int) {
        val uid = auth.currentUser!!.uid
        val remedyRef = db.collection("Remedies").document(id!!)
        val userRatingRef = remedyRef.collection("ratings").document(uid)

        db.runTransaction { tr ->
            val remedySnap = tr.get(remedyRef)
            var ratingSum = remedySnap.getDouble("ratingSum") ?: 0.0
            var ratingCount = remedySnap.getLong("ratingCount") ?: 0L

            val userSnap = tr.get(userRatingRef)
            val old = userSnap.getDouble("value")

            if (old == null) {
                ratingSum += newValue
                ratingCount += 1
            } else {
                ratingSum += (newValue - old)
            }

            val avg = if (ratingCount > 0) ratingSum / ratingCount else 0.0

            tr.update(remedyRef, mapOf(
                "ratingSum" to ratingSum,
                "ratingCount" to ratingCount,
                "avgRating" to avg
            ))
            tr.set(userRatingRef, mapOf(
                "value" to newValue,
                "updatedAt" to FieldValue.serverTimestamp()
            ), SetOptions.merge())

            null
        }.addOnFailureListener {
            Toast.makeText(requireContext(), "Rating failed: ${it.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadUserFavorite() {
        val uid = auth.currentUser!!.uid
        val favRef = db.collection("Remedies").document(id!!)
            .collection("favorites").document(uid)

        favRef.get().addOnSuccessListener { doc ->
            updateFavoriteUI(doc.exists())
        }
    }

    private fun toggleFavorite() {
        val uid = auth.currentUser!!.uid
        val remedyRef = db.collection("Remedies").document(id!!)
        val remedyFavRef = remedyRef.collection("favorites").document(uid)
        val userFavRef = db.collection("users").document(uid)
            .collection("favorites").document(id!!)

        remedyFavRef.get().addOnSuccessListener { doc ->
            val currentlyFav = doc.exists()

            db.runBatch { b ->
                if (currentlyFav) {
                    b.delete(remedyFavRef)
                    b.delete(userFavRef)
                    b.update(remedyRef, "favoritesCount", FieldValue.increment(-1))
                } else {
                    val data = mapOf("createdAt" to FieldValue.serverTimestamp())
                    b.set(remedyFavRef, data)
                    b.set(userFavRef, data)
                    b.update(remedyRef, "favoritesCount", FieldValue.increment(1))
                }
            }.addOnSuccessListener {
                updateFavoriteUI(!currentlyFav)
            }.addOnFailureListener {
                Toast.makeText(requireContext(), "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateFavoriteUI(isFav: Boolean) {
        if (isFav) {
            btnFavorite.text = "Favourited"
            btnFavorite.icon = AppCompatResources.getDrawable(requireContext(), R.drawable.ic_favorite_border_24)
        } else {
            btnFavorite.text = "Add to favourites"
            btnFavorite.icon = AppCompatResources.getDrawable(requireContext(), R.drawable.img_18)
        }
    }
}