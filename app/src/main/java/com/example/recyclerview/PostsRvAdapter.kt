package com.example.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView

class PostRecycleAdapter(val posts:List<Post>): RecyclerView.Adapter<PostViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.post_list_item, parent,false)
        return PostViewHolder(itemView)

    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
        val currentPost=posts[position]
        holder.tvTitle.text=currentPost.title
        holder.tvBody.text=currentPost.body
        holder.tvUserId.text=currentPost.userId.toString()

    }

    override fun getItemCount(): Int {
        return posts.size
    }


}
class PostViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
    val tvTitle=itemView.findViewById<TextView>(R.id.tvTitle)
    val tvBody=itemView.findViewById<TextView>(R.id.tvBody)
    val tvUserId=itemView.findViewById<TextView>(R.id.tvuserId)
}
