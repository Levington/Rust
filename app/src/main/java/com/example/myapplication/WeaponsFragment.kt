package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment

class WeaponsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_weapons, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Настройка кликов на карточки оружия для отображения подробной информации
        setupWeaponCards(view)
    }
    
    private fun setupWeaponCards(view: View) {
        // Обработчики кликов на карточки оружия
        val ivAk47: ImageView = view.findViewById(R.id.iv_ak47)
        val ivLr300: ImageView = view.findViewById(R.id.iv_lr300)
        val ivSword: ImageView = view.findViewById(R.id.iv_sword)
        val ivC4: ImageView = view.findViewById(R.id.iv_c4)
        
        ivAk47.setOnClickListener {
            Toast.makeText(requireContext(), "AK-47: Мощное штурмовое оружие", Toast.LENGTH_SHORT).show()
        }
        
        ivLr300.setOnClickListener {
            Toast.makeText(requireContext(), "LR-300: Точная винтовка с низкой отдачей", Toast.LENGTH_SHORT).show()
        }
        
        ivSword.setOnClickListener {
            Toast.makeText(requireContext(), "Меч: Отличное оружие ближнего боя", Toast.LENGTH_SHORT).show()
        }
        
        ivC4.setOnClickListener {
            Toast.makeText(requireContext(), "C4: Мощная взрывчатка для рейдов", Toast.LENGTH_SHORT).show()
        }
    }
}
