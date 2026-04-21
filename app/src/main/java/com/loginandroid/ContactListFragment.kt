package com.loginandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

class ContactListFragment : Fragment() {

    private lateinit var lvContacts: ListView
    private var onContactSelectedListener: OnContactSelectedListener? = null
    
    private val contacts = listOf(
        Contact(1, "Juan", "García", "123456789", "C/Calle 1"),
        Contact(2, "María", "López", "234567890", "C/Calle 2"),
        Contact(3, "Carlos", "Martínez", "345678901", "C/Calle 3"),
        Contact(4, "Ana", "Rodríguez", "456789012", "C/Calle 4"),
        Contact(5, "Pedro", "Sánchez", "567890123", "C/Calle 5"),
        Contact(6, "Isabel", "Fernández", "678901234", "C/Calle 6"),
        Contact(7, "David", "Jiménez", "789012345", "C/Calle 7"),
        Contact(8, "Laura", "Díaz", "890123456", "C/Calle 8")
    )

    interface OnContactSelectedListener {
        fun onContactSelected(contact: Contact)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contact_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lvContacts = view.findViewById(R.id.lvContacts)

        val contactNames = contacts.map { "${it.fullName()}\n${it.phone}" }
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            contactNames
        )
        lvContacts.adapter = adapter

        lvContacts.setOnItemClickListener { _, _, position, _ ->
            onContactSelectedListener?.onContactSelected(contacts[position])
        }
    }

    fun setOnContactSelectedListener(listener: OnContactSelectedListener) {
        this.onContactSelectedListener = listener
    }
}

