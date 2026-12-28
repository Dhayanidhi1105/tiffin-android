
package com.dhaya.tiffin.data.repository

import android.content.Context
import com.dhaya.tiffin.data.local.KitchenJsonParser
import com.dhaya.tiffin.data.model.Kitchen

class KitchenRepository(
    private val parser: KitchenJsonParser
) {

    fun getKitchens(context: Context): List<Kitchen> {
        return parser.loadKitchens(context)
    }
}
