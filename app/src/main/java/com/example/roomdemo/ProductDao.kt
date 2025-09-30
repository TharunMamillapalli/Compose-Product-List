package com.example.roomdemo

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ProductDao {
    @Insert
    fun insertProduct(product: Product)
    @Query("SELECT * FROM PRODUCTS WHERE productName= :name")
    fun findProduct(name: String):List<Product>
    @Query("DELETE FROM PRODUCTS WHERE productName= :name")
    fun deleteProduct(name: String)
    @Query("SELECT * FROM PRODUCTS")
    fun getAllProducts(): LiveData<List<Product>>
}