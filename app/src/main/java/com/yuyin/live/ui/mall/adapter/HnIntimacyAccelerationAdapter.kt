package com.yuyin.live.ui.mall.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.reslibrarytwo.model.HnIntimacyAccelerationModel
import com.yuyin.live.R
import java.math.BigDecimal

class HnIntimacyAccelerationAdapter :
    RecyclerView.Adapter<HnIntimacyAccelerationAdapter.RelationViewHolder>() {

    private val data = mutableListOf<HnIntimacyAccelerationModel.ListBean>()
    private var selectedPosition = RecyclerView.NO_POSITION

    fun submitList(list: List<HnIntimacyAccelerationModel.ListBean>) {
        data.clear()
        data.addAll(list)
        selectedPosition = if (data.isEmpty()) RecyclerView.NO_POSITION else 0
        notifyDataSetChanged()
    }

    fun getSelectedItem(): HnIntimacyAccelerationModel.ListBean? =
        data.getOrNull(selectedPosition)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RelationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_intimacy_acceleration_relation, parent, false)
        return RelationViewHolder(view)
    }

    override fun getItemCount(): Int = data.size

    override fun onBindViewHolder(holder: RelationViewHolder, position: Int) {
        val item = data[position]
        holder.itemView.isSelected = position == selectedPosition
        val currentUserId = HnUserControl.getInstance().userId.orEmpty()
        val isToUser = currentUserId.isNotEmpty() && currentUserId == item.toUserId
        val isUser = currentUserId.isNotEmpty() && currentUserId == item.userId
        val leftAvatar: String?
        val leftName: String?
        val rightAvatar: String?
        val rightName: String?
        if (isToUser) {
            leftAvatar = item.toUserAvatar
            leftName = item.toUserNickname
            rightAvatar = item.userAvatar
            rightName = item.userNickname
        } else if (isUser) {
            leftAvatar = item.userAvatar
            leftName = item.userNickname
            rightAvatar = item.toUserAvatar
            rightName = item.toUserNickname
        } else {
            leftAvatar = item.myUserAvatar
            leftName = item.myUserNickname
            rightAvatar = item.userAvatar
            rightName = item.userNickname
        }
        holder.leftAvatar.setControllerDefUrl(leftAvatar)
        holder.rightAvatar.setControllerDefUrl(rightAvatar)
        holder.leftName.text = leftName.orEmpty()
        holder.rightName.text = rightName.orEmpty()
        val levelIcon = item.levelIcon?.takeIf { it.isNotBlank() }
        holder.title.visibility = if (levelIcon == null) View.GONE else View.VISIBLE
        if (levelIcon == null) {
            holder.title.controller = null
        } else {
            holder.title.setControllerDefUrlNoPlace(levelIcon)
        }
        holder.remaining.text = formatRelationRemaining(item)
        val hasNoAcceleration = item.accelerationRatio
            ?.trim()
            ?.toBigDecimalOrNull()
            ?.compareTo(BigDecimal.ZERO) == 0
        val expireSeconds = item.acceleration_expire_time?.toLongOrNull()?.takeIf { it > 0 }
        val accelerationText = when {
            hasNoAcceleration -> null
            expireSeconds != null -> {
                val remainingSeconds = expireSeconds - System.currentTimeMillis() / 1000
                if (remainingSeconds > 0) "加速中 ${formatRemainingDuration(remainingSeconds)}" else null
            }
            else -> item.accelerationDuration?.takeIf { it.isNotBlank() }?.let { "加速中 $it" }
        }
        accelerationText?.let {
            holder.accelerationStatusContainer.visibility = View.VISIBLE
            holder.accelerationStatus.text = it
        } ?: run {
            holder.accelerationStatusContainer.visibility = View.GONE
            holder.accelerationStatus.text = ""
        }
        holder.itemView.setOnClickListener {
            val newPosition = holder.bindingAdapterPosition
            if (newPosition == RecyclerView.NO_POSITION || newPosition == selectedPosition) return@setOnClickListener
            val oldPosition = selectedPosition
            selectedPosition = newPosition
            if (oldPosition != RecyclerView.NO_POSITION) notifyItemChanged(oldPosition)
            notifyItemChanged(newPosition)
        }
    }

    private fun formatRelationRemaining(item: HnIntimacyAccelerationModel.ListBean): String {
        val expireSeconds = item.relationExpireTime?.toLongOrNull()?.takeIf { it > 0 }
            ?: return item.buildDuration?.takeIf { it.isNotBlank() } ?: "--"
        val remainingSeconds = expireSeconds - System.currentTimeMillis() / 1000
        if (remainingSeconds <= 0) return "已到期"
        return formatRemainingDuration(remainingSeconds)
    }

    private fun formatRemainingDuration(remainingSeconds: Long): String {
        val days = remainingSeconds / 86_400
        val hours = remainingSeconds % 86_400 / 3_600
        val minutes = remainingSeconds % 3_600 / 60
        return when {
            days > 0 -> "${days}天${hours}时${minutes}分"
            hours > 0 -> "${hours}时${minutes}分"
            else -> "${minutes}分"
        }
    }

    class RelationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val leftAvatar: FrescoImageView = itemView.findViewById(R.id.ivLeftAvatar)
        val rightAvatar: FrescoImageView = itemView.findViewById(R.id.ivRightAvatar)
        val leftName: TextView = itemView.findViewById(R.id.tvLeftName)
        val rightName: TextView = itemView.findViewById(R.id.tvRightName)
        val title: FrescoImageView = itemView.findViewById(R.id.ivRelationTitle)
        val remaining: TextView = itemView.findViewById(R.id.tvRelationRemaining)
        val accelerationStatusContainer: View = itemView.findViewById(R.id.layoutAccelerationStatus)
        val accelerationStatus: TextView = itemView.findViewById(R.id.tvAccelerationStatus)
    }
}
