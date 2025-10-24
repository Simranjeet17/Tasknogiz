package com.pearl.myapplication.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.pearl.myapplication.R
import com.pearl.myapplication.databinding.FragmentSecondBinding
import com.pearl.myapplication.model.UserItemItem


class DetailsFragment : Fragment(), View.OnClickListener {
    lateinit var binding: FragmentSecondBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }
    

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSecondBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val user = arguments?.getParcelable<UserItemItem>("selectedUser")
        binding.btnBack.setOnClickListener(this)
        user?.let {
            binding.tvId.text = "ID: ${it?.id.toString()}"
            binding.tvName.text = "Name: ${   it?.name}"
            binding.tvEmail.text = "Email: ${   it?.email}"
            binding.tvPhone.text = "Phone: ${   it?.phone}"
            binding.tvWebsite.text = "Website: ${   it?.website}"

            // Address
            binding.tvAddress.text =
                "${   it?.address?.street}, ${   it?.address?.suite}, ${   it?.address?.city}, ${   it?.address?.zipcode}"
            binding.tvGeo.text = "Geo: (${   it?.address?.geo?.lat}, ${   it?.address?.geo?.lng})"

            // Company
            binding.tvCompanyName.text = "Company: ${   it?.company?.name}"
            binding.tvCatchPhrase.text = "Catch Phrase: ${   it?.company?.catchPhrase}"
            binding.tvBs.text = "BS: ${   it?.company?.bs}"
        }
    }

    override fun onClick(p0: View?) {
        when(p0?.id){
            R.id.btnBack->{

                    findNavController().navigate(
                        R.id.action_detailsFragment_to_firstFragment2,
                        null,
                        androidx.navigation.NavOptions.Builder()
                            .setPopUpTo(R.id.detailsFragment, true)
                            .build()
                    )


            }
        }
    }


}