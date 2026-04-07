package com.example.appnavegacao

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment

class SobreFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sobre, container, false)
    }
}