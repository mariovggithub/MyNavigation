package uts.c14230194.mynavigation.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import uts.c14230194.mynavigation.Bahan

class SharedPreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("BahanPrefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val KEY_BAHAN = "dt_bahan"
        private const val KEY_CART = "dt_cart"
        private const val KEY_BOUGHT = "dt_bought"
        private const val KEY_INITIALIZED = "is_initialized"
    }

    // Save list bahan
    fun saveBahanList(bahanList: List<Bahan>) {
        val json = gson.toJson(bahanList)
        prefs.edit().putString(KEY_BAHAN, json).apply()
    }

    // Get list bahan
    fun getBahanList(): List<Bahan> {
        val json = prefs.getString(KEY_BAHAN, null) ?: return emptyList()
        val type = object : TypeToken<List<Bahan>>() {}.type
        return gson.fromJson(json, type)
    }

    // Save cart list
    fun saveCartList(cartList: List<Bahan>) {
        val json = gson.toJson(cartList)
        prefs.edit().putString(KEY_CART, json).apply()
    }

    // Get cart list
    fun getCartList(): List<Bahan> {
        val json = prefs.getString(KEY_CART, null) ?: return emptyList()
        val type = object : TypeToken<List<Bahan>>() {}.type
        return gson.fromJson(json, type)
    }

    // Save bought list
    fun saveBoughtList(boughtList: List<Bahan>) {
        val json = gson.toJson(boughtList)
        prefs.edit().putString(KEY_BOUGHT, json).apply()
    }

    // Get bought list
    fun getBoughtList(): List<Bahan> {
        val json = prefs.getString(KEY_BOUGHT, null) ?: return emptyList()
        val type = object : TypeToken<List<Bahan>>() {}.type
        return gson.fromJson(json, type)
    }

    // Check if initialized
    fun isInitialized(): Boolean {
        return prefs.getBoolean(KEY_INITIALIZED, false)
    }

    // Set initialized
    fun setInitialized(value: Boolean) {
        prefs.edit().putBoolean(KEY_INITIALIZED, value).apply()
    }

    // Add bahan to cart
    fun addToCart(bahan: Bahan) {
        val cartList = getCartList().toMutableList()
        if (!cartList.any { it.id == bahan.id }) {
            cartList.add(bahan)
            saveCartList(cartList)
        }
    }

    // Remove from cart
    fun removeFromCart(bahanId: String) {
        val cartList = getCartList().toMutableList()
        cartList.removeAll { it.id == bahanId }
        saveCartList(cartList)
    }

    // Add to bought
    fun addToBought(bahan: Bahan) {
        val boughtList = getBoughtList().toMutableList()
        if (!boughtList.any { it.id == bahan.id }) {
            boughtList.add(bahan)
            saveBoughtList(boughtList)
        }
    }

    // Move from cart to bought
    fun moveCartToBought(bahan: Bahan) {
        addToBought(bahan)
        removeFromCart(bahan.id)
    }
}