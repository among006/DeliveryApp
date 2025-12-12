import com.deliveryapp.courier.messages.LoginRequest
import com.deliveryapp.courier.messages.RegisterRequest

class AuthRepository(private val api: AuthApi) {
    suspend fun login(req: LoginRequest) = api.login(req)
    suspend fun register(req: RegisterRequest) = api.register(req)
}
