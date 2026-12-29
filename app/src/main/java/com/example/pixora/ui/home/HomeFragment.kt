package com.example.pixora.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import com.example.pixora.R
import com.example.pixora.datamodel.PostModel
import com.example.pixora.datamodel.StoryModel
import com.example.pixora.ui.PreviewActivity
import com.example.pixora.ui.adapter.PostAdapter
import com.example.pixora.ui.adapter.StoryAdapter

class HomeFragment : Fragment() {

    private lateinit var storyAdapter: StoryAdapter
    private lateinit var postAdapter: PostAdapter
    private lateinit var storiesRecyclerView: RecyclerView
    private lateinit var postRecyclerView: RecyclerView
    private lateinit var launcher: ActivityResultLauncher<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // 🔹 Stories RecyclerView
        storiesRecyclerView = view.findViewById(R.id.storyRecycler)
        val stories = listOf(
            StoryModel("Alice", R.drawable.img),
            StoryModel("Bob", R.drawable.post_profile),
            StoryModel("Charlie", R.drawable.profile)
        )

        // 🔹 Setup ActivityResultLauncher for gallery
        launcher = registerForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri ->
            if (uri != null) {
                val intent = Intent(requireContext(), PreviewActivity::class.java)
                intent.putExtra("imageUri", uri.toString())
                startActivity(intent)
            }
        }

        // 🔹 Setup StoryAdapter with Add Story click
        storyAdapter = StoryAdapter(stories) {
            openGallery()
        }
        storiesRecyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        storiesRecyclerView.adapter = storyAdapter

        // 🔹 Posts RecyclerView
        postRecyclerView = view.findViewById(R.id.post_recyclerview)
        postRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        postRecyclerView.setHasFixedSize(true)
        postAdapter = PostAdapter(getDummyPosts())
        postRecyclerView.adapter = postAdapter

        return view
    }

    private fun openGallery() {
        launcher.launch("image/*")
    }

    private fun getDummyPosts(): List<PostModel> {
        return listOf(
            PostModel("Ankita", R.drawable.post_profile, "Nice view 🔥"),
            PostModel("Rahul", R.drawable.post_profile, "Awesome 😍"),
            PostModel("Neha", R.drawable.post_profile, "Beautiful place 🌄"),
            PostModel("Aman", R.drawable.post_profile, "Love this ❤️")
        )
    }
}