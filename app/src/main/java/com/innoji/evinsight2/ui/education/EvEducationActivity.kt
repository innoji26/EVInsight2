package com.innoji.evinsight2.ui.education

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.innoji.evinsight2.databinding.ActivityEvEducationBinding
import com.innoji.evinsight2.util.ThemePreference

class EvEducationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEvEducationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityEvEducationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.cardHistory.setOnClickListener { openTopic("history") }
        binding.cardDefinition.setOnClickListener { openTopic("definition") }
        binding.cardTypes.setOnClickListener { openTopic("types") }
        binding.cardProsCons.setOnClickListener { openTopic("pros_cons") }
        binding.cardCharging.setOnClickListener { openTopic("charging") }
        binding.cardBattery.setOnClickListener { openTopic("battery") }
        binding.cardTips.setOnClickListener { openTopic("tips") }
        binding.cardOperationalCost.setOnClickListener { openTopic("operational_cost") }
        binding.cardMythsFacts.setOnClickListener { openTopic("myths_facts") }
        binding.cardDosDonts.setOnClickListener { openTopic("dos_donts") }
    }

    private fun openTopic(topicId: String) {
        val intent = Intent(this, EvEducationDetailActivity::class.java).apply {
            putExtra(EvEducationContent.EXTRA_TOPIC_ID, topicId)
        }
        startActivity(intent)
    }
}
