package com.loginandroid

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class ContactsActivity : AppCompatActivity(), ContactListFragment.OnContactSelectedListener {

    private lateinit var contactDetailFragment: ContactDetailFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contacts)

        if (savedInstanceState == null) {
            val contactListFragment = ContactListFragment()
            contactDetailFragment = ContactDetailFragment()

            contactListFragment.setOnContactSelectedListener(this)

            supportFragmentManager.beginTransaction().apply {
                add(R.id.fragmentContainerList, contactListFragment)
                add(R.id.fragmentContainerDetail, contactDetailFragment)
                commit()
            }
        } else {
            contactDetailFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainerDetail) as ContactDetailFragment
        }
    }

    override fun onContactSelected(contact: Contact) {
        contactDetailFragment.displayContact(contact)
    }
}

