package com.yfanads.android.adx.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SerializableMap implements Parcelable {
    public static final Parcelable.Creator<SerializableMap> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f12497a;

    public class a implements Parcelable.Creator<SerializableMap> {
        @Override // android.os.Parcelable.Creator
        public final SerializableMap createFromParcel(Parcel parcel) {
            return new SerializableMap(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final SerializableMap[] newArray(int i) {
            return new SerializableMap[i];
        }
    }

    public SerializableMap() {
        this.f12497a = new HashMap();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12497a.size());
        for (Map.Entry<String, Object> entry : this.f12497a.entrySet()) {
            parcel.writeString(entry.getKey());
            Object value = entry.getValue();
            if (value instanceof String) {
                parcel.writeInt(0);
                parcel.writeString((String) value);
            } else if (value instanceof Integer) {
                parcel.writeInt(1);
                parcel.writeInt(((Integer) value).intValue());
            } else if (value instanceof Long) {
                parcel.writeInt(2);
                parcel.writeLong(((Long) value).longValue());
            } else if (value instanceof Boolean) {
                parcel.writeInt(3);
                parcel.writeByte(((Boolean) value).booleanValue() ? (byte) 1 : (byte) 0);
            } else if (value instanceof Float) {
                parcel.writeInt(4);
                parcel.writeFloat(((Float) value).floatValue());
            } else if (value instanceof Double) {
                parcel.writeInt(5);
                parcel.writeDouble(((Double) value).doubleValue());
            } else if (value instanceof Parcelable) {
                parcel.writeInt(6);
                parcel.writeParcelable((Parcelable) value, i);
            } else {
                parcel.writeInt(0);
                parcel.writeString(value != null ? value.toString() : "");
            }
        }
    }

    public SerializableMap(Map<String, Object> map) {
        this.f12497a = map == null ? new HashMap<>() : map;
    }

    public SerializableMap(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f12497a = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            String readString = parcel.readString();
            switch (parcel.readInt()) {
                case 0:
                    this.f12497a.put(readString, parcel.readString());
                    break;
                case 1:
                    this.f12497a.put(readString, Integer.valueOf(parcel.readInt()));
                    break;
                case 2:
                    this.f12497a.put(readString, Long.valueOf(parcel.readLong()));
                    break;
                case 3:
                    this.f12497a.put(readString, Boolean.valueOf(parcel.readByte() != 0));
                    break;
                case 4:
                    this.f12497a.put(readString, Float.valueOf(parcel.readFloat()));
                    break;
                case 5:
                    this.f12497a.put(readString, Double.valueOf(parcel.readDouble()));
                    break;
                case 6:
                    this.f12497a.put(readString, parcel.readParcelable(getClass().getClassLoader()));
                    break;
            }
        }
    }
}
