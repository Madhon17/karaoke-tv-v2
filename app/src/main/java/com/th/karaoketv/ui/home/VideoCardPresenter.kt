package com.th.karaoketv.ui.home

import android.widget.ImageView
import android.view.ViewGroup
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter
import com.bumptech.glide.Glide

class VideoCardPresenter : Presenter() {

    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {

        val cardView = ImageCardView(parent.context)

        cardView.isFocusable = true
        cardView.isFocusableInTouchMode = true

        cardView.setMainImageDimensions(
            320,
            180
        )

        return ViewHolder(cardView)
    }

    override fun onBindViewHolder(
        viewHolder: Presenter.ViewHolder,
        item: Any?
    ) {

        val video = item as? VideoItem ?: return

        val cardView = viewHolder.view as ImageCardView

        cardView.titleText = video.title

        val imageView: ImageView =
            cardView.mainImageView ?: return

        Glide.with(cardView.context)
            .load(video.thumbnailUrl)
            .centerCrop()
            .into(imageView)
    }

    override fun onUnbindViewHolder(
        viewHolder: Presenter.ViewHolder
    ) {
    }
}