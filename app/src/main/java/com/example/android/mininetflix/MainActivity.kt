package com.example.android.mininetflix

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android.mininetflix.databinding.ActivityMainBinding

// Sprint 5 — MainActivity is now a thin host. The grid + status logic moved
// into OverviewFragment; the Activity just inflates its layout, which hosts
// the NavGraph via FragmentContainerView.
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
