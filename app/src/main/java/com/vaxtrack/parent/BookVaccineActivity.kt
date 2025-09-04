package com.vaxtrack.parent

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.vaxtrack.R
import com.vaxtrack.common.ActionResultActivity
import com.vaxtrack.net.ApiClient
import com.vaxtrack.net.ApiService
import com.vaxtrack.net.dto.ChildResponse
import com.vaxtrack.net.dto.VaccineBookingDto
import com.vaxtrack.net.dto.VaccineBookingResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class BookVaccineActivity : AppCompatActivity() {
    val api: ApiService = ApiClient.getClient(this).create(ApiService::class.java)
    val items: MutableList<String?> = ArrayList()
    val dto = VaccineBookingDto()
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_book_vaccine)
        val c = findViewById<EditText>(R.id.etChildId)
        val cl = findViewById<EditText>(R.id.etClinicId)
        val d = findViewById<EditText>(R.id.etDoctorId)
        val date = findViewById<EditText>(R.id.etDate)
        val type = findViewById<EditText>(R.id.etVaccineType)
        val autoComplete = findViewById<AutoCompleteTextView>(R.id.autoComplete)
        val btn = findViewById<Button>(R.id.btnBook)

        getChildren()
        autoComplete.setAdapter(ArrayAdapter(
            this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            items))

        autoComplete.setOnItemClickListener{ _: AdapterView<*>, r: View, _: Int, _: Long ->
            //Toast.makeText(this@BookVaccineActivity, autoComplete.text, Toast.LENGTH_SHORT).show()
            dto.childId = autoComplete.text.toString().trim { it <= ' ' }.toLong()

        }

        btn.setOnClickListener { v: View? ->

           // dto.childId = c.text.toString().trim { it <= ' ' }.toLong()
            dto.clinicId = cl.text.toString().trim { it <= ' ' }.toLong()
            dto.doctorId = d.text.toString().trim { it <= ' ' }.toLong()
            dto.date = date.text.toString().trim { it <= ' ' }
            dto.vaccineType = type.text.toString().trim { it <= ' ' }
            api.createBooking(dto).enqueue(object : Callback<VaccineBookingResponse?> {
                override fun onResponse(
                    c: Call<VaccineBookingResponse?>,
                    r: Response<VaccineBookingResponse?>
                ) {
                    val msg =
                        if (r.isSuccessful && r.body() != null) r.body()!!.message else "Failed to book vaccine"
                    val i = Intent(this@BookVaccineActivity, ActionResultActivity::class.java)
                    i.putExtra("message", msg)
                    startActivity(i)
                    finish()
                }

                override fun onFailure(c: Call<VaccineBookingResponse?>, t: Throwable) {
                    Toast.makeText(
                        this@BookVaccineActivity,
                        "Error: " + t.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }



    }

    private fun getChildren() {
        api.getChildren().enqueue(object : Callback<MutableList<ChildResponse?>?> {
            override fun onResponse(
                p0: Call<MutableList<ChildResponse?>?>,
                p1: Response<MutableList<ChildResponse?>?>
            ) {
                if (p1.isSuccessful && p1.body() != null) {
                    for (x in p1.body()!!) items.add(x?.id.toString())
                } else Toast.makeText(this@BookVaccineActivity, "", Toast.LENGTH_SHORT).show()
            }

            override fun onFailure(c: Call<MutableList<ChildResponse?>?>, t: Throwable) {
                Toast.makeText(this@BookVaccineActivity, "Error: " + t.message, Toast.LENGTH_SHORT)
                    .show()
            }
        })
    }
}
