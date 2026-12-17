package pe.edu.idat.appcoronadomijael

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import pe.edu.idat.appcoronadomijael.databinding.FragmentApiBinding
import pe.edu.idat.appcoronadomijael.retrofit.ClienteRetrofit
import pe.edu.idat.appcoronadomijael.retrofit.response.ProductResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ApiFragment : Fragment() {

    private var _binding: FragmentApiBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentApiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        listarProductos()
    }

    private fun listarProductos() {
        val request = ClienteRetrofit.retrofitProductService.listarProductos()
        request.enqueue(object : Callback<ProductResponse> {
            override fun onResponse(
                call: Call<ProductResponse>,
                response: Response<ProductResponse>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    val filtrados = response.body()!!.products.filter { it.price > 100 }
                    binding.rvProductos.adapter = ProductAdapter(filtrados)
                }
            }

            override fun onFailure(call: Call<ProductResponse>, t: Throwable) {
                Toast.makeText(requireContext(), "Error al cargar API", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
