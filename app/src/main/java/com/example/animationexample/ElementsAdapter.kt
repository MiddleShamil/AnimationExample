package com.example.animationexample

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ElementsAdapter(private val items: List<ExampleItem>) :
    RecyclerView.Adapter<ElementsAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val titleTv: TextView = view.findViewById(R.id.example_tv)
        private val arrowIm: ImageView = view.findViewById(R.id.example_iv)
        private val container: ViewGroup = view.findViewById(R.id.container)

        fun bind(item: ExampleItem) {
            container.setOnClickListener {
                toggleItemExpansion(item, adapterPosition)
            }

            titleTv.text = item.title
            arrowIm.rotation = if (item.isArrowFlipped) 180f else 0f
            arrowIm.setOnClickListener {
                flipArrow(item, adapterPosition)
            }

        }

        private fun toggleItemExpansion(item: ExampleItem, position: Int) {
            if (position == RecyclerView.NO_POSITION) return

            val scaleX = if (item.isExpanded) 1f else 1.5f
            val scaleY = if (item.isExpanded) 1f else 1.5f

            val animationX = ObjectAnimator.ofFloat(container, "scaleX", scaleX)
            val animationY = ObjectAnimator.ofFloat(container, "scaleY", scaleY)

            AnimatorSet().apply {
                play(animationX).with(animationY)
                duration = 300
                interpolator = DecelerateInterpolator()
                start()
            }
            item.isExpanded = !item.isExpanded
        }

        private fun flipArrow(item: ExampleItem, position: Int) {
            if (position == RecyclerView.NO_POSITION) return

            val startRotation = arrowIm.rotation
            val endRotation = if (item.isArrowFlipped) 0f else 180f

            ObjectAnimator.ofFloat(arrowIm, "rotation", startRotation, endRotation)
                .apply {
                    duration = 200
                    interpolator = DecelerateInterpolator()
                    start()
                }
            item.isArrowFlipped = !item.isArrowFlipped
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_example, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}