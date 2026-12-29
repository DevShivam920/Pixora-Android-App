package com.example.pixora.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pixora.R
import com.example.pixora.datamodel.PostModel
import com.example.pixora.ui.EditProfileActivity
import com.example.pixora.ui.adapter.PostAdapter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileFragment : Fragment() {

    private val viewModel: ProfileViewModel by viewModels()

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PostAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        val openGallery=view.findViewById<ImageView>(R.id.profileImage)
        val editPicture=view.findViewById<TextView>(R.id.editProfile)

        editPicture.setOnClickListener(){
            val intent = Intent(requireContext(), EditProfileActivity::class.java)
            startActivity(intent)
        }
        openGallery.setOnClickListener {

        }
        setupRecyclerView(view)

        return view
    }

    private fun setupRecyclerView(view: View) {
        recyclerView = view.findViewById(R.id.ProfileRecyclerView)

        // ✅ Initialize adapter
        adapter = PostAdapter(getDummyPosts())

        // ✅ Set LayoutManager
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)

        // ✅ Set Adapter
        recyclerView.adapter = adapter
    }

    private fun getDummyPosts(): List<PostModel> {
        return listOf(
            PostModel("Ankita", R.drawable.post_profile, "Nice view 🔥"),
            PostModel("Rahul", R.drawable.post_profile, "Awesome 😍"),
            PostModel("Neha", R.drawable.post_profile, "Beautiful 🌄"),
            PostModel("Aman", R.drawable.post_profile, "Love this ❤️"),
            PostModel("Riya", R.drawable.post_profile, "Wow 🔥"),
            PostModel("Karan", R.drawable.post_profile, "Amazing 😎")
        )
    }


    // 3️⃣ Update only profileImage in Firestore
    private fun updateProfileImageInFirestore(profileImageUrl: String) {
        val auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser

        if (currentUser != null) {
            val db = FirebaseFirestore.getInstance()
            val uid = currentUser.uid

            // Update only the profileImage field
            val updates = hashMapOf<String, Any>(
                "profileImage" to profileImageUrl
            )

            db.collection("users").document(uid)
                .update(updates)
                .addOnSuccessListener {
                    Toast.makeText(requireContext(), "Profile picture updated!", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        } else {
            Toast.makeText(requireContext(), "User not logged in!", Toast.LENGTH_SHORT).show()
        }
    }
}