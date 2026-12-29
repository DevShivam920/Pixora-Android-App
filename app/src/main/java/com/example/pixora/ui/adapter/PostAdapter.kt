package com.example.pixora.ui.adapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pixora.R
import com.example.pixora.datamodel.PostModel

class PostAdapter(private val list: List<PostModel>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val profile: ImageView = itemView.findViewById(R.id.ivProfile)
        val name: TextView = itemView.findViewById(R.id.tvName)
        val postImage: ImageView = itemView.findViewById(R.id.ivPost)
        val caption: TextView = itemView.findViewById(R.id.tvCaption)
        val like: ImageView = itemView.findViewById(R.id.ivLike)
        val comment: ImageView = itemView.findViewById(R.id.ivComment)
        val bookmark: ImageView = itemView.findViewById(R.id.ivBookmark)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.home_item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {

        val post = list[position]

        holder.name.text = post.name
        holder.caption.text = post.caption
        holder.postImage.setImageResource(post.image)

        // optional click listeners
        holder.like.setOnClickListener {
            // like action
        }

        holder.comment.setOnClickListener {
            // comment action
        }

        holder.bookmark.setOnClickListener {
            // save action
        }
    }
}