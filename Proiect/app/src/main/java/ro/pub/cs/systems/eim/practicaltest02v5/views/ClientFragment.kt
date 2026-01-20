package ro.pub.cs.systems.eim.myapplication.views

import android.os.Bundle
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import ro.pub.cs.systems.eim.myapplication.network.ClientAsyncTask
import ro.pub.cs.systems.eim.practicaltest02v5.R

class ClientFragment : Fragment() {


    private var serverPortEditText: EditText? = null
    private var serverMessageTextView: TextView? = null
    private var serverTextContentWatcher : TextWatcher? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        parent: ViewGroup?,
        state: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_client, parent, false)
        serverPortEditText = view.findViewById(R.id.server_port_edit_text)
        serverMessageTextView = view.findViewById(R.id.server_message_text_view)
        val displayMessageButton: Button = view.findViewById(R.id.display_message_button)
        val cerereEditText: EditText = view.findViewById(R.id.cerere)

        displayMessageButton.setOnClickListener {
            val cerere = cerereEditText.text.toString().trim()
            val portStr = serverPortEditText?.text?.toString()?.trim().orEmpty()
            val port = portStr.toIntOrNull() ?: return@setOnClickListener
            if (cerere.isEmpty()) return@setOnClickListener

            ClientAsyncTask(serverMessageTextView!!).execute(cerere, portStr)
        }
        return view
    }
}