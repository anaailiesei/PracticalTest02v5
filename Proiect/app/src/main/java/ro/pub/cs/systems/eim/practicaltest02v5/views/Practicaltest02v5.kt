package ro.pub.cs.systems.eim.practicaltest02v5.views

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import ro.pub.cs.systems.eim.myapplication.views.ClientFragment
import ro.pub.cs.systems.eim.myapplication.views.ServerFragment
import ro.pub.cs.systems.eim.practicaltest02v5.R

class Practicaltest02v5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test02v5_main)

        val fragmentManager: FragmentManager = supportFragmentManager
        val fragmentTransaction: FragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.add(R.id.server_frame_layout, ServerFragment())
        fragmentTransaction.add(R.id.client_frame_layout, ClientFragment())
        fragmentTransaction.commit()
    }
}