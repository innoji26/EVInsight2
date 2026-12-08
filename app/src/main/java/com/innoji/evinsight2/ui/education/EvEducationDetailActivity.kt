package com.innoji.evinsight2.ui.education

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.innoji.evinsight2.R
import com.innoji.evinsight2.databinding.ActivityEvEducationDetailBinding
import com.innoji.evinsight2.util.ThemePreference

class EvEducationDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEvEducationDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityEvEducationDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val topic = EvEducationContent.getTopic(
            intent.getStringExtra(EvEducationContent.EXTRA_TOPIC_ID)
        )

        binding.tvTitle.text = topic.title
        binding.tvSummary.text = topic.summary
        binding.imgTopic.setImageResource(getTopicImage(topic.id))
        binding.tvContent.text = topic.content
        binding.btnBack.setOnClickListener { finish() }
    }

    private fun getTopicImage(topicId: String): Int {
        return when (topicId) {
            "history" -> R.drawable.edu_history
            "definition" -> R.drawable.edu_definition
            "types" -> R.drawable.edu_types
            "pros_cons" -> R.drawable.edu_pros_cons
            "charging" -> R.drawable.edu_charging
            "battery" -> R.drawable.edu_battery
            "tips" -> R.drawable.edu_tips
            "operational_cost" -> R.drawable.edu_operational_cost
            "myths_facts" -> R.drawable.edu_myths_facts
            "dos_donts" -> R.drawable.edu_dos_donts
            else -> R.drawable.edu_definition
        }
    }
}
