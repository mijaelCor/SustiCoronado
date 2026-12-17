package pe.edu.idat.appcoronadomijael.retrofit.response

data class ProductResponse(
    val products: List<Product>
)

data class Product(
    val title: String,
    val price: Double,
    val category: String,
    val thumbnail: String
)
