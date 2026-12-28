
package com.dhaya.tiffin.data.local

import android.content.Context
import com.dhaya.tiffin.data.model.Kitchen
import org.json.JSONArray

class KitchenJsonParser {

    fun loadKitchens(context: Context): List<Kitchen> {

        val jsonString = context.assets
            .open("kitchens.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonArray = JSONArray(jsonString)

        return List(jsonArray.length()) { index ->

            val item = jsonArray.getJSONObject(index)

            val menuArray = item.getJSONArray("weeklyMenu")

            val weeklyMenu = List(menuArray.length()) { menuIndex ->
                menuArray.getString(menuIndex)
            }

            Kitchen(
                id = item.getInt("id"),
                name = item.getString("name"),
                cuisine = item.getString("cuisine"),
                price = item.getInt("price"),
                isVegetarian = item.getBoolean("isVegetarian"),
                rating = item.getDouble("rating"),
                weeklyMenu = weeklyMenu
            )
        }
    }
}
