package com.example.flightinquiry.model

import android.os.Parcel
import android.os.Parcelable

data class FlightInfo(
    val expectTime: String,
    val realTime: String,
    val airLineName: String,
    val airLineCode: String,
    val airLineLogo: String,
    val airLineUrl: String,
    val airLineNum: String,
    val upAirportCode: String,
    val upAirportName: String,
    val airPlaneType: String,
    val airBoardingGate: String,
    val airFlyStatus: String,
    val airFlyDelayCause: String,

): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(expectTime)
        parcel.writeString(realTime)
        parcel.writeString(airLineName)
        parcel.writeString(airLineCode)
        parcel.writeString(airLineLogo)
        parcel.writeString(airLineUrl)
        parcel.writeString(airLineNum)
        parcel.writeString(upAirportCode)
        parcel.writeString(upAirportName)
        parcel.writeString(airPlaneType)
        parcel.writeString(airBoardingGate)
        parcel.writeString(airFlyStatus)
        parcel.writeString(airFlyDelayCause)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<FlightInfo> {
        override fun createFromParcel(parcel: Parcel): FlightInfo {
            return FlightInfo(parcel)
        }

        override fun newArray(size: Int): Array<FlightInfo?> {
            return arrayOfNulls(size)
        }
    }
}