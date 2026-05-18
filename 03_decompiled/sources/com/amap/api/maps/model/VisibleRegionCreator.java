package com.amap.api.maps.model;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class VisibleRegionCreator implements Parcelable.Creator<VisibleRegion> {
    public static final int CONTENT_DESCRIPTION = 0;

    public static void a(VisibleRegion visibleRegion, Parcel parcel, int i) {
        parcel.writeInt(visibleRegion.a());
        parcel.writeParcelable(visibleRegion.nearLeft, i);
        parcel.writeParcelable(visibleRegion.nearRight, i);
        parcel.writeParcelable(visibleRegion.farLeft, i);
        parcel.writeParcelable(visibleRegion.farRight, i);
        parcel.writeParcelable(visibleRegion.latLngBounds, i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public VisibleRegion createFromParcel(Parcel parcel) {
        LatLng latLng;
        LatLng latLng2;
        LatLng latLng3;
        LatLng latLng4;
        LatLng latLng5;
        LatLngBounds latLngBounds;
        int readInt = parcel.readInt();
        try {
            latLng2 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            try {
                latLng3 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                try {
                    latLng4 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                    try {
                        latLng = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                    } catch (BadParcelableException e) {
                        e = e;
                        latLng = null;
                    }
                } catch (BadParcelableException e2) {
                    e = e2;
                    latLng = null;
                    latLng4 = null;
                }
            } catch (BadParcelableException e3) {
                e = e3;
                latLng = null;
                latLng3 = null;
                latLng4 = latLng3;
                e.printStackTrace();
                latLng5 = latLng;
                latLngBounds = null;
                return new VisibleRegion(readInt, latLng2, latLng3, latLng4, latLng5, latLngBounds);
            }
        } catch (BadParcelableException e4) {
            e = e4;
            latLng = null;
            latLng2 = null;
            latLng3 = null;
        }
        try {
            latLngBounds = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
            latLng5 = latLng;
        } catch (BadParcelableException e5) {
            e = e5;
            e.printStackTrace();
            latLng5 = latLng;
            latLngBounds = null;
            return new VisibleRegion(readInt, latLng2, latLng3, latLng4, latLng5, latLngBounds);
        }
        return new VisibleRegion(readInt, latLng2, latLng3, latLng4, latLng5, latLngBounds);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public VisibleRegion[] newArray(int i) {
        return new VisibleRegion[i];
    }
}
