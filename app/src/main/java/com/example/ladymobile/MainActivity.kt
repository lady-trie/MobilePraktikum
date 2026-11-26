package com.example.ladymobile

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.ladymobile.databinding.ActivityMainHubBinding
import com.example.ladymobile.home.FragmentHome
import com.example.ladymobile.home.MoreFragment
import com.example.ladymobile.message.MessageFragment
import com.example.ladymobile.note.NoteFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainHubBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainHubBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            replaceFragment(FragmentHome())
        }

        binding.bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    replaceFragment(FragmentHome())
                    true
                }
                R.id.note -> {
                    replaceFragment(NoteFragment())
                    true
                }
                R.id.navigation_message -> {
                    replaceFragment(MessageFragment())
                    true
                }
                R.id.navigation_more -> {
                    replaceFragment(MoreFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
