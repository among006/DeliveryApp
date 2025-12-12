import com.deliveryapp.courier.messages.LoginRequest
import com.deliveryapp.courier.messages.RegisterRequest
import com.deliveryapp.courier.messages.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("/api/auth/login")
    suspend fun login(@Body req: LoginRequest): Response<UserResponse>

    @POST("/api/auth/register")
    suspend fun register(@Body req: RegisterRequest): Response<UserResponse>
}
