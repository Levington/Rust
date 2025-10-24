package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment

class ClothingFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_clothing, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Настройка кликов на карточки одежды для отображения информации
        setupClothingCards(view)
    }
    
    private fun setupClothingCards(view: View) {
        // Обработчики кликов на карточки одежды
        val ivMetalArmor: ImageView = view.findViewById(R.id.iv_metal_armor)
        val ivTacticalGloves: ImageView = view.findViewById(R.id.iv_tactical_vest)
        val ivHoodie: ImageView = view.findViewById(R.id.iv_hoodie)
        val ivPants: ImageView = view.findViewById(R.id.iv_pants)
        
        ivMetalArmor.setOnClickListener {
            Toast.makeText(requireContext(), "Металлическая броня: Максимальная защита", Toast.LENGTH_SHORT).show()
        }
        
        ivTacticalGloves.setOnClickListener {
            Toast.makeText(requireContext(), "Тактические перчатки: Легкая защита рук", Toast.LENGTH_SHORT).show()
        }
        
        ivHoodie.setOnClickListener {
            Toast.makeText(requireContext(), "Худи: Тепло и дополнительные карманы", Toast.LENGTH_SHORT).show()
        }
        
        ivPants.setOnClickListener {
            Toast.makeText(requireContext(), "Штаны: Базовая защита и карманы", Toast.LENGTH_SHORT).show()
        }
    }
}
