package com.example.a8rabota

import android.R
import android.os.Bundle
import android.service.autofill.SavedDatasetsInfo
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a8rabota.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        createAndRender()

        binding.generationColorButton.setOnClickListener { createAndRender() }
}

    private fun createAndRender() {
    renderSquares(createSquares())
}
    private fun createSquares(): Squares {
    return Squares(
        size = Random.nextInt(5, 11),
        colorProducer = { -Random.nextInt(0xFFFFFF) }
    )
}
    private fun renderSquares(squares: Squares) = with(binding) {
        colorContainer.removeAllViews()
        val identifiers = squares.colors.indices.map { View.generateViewId() }
        for (i in squares.colors.indices) {
            val row = i /squares.size
            var column - i % squares.size

            val view = View(this@MainActivity)
            view.setBackgroundColor(squares.colors[i])
            view.id = identifiers[i]
            val params = ConstraintLayout.LayoutParams(0,0)
            params.setMargins(resources.getDimensionPixelSize(R.dimen.space))
            view.layoutParams = params

            if (column == 0) params.startToStart
            if(column == squares.size - 1) params.endToEnd =
                ConstraintLayout.LayoutParams.PARENT_ID
            else params.endToStart = identifiers[i + 1]

    }