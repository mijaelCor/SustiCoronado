package pe.edu.idat.appcoronadomijael.retrofit.api

import pe.edu.idat.appcoronadomijael.retrofit.response.ProductResponse
import retrofit2.Call
import retrofit2.http.GET

interface ProductService {

    @GET("products")
    fun listarProductos(): Call<ProductResponse>
}
