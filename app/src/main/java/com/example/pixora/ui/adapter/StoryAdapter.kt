package com.example.pixora.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pixora.R
import com.example.pixora.datamodel.StoryModel

class StoryAdapter(
    private val list: List<StoryModel>,
    private val onAddClick: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val VIEW_TYPE_YOUR_STORY = 0
        const val VIEW_TYPE_STORY = 1
    }

    override fun getItemViewType(position: Int) =
        if (position == 0) VIEW_TYPE_YOUR_STORY else VIEW_TYPE_STORY

    override fun getItemCount() = list.size + 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_YOUR_STORY) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_your_story, parent, false)
            YourStoryViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_story, parent, false)
            StoryViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is YourStoryViewHolder -> {
                holder.name.text = "Your Story"
                holder.image.setImageResource(R.drawable.profile)

                holder.ivIcon.setOnClickListener {
                    onAddClick.invoke()  // 🔥 ivAddStory click triggers gallery
                }
            }
            is StoryViewHolder -> {
                val item = list[position - 1]
                holder.name.text = item.name
                holder.image.setImageResource(item.imageUrl)  // ✅ item.imageUrl = Int
            }
        }
    }

    class YourStoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.storyImage)
        val name: TextView = itemView.findViewById(R.id.storyName)
        val ivIcon: ImageView = itemView.findViewById(R.id.ivAddStory)
    }

    class StoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.storyImage)
        val name: TextView = itemView.findViewById(R.id.storyName)
    }
}