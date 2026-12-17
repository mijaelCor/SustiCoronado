package pe.edu.idat.appcoronadomijael

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import pe.edu.idat.appcoronadomijael.databinding.FragmentMascotasBinding
import pe.edu.idat.appcoronadomijael.db.MascotaRoomDatabase

class MascotasFragment : Fragment() {

    private var _binding: FragmentMascotasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMascotasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvMascotas.layoutManager = LinearLayoutManager(requireContext())

        val db = MascotaRoomDatabase.getDatabase(requireContext())
        db.mascotaDao().listarMascotas().observe(viewLifecycleOwner) { lista ->
            binding.rvMascotas.adapter = MascotaAdapter(lista)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
