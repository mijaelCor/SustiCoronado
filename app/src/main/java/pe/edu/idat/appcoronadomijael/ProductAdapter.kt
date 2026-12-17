package pe.edu.idat.appcoronadomijael

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import pe.edu.idat.appcoronadomijael.databinding.ItemProductBinding
import pe.edu.idat.appcoronadomijael.retrofit.response.Product

class ProductAdapter(private val lista: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        holder.binding.tvTitle.text = item.title
        holder.binding.tvCategory.text = item.category
        holder.binding.tvPrice.text = "$ ${item.price}"
        Glide.with(holder.itemView.context)
            .load(item.thumbnail)
            .into(holder.binding.ivThumbnail)
    }

    override fun getItemCount() = lista.size
}
