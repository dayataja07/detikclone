package com.example.detikclone

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.adapter.CategoryAdapter
import com.example.detikclone.model.Category

class CategoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_category, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvCategories: RecyclerView = view.findViewById(R.id.rv_categories)
        rvCategories.layoutManager = GridLayoutManager(requireContext(), 4)

        val categoryList = listOf(
            Category("News", R.drawable.ic_category_news),
            Category("Finance", R.drawable.ic_category_finance),
            Category("Sport", R.drawable.ic_category_sport),
            Category("Travel", R.drawable.ic_category_travel),
            Category("News", R.drawable.ic_category_news),
            Category("Finance", R.drawable.ic_category_finance),
            Category("Sport", R.drawable.ic_category_sport),
            Category("Travel", R.drawable.ic_category_travel),
        )

        rvCategories.adapter = CategoryAdapter(categoryList)
    }
}