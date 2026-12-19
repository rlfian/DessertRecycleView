package lat.pam.desertrecycleview

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private val dessertViewModel: DessertViewModel by viewModels {
        val database = DessertDatabase.getDatabase(this, lifecycleScope)
        DessertViewModelFactory(database.dessertDao())
    }

    private val dessertDrawables = listOf(
        R.drawable.donut_circle,
        R.drawable.icecream_circle,
        R.drawable.froyo_circle
    )

    private val dessertColors = listOf(
        "#C1E8C5",
        "#BBE0F8",
        "#E4BCDF"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        val fabAddDessert: FloatingActionButton = findViewById(R.id.fabAddDessert)

        val adapter = DessertAdapter(
            onItemClick = { dessert ->
                showEditDialog(dessert)
            },
            onItemLongClick = { dessert ->
                showDeleteDialog(dessert)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Observe LiveData from Room database
        dessertViewModel.allDesserts.observe(this) { desserts ->
            desserts?.let {
                adapter.setDesserts(it)
            }
        }

        // Add dessert on FAB click
        fabAddDessert.setOnClickListener {
            showAddDialog()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun showAddDialog() {
        val input = EditText(this).apply {
            hint = "Deskripsi makanan..."
        }

        AlertDialog.Builder(this)
            .setTitle("Tambah Makanan")
            .setView(input)
            .setPositiveButton("Simpan") { _, _ ->
                val description = input.text.toString().trim()
                if (description.isNotEmpty()) {
                    val randomIdx = (0..2).random()
                    val newDessert = Dessert(
                        description = description,
                        imageRes = dessertDrawables[randomIdx],
                        colorHex = dessertColors[randomIdx]
                    )
                    dessertViewModel.insert(newDessert)
                    Toast.makeText(this, "Makanan ditambahkan!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Deskripsi tidak boleh kosong", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun showEditDialog(dessert: Dessert) {
        val input = EditText(this).apply {
            setText(dessert.description)
            setSelection(dessert.description.length)
        }

        AlertDialog.Builder(this)
            .setTitle("Ubah Makanan")
            .setView(input)
            .setPositiveButton("Perbarui") { _, _ ->
                val updatedDesc = input.text.toString().trim()
                if (updatedDesc.isNotEmpty()) {
                    val updated = dessert.copy(description = updatedDesc)
                    dessertViewModel.update(updated)
                    Toast.makeText(this, "Makanan diperbarui!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun showDeleteDialog(dessert: Dessert) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Makanan")
            .setMessage("Apakah Anda yakin ingin menghapus '${dessert.description}'?")
            .setPositiveButton("Hapus") { _, _ ->
                dessertViewModel.delete(dessert)
                Toast.makeText(this, "Makanan dihapus!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
