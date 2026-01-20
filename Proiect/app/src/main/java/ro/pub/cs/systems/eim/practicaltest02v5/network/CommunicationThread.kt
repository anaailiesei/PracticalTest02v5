package ro.pub.cs.systems.eim.myapplication.network

import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import ro.pub.cs.systems.eim.practicaltest02v1.general.Constants
import ro.pub.cs.systems.eim.practicaltest02v1.general.Utilities.getReader
import ro.pub.cs.systems.eim.practicaltest02v1.general.Utilities.getWriter
import java.io.IOException
import java.net.Socket

class CommunicationThread(private val socket: Socket, private val map: HashMap<String, Pair<String, Int>>) :
    Thread() {

    override fun run() {
        try {
            Log.v(
                Constants.TAG,
                "Connection opened to " + socket.localAddress + ":" + socket.localPort + " from " + socket.inetAddress
            )
            // TODO 1: Aici alegi ce face serverul cu o conexiune deschisa
            // In exemplu el doar scrie mesajul din edit text in buffer si se inchide
            val reader = getReader(socket)

            val cerere = reader.readLine().toString()
            val printWriter = getWriter(socket)

            val tip = cerere.split(',').first()

            Log.i(Constants.TAG, "Topul e $tip")
            val cheie = cerere.split(',').get(1)


            val client = OkHttpClient()
            var time : Int? = null
            try {
                // Use skip parameter to get a different quote each time
                // TODO 1.2: Aici trimiti requestul GET
                val url = "https://time.now/developer/api/timezone/UTC"
                val request = Request.Builder()
                    .url(url)
                    .build()

                val response: Response = client.newCall(request).execute()
                //>

                if (response.isSuccessful && response.body != null) {
                    val jsonResponse = response.body!!.string()
                    Log.i(Constants.TAG, jsonResponse)
                    val jsonObject = JSONObject(jsonResponse)
//                        //>
                    time = jsonObject.getInt("unixtime")
                    Log.i(Constants.TAG, time.toString())
                }

            } catch (e: Exception) {
                Log.e(Constants.TAG, "Quotes request failed: ${e.message}")

            } finally {
                socket.close()
                Log.v(Constants.TAG, "Connection closed")
            }

            if (tip == "put") {
                Log.i(Constants.TAG, "Vede put")
                val valoare = cerere.split(',').get(2)
                map.put(cheie, Pair(valoare, time!!))

                if (!map.containsKey(cheie)) Log.i(Constants.TAG, "Nu vede bine")
            } else {
                Log.i(Constants.TAG, "A intrat aici")
                if (map.containsKey(cheie)) {

                    if (time!! - map.get(cheie)!!.second > 60) {
                        Log.i(Constants.TAG, "E mai putin de 60")
                        printWriter.println("none")
                        // îl stochezi în variabilă
                        Log.i(Constants.TAG, "Rezultatul e none")
                    } else {
                        Log.i(Constants.TAG, "E mai MULT de 60")
                        val valoare = map.get(cheie)!!.first
                        printWriter.println("$valoare")
                       // îl stochezi în variabilă
                        Log.i(Constants.TAG, "Rezultatul e $valoare")

                    }
                } else {
                    Log.i(Constants.TAG, "Nu e in map")
                    printWriter.println("none")
//                    printWriter.flush()// îl stochezi în variabilă
                    Log.i(Constants.TAG, "Rezultatul e none")

                }
            }
            //>


                // aici ai rezultatul înapoi

                // și dacă vrei: quoteTextView.text = result



        } catch (ioException: IOException) {
            Log.e(Constants.TAG, "An exception has occurred: " + ioException.message)
        }
    }
}
