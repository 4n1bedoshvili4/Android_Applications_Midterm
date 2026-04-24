package com.example.midterm_ani_bedoshvili

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabLayout = findViewById<TabLayout>(R.id.ab_li_tab_layout)
        val viewPager = findViewById<ViewPager2>(R.id.ab_li_view_pager)

        val adapter = ViewPagerAdapter(this)
        viewPager.adapter = adapter
        // viewPager.offscreenPageLimit = 2 // დროებით გავთიშოთ სტაბილურობისთვის

        // გვარი თანხმოვანით იქწყება და ამიტომ ვერტიკალური ორიენტაცია აქვს
        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Input"
                1 -> "Analytics"
                2 -> "Profile"
                else -> null
            }
        }.attach()
    }
}
