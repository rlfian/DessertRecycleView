package lat.pam.desertrecycleview

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class DessertViewModel(private val dao: DessertDao) : ViewModel() {

    val allDesserts: LiveData<List<Dessert>> = dao.getAllDesserts()

    fun insert(dessert: Dessert) = viewModelScope.launch {
        dao.insert(dessert)
    }

    fun update(dessert: Dessert) = viewModelScope.launch {
        dao.update(dessert)
    }

    fun delete(dessert: Dessert) = viewModelScope.launch {
        dao.delete(dessert)
    }
}

class DessertViewModelFactory(private val dao: DessertDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DessertViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DessertViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
