package com.example.lab_7

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab_7.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: AdvancedAdapter
    private var itemList = mutableListOf<RecyclerViewItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadSampleData()
    }

    private fun setupRecyclerView() {
        adapter = AdvancedAdapter { content ->
            Toast.makeText(this, "Clicked: ${content.title}", Toast.LENGTH_SHORT).show()
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }

        // Swipe to Delete Implementation
        val swipeHandler = object : SwipeToDeleteCallback(this) {
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                val itemToRemove = itemList[position]
                
                if (itemToRemove is RecyclerViewItem.Content) {
                    itemList.removeAt(position)
                    adapter.submitList(itemList.toList())
                    Toast.makeText(this@MainActivity, "Deleted: ${itemToRemove.title}", Toast.LENGTH_SHORT).show()
                }
            }
        }
        val itemTouchHelper = ItemTouchHelper(swipeHandler)
        itemTouchHelper.attachToRecyclerView(binding.recyclerView)
    }

    private fun loadSampleData() {
        itemList = mutableListOf(
            RecyclerViewItem.Header("Getting Started"),
            RecyclerViewItem.Content(1, "Basic RecyclerView", "Setting up a simple list with a single view type."),
            RecyclerViewItem.Content(2, "View Binding", "Using ViewBinding for cleaner view access in ViewHolders."),
            
            RecyclerViewItem.Header("Advanced Architectures"),
            RecyclerViewItem.Content(3, "Multiple View Types", "Combining Headers and Content items in one list."),
            RecyclerViewItem.Content(4, "DiffUtil & ListAdapter", "Optimizing list updates with efficient background diffing."),
            
            RecyclerViewItem.Header("Interactions"),
            RecyclerViewItem.Content(5, "ItemTouchHelper", "Implementing Swipe-to-Delete and Drag-and-Drop functionality."),
            RecyclerViewItem.Content(6, "Click Listeners", "Handling complex item interactions and navigation."),
            
            RecyclerViewItem.Header("Performance"),
            RecyclerViewItem.Content(7, "View Recycling", "Understanding the ViewHolder pattern and view reusability."),
            RecyclerViewItem.Content(8, "Payload Updates", "Updating only specific parts of an item without full Redraw.")
        )
        adapter.submitList(itemList.toList())
    }
}