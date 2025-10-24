package com.pearl.myapplication.ui

import android.Manifest
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.addCallback
import androidx.annotation.RequiresPermission
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.pearl.myapplication.R
import com.pearl.myapplication.adapter.UserAdapter
import com.pearl.myapplication.databinding.FragmentFirstBinding
import com.pearl.myapplication.model.UserItemItem
import com.pearl.myapplication.network.Status
import com.pearl.myapplication.viewModel.UserViewModel
import kotlinx.coroutines.launch



class FirstFragment : Fragment(), UserAdapter.OnItemClicked {
    lateinit var binding: FragmentFirstBinding
    private lateinit var viewModel: UserViewModel
    private lateinit var adapter: UserAdapter
    private var datalist: MutableList<UserItemItem> = mutableListOf()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {

        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentFirstBinding.inflate(layoutInflater)
        return binding.root
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel= ViewModelProvider(this)[UserViewModel::class.java]
        if (requireContext().isInternetAvailable()) {
            viewModel.getUserState()
            initObserver()
        } else {
            Toast.makeText(requireContext(), "No Internet Connection", Toast.LENGTH_SHORT).show()
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner) {
            requireActivity().finish() // exit the app
        }
    }



    private fun initObserver() {

        lifecycleScope.launch {
            viewModel.getState.collect{
                when(it.status){
                    Status.LOADING->{
                    }
                    Status.SUCCESS->{
                        if (it.data!=null){
                            it.data?.let { users ->  // users: UserItem
                                datalist.clear()
                                datalist.addAll(users)
                            }


                            adapter = UserAdapter( datalist,this@FirstFragment)
                            binding.rvUser.adapter=adapter

                        }

                    }

                    Status.NONE ->{

                    }
                    Status.ERROR -> {

                    }
                }
            }

        }


    }

    override fun onItemClick(position: Int) {
        val selectedUser = datalist[position]

        val bundle = Bundle().apply {
            putParcelable("selectedUser", selectedUser)
        }

        findNavController().navigate(
            R.id.action_firstFragment_to_detailsFragment,
            bundle
        )
    }





    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    fun Context.isInternetAvailable(): Boolean {
        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }




}

