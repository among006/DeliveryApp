import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import com.deliveryapp.courier.messages.LoginRequest
import com.deliveryapp.courier.messages.UserResponse

class AuthViewModel(private val repo: AuthRepository): ViewModel() {
    private val _user = MutableLiveData<UserResponse?>()
    val user: LiveData<UserResponse?> = _user

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun login(phone: String, userType: String, password: String, transportType: String?) {
        val req = LoginRequest(phone, userType, password, transportType)
        viewModelScope.launch {
            try {
                val resp = repo.login(req)
                if (resp.isSuccessful) {
                    _user.value = resp.body()
                    _error.value = null
                } else {
                    _error.value = "Ошибка: ${resp.code()} ${resp.message()}"
                }
            } catch (e: Exception) {
                _error.value = "Network error: ${e.localizedMessage}"
            }
        }
    }
}
