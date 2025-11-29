package com.example.quotesapp

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import com.example.quotesapp.models.Quote
import com.google.gson.Gson

object DataManager {

    var data = emptyArray<Quote>()
    var currentPage= mutableStateOf(Pages.LISTING)
    var isLoaded = mutableStateOf(false)
    var currentQuote:Quote?= null

    fun loadAssestsFromFile(context: Context){

        val inputStrem = context.assets.open("quotes.json")
        val size = inputStrem.available()
        val buffer = ByteArray(size)
        inputStrem.read(buffer)
        inputStrem.close()
        val json = String(buffer, Charsets.UTF_8)
        val gson = Gson()
        data = gson.fromJson(json, Array<Quote>::class.java)
        isLoaded.value = true

    }

    fun switchPages(quote: Quote?) {
        if(currentPage.value==Pages.LISTING){
            currentQuote = quote
            currentPage.value = Pages.DETAIL
        } else{
            currentPage.value = Pages.LISTING
        }
    }

}


