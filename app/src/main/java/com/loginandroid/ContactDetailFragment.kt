package com.loginandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ContactDetailFragment : Fragment() {

    private lateinit var tvContactName: TextView
    private lateinit var tvContactLastName: TextView
    private lateinit var tvContactPhone: TextView
    private lateinit var tvContactAddress: TextView
    private lateinit var tvNoSelection: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contact_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvContactName = view.findViewById(R.id.tvContactName)
        tvContactLastName = view.findViewById(R.id.tvContactLastName)
        tvContactPhone = view.findViewById(R.id.tvContactPhone)
        tvContactAddress = view.findViewById(R.id.tvContactAddress)
        tvNoSelection = view.findViewById(R.id.tvNoSelection)
    }

    fun displayContact(contact: Contact) {
        tvNoSelection.visibility = View.GONE
        tvContactName.text = contact.name
        tvContactLastName.text = contact.lastName
        tvContactPhone.text = contact.phone
        tvContactAddress.text = contact.address
    }

    fun clearDisplay() {
        tvNoSelection.visibility = View.VISIBLE
        tvContactName.text = ""
        tvContactLastName.text = ""
        tvContactPhone.text = ""
        tvContactAddress.text = ""
    }
}

