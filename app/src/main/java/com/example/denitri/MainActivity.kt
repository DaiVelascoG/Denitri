package com.example.denitri

import android.os.Bundle
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.denitri.Fragmentos.FragmentChats
import com.example.denitri.Fragmentos.FragmentCuenta
import com.example.denitri.Fragmentos.FragmentInicio
import com.example.denitri.Fragmentos.FragmentMisAnuncios
import com.example.denitri.databinding.ActivityMainBinding

// Asegúrate de importar las clases de tus fragmentos.
// Ejemplo: import com.example.denitri.Fragmentos.FragmentInicio

class MainActivity : AppCompatActivity() {

    // 1. La variable 'binding' DEBE estar DENTRO de la clase.
    private lateinit var binding: ActivityMainBinding

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        comprobarSesion()

        // 2. Muestra el fragmento inicial cuando la actividad se crea.
        verFragmentInicio()

        // 3. Configura el listener para los márgenes de la pantalla (insets).
        // Usa 'binding.main' en lugar de 'findViewById'.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 4. Configura el listener para el menú de navegación inferior (BottomNavigationView).
        // Este bloque debe estar separado del anterior.
        binding.BottomNV.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.Item_Inicio -> {
                    verFragmentInicio()
                    true
                }
                R.id.Item_Chats -> {
                    verFragmentChats()
                    true
                }
                R.id.Item_Mis_Anuncios -> {
                    verFragmentMisAnuncios()
                    true
                }
                R.id.Item_Cuenta -> {
                    verFragmentCuenta()
                    true
                }
                else -> false
            }
        }
    } // <-- Aquí termina el método onCreate


    private fun comprobarSesion(){
        if (firebaseAuth.currentUser == null){
            startActivity(Intent(this, OpcionesLogin::class.java))
            finishAffinity()
        }
    }

    // 5. TODAS estas funciones deben estar DENTRO de MainActivity, pero FUERA de onCreate.
    private fun verFragmentInicio() {
        binding.TituloRL.text = "Inicio"
        val fragment = FragmentInicio() // Asegúrate de haber creado el archivo FragmentInicio.kt
        val fragmentTransition = supportFragmentManager.beginTransaction()
        // 6. Corrige la sintaxis del 'tag'.
        fragmentTransition.replace(binding.FragmentL1.id, fragment, "FragmentInicio")
        fragmentTransition.commit()
    }

    private fun verFragmentChats() {
        binding.TituloRL.text = "Chats"
        val fragment = FragmentChats() // Asegúrate de haber creado el archivo FragmentChats.kt
        val fragmentTransition = supportFragmentManager.beginTransaction()
        fragmentTransition.replace(binding.FragmentL1.id, fragment, "FragmentChats")
        fragmentTransition.commit()
    }

    private fun verFragmentMisAnuncios() {
        binding.TituloRL.text = "Mis anuncios"
        val fragment =
            FragmentMisAnuncios() // Asegúrate de haber creado el archivo FragmentMisAnuncios.kt
        val fragmentTransition = supportFragmentManager.beginTransaction()
        fragmentTransition.replace(binding.FragmentL1.id, fragment, "FragmentMisAnuncios")
        fragmentTransition.commit()
    }

    private fun verFragmentCuenta() {
        binding.TituloRL.text = "Cuenta"
        val fragment = FragmentCuenta() // Asegúrate de haber creado el archivo FragmentCuenta.kt
        val fragmentTransition = supportFragmentManager.beginTransaction()
        fragmentTransition.replace(binding.FragmentL1.id, fragment, "FragmentCuenta")
        fragmentTransition.commit()
    }

} // <-- Aquí termina la clase MainActivity
