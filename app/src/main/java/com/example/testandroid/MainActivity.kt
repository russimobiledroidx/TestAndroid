package com.example.testandroid

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.testandroid.adapter.UserAdapter
import com.example.testandroid.domain.entity.User
import com.example.testandroid.utils.Result
import com.example.testandroid.viewmodel.UserViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: UserViewModel by viewModels {
        (application as TestAndroidApplication).userViewModelFactory
    }
    private lateinit var userAdapter: UserAdapter
    
    // Views
    private lateinit var recyclerViewUsers: RecyclerView
    private lateinit var loadingLayout: LinearLayout
    private lateinit var layoutError: LinearLayout
    private lateinit var textViewError: TextView
    private lateinit var buttonRetry: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }

    private fun initViews() {
        recyclerViewUsers = findViewById(R.id.recyclerViewUsers)
        loadingLayout = findViewById(R.id.loadingLayout)
        layoutError = findViewById(R.id.layoutError)
        textViewError = findViewById(R.id.textViewError)
        buttonRetry = findViewById(R.id.buttonRetry)
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter()
        recyclerViewUsers.apply {
            adapter = userAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun setupObservers() {
        viewModel.users.observe(this) { result ->
            when (result) {
                is Result.Loading -> {
                    showLoading()
                }
                is Result.Success -> {
                    showUsers(result.data)
                }
                is Result.Error -> {
                    showError(result.message)
                }
            }
        }
    }

    private fun setupClickListeners() {
        buttonRetry.setOnClickListener {
            viewModel.retryFetch()
        }
    }

    private fun showLoading() {
        loadingLayout.visibility = View.VISIBLE
        recyclerViewUsers.visibility = View.GONE
        layoutError.visibility = View.GONE
    }

    private fun showUsers(users: List<User>) {
        loadingLayout.visibility = View.GONE
        recyclerViewUsers.visibility = View.VISIBLE
        layoutError.visibility = View.GONE
        userAdapter.submitList(users)
    }

    private fun showError(message: String) {
        loadingLayout.visibility = View.GONE
        recyclerViewUsers.visibility = View.GONE
        layoutError.visibility = View.VISIBLE
        textViewError.text = message
    }
}
