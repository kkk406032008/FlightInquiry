package com.example.flightinquiry.model

import android.os.Parcel
import android.os.Parcelable

data class ResponseData(
    val flightInfoList: ArrayList<FlightInfo> = ArrayList()
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.createTypedArrayList(FlightInfo.CREATOR)!!
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {

    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<ResponseData> {
        override fun createFromParcel(parcel: Parcel): ResponseData {
            return ResponseData(parcel)
        }

        override fun newArray(size: Int): Array<ResponseData?> {
            return arrayOfNulls(size)
        }
    }
}

