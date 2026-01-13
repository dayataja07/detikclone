package com.example.detikclone.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import com.example.detikclone.CreateArticleActivity
import com.example.detikclone.ProfileFragment
import com.example.detikclone.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import androidx.viewpager2.widget.ViewPager2

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar: Toolbar = view.findViewById(R.id.toolbar_home)
        (activity as AppCompatActivity).setSupportActionBar(toolbar)
        (activity as AppCompatActivity).supportActionBar?.setDisplayShowTitleEnabled(false)

        val viewPager: ViewPager2 = view.findViewById(R.id.view_pager)
        val tabLayout: TabLayout = view.findViewById(R.id.tab_layout)

        val adapter = HomeViewPagerAdapter(childFragmentManager, lifecycle)
        adapter.addFragment(TerupdateFragment(), "Terupdate")
        adapter.addFragment(RekomendasiFragment(), "Rekomendasi") 
        adapter.addFragment(PopulerFragment(), "Populer")
        adapter.addFragment(LifestyleFragment(), "Lifestyle")
        adapter.addFragment(NewsCategoryFragment(), "Komunitas")

        viewPager.adapter = adapter

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = adapter.getPageTitle(position)
        }.attach()

        val ivProfile: ImageView = view.findViewById(R.id.iv_profile_home)
        ivProfile.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProfileFragment())
                .addToBackStack(null)
                .commit()
        }

        val fab: FloatingActionButton = view.findViewById(R.id.fab_create_article)
        fab.setOnClickListener {
            startActivity(Intent(requireContext(), CreateArticleActivity::class.java))
        }
    }
}