package com.example.savestateapp // Assurez-vous que le nom de votre package est correct

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Clé pour sauvegarder le texte du champ de nom
    private val NAME_KEY = "name_key"

    // Clé pour sauvegarder l'état de visibilité du TextView
    private val TEXT_VIEW_VISIBILITY_KEY = "text_view_visibility_key"

    private lateinit var editTextName: EditText
    private lateinit var textViewWelcome: TextView
    private lateinit var buttonGreet: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation des vues
        editTextName = findViewById(R.id.editTextName)
        textViewWelcome = findViewById(R.id.textViewWelcome)
        buttonGreet = findViewById(R.id.buttonGreet)

        // Logique du bouton
        buttonGreet.setOnClickListener {
            val name = editTextName.text.toString()
            if (name.isNotEmpty()) {
                textViewWelcome.text = "Bienvenue, $name !"
                textViewWelcome.visibility = View.VISIBLE
            }
        }

        // **Restauration de l'état après une recréation (ex: rotation)**
        // Si savedInstanceState n'est PAS null, cela signifie que l'activité est recréée
        savedInstanceState?.let { bundle ->
            onRestoreInstanceState(bundle) // Appel explicite pour la clarté, bien que onCreate fasse souvent la restauration
        }
    }

    // Sauvegarde de l'état de l'interface utilisateur avant la destruction (ex: rotation)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        // Sauvegarder le texte de l'EditText
        outState.putString(NAME_KEY, editTextName.text.toString())

        // Sauvegarder la visibilité du TextView de bienvenue (si nécessaire)
        outState.putInt(TEXT_VIEW_VISIBILITY_KEY, textViewWelcome.visibility)
    }

    // Restauration de l'état (peut être fait ici ou dans onCreate)
    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        // Restaurer le texte de l'EditText
        val savedName = savedInstanceState.getString(NAME_KEY)
        editTextName.setText(savedName)

        // Restaurer la visibilité et le contenu du TextView
        val visibility = savedInstanceState.getInt(TEXT_VIEW_VISIBILITY_KEY)
        textViewWelcome.visibility = visibility
        if (visibility == View.VISIBLE && !savedName.isNullOrEmpty()) {
            textViewWelcome.text = "Bienvenue, $savedName !"
        }
    }
}