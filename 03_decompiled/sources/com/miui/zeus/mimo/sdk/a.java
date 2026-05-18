package com.miui.zeus.mimo.sdk;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a<T extends IInterface> implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0830a();

    /* renamed from: a, reason: collision with root package name */
    public int f6539a;
    public b b;
    public T c;
    public boolean d;

    /* renamed from: com.miui.zeus.mimo.sdk.a$a, reason: collision with other inner class name */
    public class C0830a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            int readInt = parcel.readInt();
            if (readInt == 0) {
                ijiami_1011.s.s.s.d(new byte[]{32, 83, 68, 13, 10, 94, 34, Ascii.ETB, 87, 81, 67, 9, 19}, "a00de0");
                ijiami_1011.s.s.s.d(new byte[]{84, 16, 75, 14, 69, Ascii.DC2, 91, 69, 115, 83, 67, 15, 94, 12, Ascii.EM, 2, 86, 92, 70, 17, Ascii.DC2, 82, 82, 70, 88, 12, 74, Ascii.NAK, 86, 92, Ascii.NAK, 12, 83, 68, 94, 9, 95}, "1b9a72");
            } else {
                if (readInt == 1) {
                    return new c(parcel);
                }
                if (readInt == 2) {
                    return new e(parcel);
                }
                if (readInt == 3) {
                    return new d(parcel);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 90, 15, 95, 11, 78, 15, 69, 83, 83, 67, 15, 13, 90, 68, 69, Ascii.GS, 73, 4, 69, 8, 16}, "b4d1d9"));
                sb.append(readInt);
                ijiami_1011.s.s.s.d(new byte[]{113, 82, 17, 10, 95, 87, 34, Ascii.ETB, 87, 81, 67, 9, 66}, "01ec09");
            }
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public String f6540a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        public b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            this.f6540a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.h = str8;
        }
    }

    public a(Parcel parcel) {
        this.f6539a = a();
        if (parcel != null) {
            this.f6539a = a();
            this.b = a(parcel.readString());
            this.c = a(parcel.readStrongBinder());
            this.d = a(parcel.readInt());
        }
    }

    public int a() {
        throw null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        parcel.writeInt(this.f6539a);
        b bVar = this.b;
        if (bVar == null) {
            jSONObject = "";
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{86, 1, 98, 86, Ascii.ETB, Ascii.NAK, 3, 4, 81, 91}, "7e27df"), bVar.f6540a);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{81, 91, 90, 80, 95, 6, 42, 0, 75}, "24466a"), bVar.b);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 4, 0}, "2af0c9"), bVar.c);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{87, 69, 10, 112, 12, 7, 15, 11, 87, 92}, "65a3df"), bVar.d);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{65, 74, 80, 1, 93, 98, 0, 6, 89, 81, 80, 3}, "581b62"), bVar.e);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{80, 17, 17, 39, 90, 10, 4, 11, 70, 121, 83}, "1aad6c"), bVar.f);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{81, Ascii.DC2, 70, 50, 81, 85, 15, 4, 70, 69, 69, 3}, "0b6a82"), bVar.g);
                jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{90, 95, 87, 82, 84}, "40911e"), bVar.h);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jSONObject = jSONObject2.toString();
        }
        parcel.writeString(jSONObject);
        parcel.writeStrongInterface(this.c);
        parcel.writeInt(a(this.d));
    }

    public int a(boolean z) {
        return z ? 1 : 0;
    }

    public T a(IBinder iBinder) {
        throw null;
    }

    public boolean a(int i) {
        return i > 0;
    }

    public final b a(String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new b(jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{80, 80, 51, 86, Ascii.ETB, 65, 3, 4, 81, 91}, "14c7d2")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{82, 12, 86, 3, 80, 80, 42, 0, 75}, "1c8e97")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{68, 1, 87}, "6d190a")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{88, 66, 14, 32, 80, 3, 15, 11, 87, 92}, "92ec8b")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 68, 0, 85, 93, 50, 0, 6, 89, 81, 80, 3}, "46a66b")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{89, 66, Ascii.NAK, 113, 8, 90, 4, 11, 70, 121, 83}, "82e2d3")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{81, Ascii.DC4, 68, 53, 10, 80, 15, 4, 70, 69, 69, 3}, "0d4fc7")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{95, 90, 88, 85, 6}, "1566cb")));
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } catch (Exception e2) {
            Log.e(ijiami_1011.s.s.s.d(new byte[]{118, 86, Ascii.NAK, 89, 11, 93}, "75a0d3"), ijiami_1011.s.s.s.d(new byte[]{69, 7, Ascii.DC4, 66, 81, 32, 5, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 84, 13, 124, 8, 0, 94, Ascii.DC4, 4, 65, 95, Ascii.DC2}, "5ff14a"), e2);
            return null;
        }
    }
}
