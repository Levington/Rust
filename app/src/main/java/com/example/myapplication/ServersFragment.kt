package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class ServersFragment : Fragment() {

    private lateinit var btnRefreshServers: MaterialButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_servers, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        btnRefreshServers = view.findViewById(R.id.btn_refresh_servers)
        
        btnRefreshServers.setOnClickListener {
            refreshServers()
        }
    }
    
    private fun refreshServers() {
        Toast.makeText(requireContext(), "Обновление списка серверов...", Toast.LENGTH_SHORT).show()
        
        // Здесь можно добавить логику для загрузки серверов из API
        // Например:
        // viewModel.loadServers()
        // или сетевой запрос к API Rust серверов
    }
}
