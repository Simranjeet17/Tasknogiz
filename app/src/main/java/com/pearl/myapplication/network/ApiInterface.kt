
import com.pearl.myapplication.model.UserItem
import com.pearl.myapplication.network.UrlHelper
import retrofit2.Response
import retrofit2.http.GET

import retrofit2.http.Path

interface ApiInterface {


    @GET(UrlHelper.user)
    suspend fun getUser(): UserItem


}