package com.pearl.myapplication.model

import android.os.Parcel
import android.os.Parcelable

class UserItem : ArrayList<UserItemItem>()

data class UserItemItem(
    val address: Address,
    val company: Company,
    val email: String,
    val id: Int,
    val name: String,
    val phone: String,
    val username: String,
    val website: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readParcelable(Address::class.java.classLoader)!!,
        parcel.readParcelable(Company::class.java.classLoader)!!,
        parcel.readString()!!,
        parcel.readInt(),
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeParcelable(address, flags)
        parcel.writeParcelable(company, flags)
        parcel.writeString(email)
        parcel.writeInt(id)
        parcel.writeString(name)
        parcel.writeString(phone)
        parcel.writeString(username)
        parcel.writeString(website)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<UserItemItem> {
        override fun createFromParcel(parcel: Parcel): UserItemItem = UserItemItem(parcel)
        override fun newArray(size: Int): Array<UserItemItem?> = arrayOfNulls(size)
    }
}

data class Address(
    val city: String,
    val geo: Geo,
    val street: String,
    val suite: String,
    val zipcode: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readParcelable(Geo::class.java.classLoader)!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(city)
        parcel.writeParcelable(geo, flags)
        parcel.writeString(street)
        parcel.writeString(suite)
        parcel.writeString(zipcode)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Address> {
        override fun createFromParcel(parcel: Parcel): Address = Address(parcel)
        override fun newArray(size: Int): Array<Address?> = arrayOfNulls(size)
    }
}

data class Company(
    val bs: String,
    val catchPhrase: String,
    val name: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(bs)
        parcel.writeString(catchPhrase)
        parcel.writeString(name)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Company> {
        override fun createFromParcel(parcel: Parcel): Company = Company(parcel)
        override fun newArray(size: Int): Array<Company?> = arrayOfNulls(size)
    }
}

data class Geo(
    val lat: String,
    val lng: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(lat)
        parcel.writeString(lng)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Geo> {
        override fun createFromParcel(parcel: Parcel): Geo = Geo(parcel)
        override fun newArray(size: Int): Array<Geo?> = arrayOfNulls(size)
    }
}
