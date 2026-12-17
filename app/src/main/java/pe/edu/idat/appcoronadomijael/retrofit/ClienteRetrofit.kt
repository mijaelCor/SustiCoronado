package pe.edu.idat.appcoronadomijael.retrofit

import pe.edu.idat.appcoronadomijael.retrofit.api.ProductService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ClienteRetrofit {

    private const val BASE_URL = "https://dummyjson.com/"

    private fun buildRetrofit() = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitProductService: ProductService by lazy {
        buildRetrofit().create(ProductService::class.java)
    }
}
