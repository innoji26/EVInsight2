package com.innoji.evinsight2.ui.profile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.google.firebase.auth.FirebaseAuth
import com.innoji.evinsight2.databinding.FragmentProfileBinding
import com.innoji.evinsight2.ui.login.LoginActivity
import com.innoji.evinsight2.util.ThemePreference
import androidx.core.net.toUri

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var themePref: ThemePreference

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()
        themePref = ThemePreference(requireContext())

        val user = auth.currentUser
        user?.let {
            binding.textName.text = it.displayName ?: "Tidak diketahui"
            binding.textEmail.text = it.email ?: "-"
            it.photoUrl?.let { photo ->
                Glide.with(requireContext())
                    .load(photo)
                    .transform(CircleCrop())
                    .into(binding.imgProfile)
            }
        }

        // Set state awal switch
        binding.switchTheme.isChecked = themePref.isDarkModeEnabled()

        // Handle toggle tema
        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            themePref.setDarkModeEnabled(isChecked)
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        binding.btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }

        binding.btnAbout.setOnClickListener {
            showAppInfoDialog()
        }

        binding.btnSupport.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = "mailto:".toUri()
                putExtra(Intent.EXTRA_EMAIL, arrayOf("support@innoji.com"))
                putExtra(Intent.EXTRA_SUBJECT, "Bantuan Aplikasi EVInsight")
            }
            startActivity(Intent.createChooser(intent, "Kirim email via"))
        }

    }

    private fun showAppInfoDialog() {
        val appName = getString(com.innoji.evinsight2.R.string.app_name)
        val version = requireContext().packageManager
            .getPackageInfo(requireContext().packageName, 0).versionName
        AlertDialog.Builder(requireContext())
            .setTitle("Tentang Aplikasi")
            .setMessage("$appName\nVersi $version\n\nDikembangkan oleh Innoji")
            .setPositiveButton("Tutup", null)
            .show()
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Keluar dari akun EVInsight sekarang?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Logout") { _, _ ->
                auth.signOut()
                val intent = Intent(requireContext(), LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            .show()
    }
}
