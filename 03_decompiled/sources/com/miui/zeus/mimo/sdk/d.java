package com.miui.zeus.mimo.sdk;

import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.miui.zeus.mimo.sdk.a<IDownloadListener> {
    public String e;
    public int f;
    public boolean g;
    public boolean h;
    public b i;
    public a j;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f6671a;
        public String b;
        public String c;
        public String d;
        public long e;
        public String f;
        public int g;
        public int h;

        public a() {
            this.g = 0;
            this.h = 0;
        }

        public a(String str, String str2, String str3, String str4, int i, String str5, int i2, int i3) {
            this.f6671a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = i;
            this.f = str5;
            this.g = i2;
            this.h = i3;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public boolean f6672a;
        public boolean b;

        public b(boolean z, boolean z2) {
            this.f6672a = z;
            this.b = z2;
        }

        public static b a(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new b(jSONObject.optBoolean(ijiami_1011.s.s.s.d(new byte[]{82, 84, 92, 118, 85, 87, 2, 0, 94}, "152549")), jSONObject.optBoolean(ijiami_1011.s.s.s.d(new byte[]{93, 89, Ascii.SYN, 94, 94, 69, Ascii.DC2, 50, 90, 85, 89, 34, 86, 71, 11, 95, 88, 87, 5, 54, 70, 81, 69, Ascii.DC2}, "90e376")));
            } catch (Exception e) {
                Log.e(ijiami_1011.s.s.s.d(new byte[]{112, 13, Ascii.DC4, 8, 8, 14, 0, 1, 115, 83, 67, 15, 91, 12}, "4bcfda"), ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 87, 17, 69, 84, 17, 44, 12, 92, 89, 116, 7, 16, 82, 32, 89, 95, 87, 8, 2, Ascii.DC2, 85, Ascii.ETB, 92, 66}, "b6c611"), e);
                return null;
            }
        }
    }

    public d(Parcel parcel) {
        super(parcel);
        try {
            String readString = parcel.readString();
            this.e = readString;
            if (TextUtils.isEmpty(readString)) {
                this.e = b();
            }
            this.f = parcel.readInt();
            this.g = a(parcel.readInt());
            this.h = a(parcel.readInt());
            this.i = b.a(parcel.readString());
            a b2 = b(parcel.readString());
            this.j = b2;
            if (b2 == null) {
                this.j = new a();
            }
        } catch (Exception e) {
            Log.e(ijiami_1011.s.s.s.d(new byte[]{118, 9, 66, 88, 93, 13, 0, 1, 115, 83, 67, 15, 93, 8}, "2f561b"), ijiami_1011.s.s.s.d(new byte[]{114, 13, 65, 8, 84, 91, 0, 1, 115, 83, 67, 15, 89, 12, Ascii.SYN, Ascii.SYN, 89, 70, Ascii.DC2, 0, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 86, Ascii.DC4, 85, 7, 90, 70, 93, Ascii.DC4, 91, 69}, "6b6f84"), e);
        }
    }

    public static String b() {
        String str = ijiami_1011.s.s.s.d(new byte[]{126, 32, 122, 114, 111, 52, 32, 38, 121, 113, 112, 35, 2}, "8a170d") + String.valueOf(System.currentTimeMillis()).hashCode();
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{83, 87, 12, 3, Ascii.ETB, 82, Ascii.NAK, 0, Ascii.DC2, 86, 86, 13, 81, Ascii.DC2, Ascii.DC2, 7, 6, 88, 0, 2, 87, 126, 86, 11, 81, 105}, "42bfe3"));
        sb.append(str);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{60}, "afdb24"));
        ijiami_1011.s.s.s.d(new byte[]{116, 11, Ascii.DC4, 15, 85, 95, 0, 1, 115, 83, 67, 15, 95, 10}, "0dca90");
        return str;
    }

    @Override // com.miui.zeus.mimo.sdk.a
    public int a() {
        return 3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(a(this.g));
        parcel.writeInt(a(this.h));
        b bVar = this.i;
        bVar.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{86, 3, 92, 34, 86, 15, 2, 0, 94}, "5b2a7a"), bVar.f6672a);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{0, 94, 16, 15, 10, 66, Ascii.DC2, 50, 90, 85, 89, 34, 11, SignedBytes.MAX_POWER_OF_TWO, 13, 14, 12, 80, 5, 54, 70, 81, 69, Ascii.DC2}, "d7cbc1"), bVar.b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        parcel.writeString(jSONObject.toString());
        a aVar = this.j;
        aVar.getClass();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{84, 86, 68, 13, 84, 86, 0, 1, 103, 66, 91}, "093c89"), aVar.f6671a);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{94, 2, 13, 90, 101, 70, 13}, "7ab404"), aVar.b);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{69, 91, SignedBytes.MAX_POWER_OF_TWO, 13, 1}, "124ad6"), aVar.c);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{70, 76, 9, 9, 89, 66, Ascii.CAN}, "59dd80"), aVar.d);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{68, 92, 75, 85}, "7510e2"), aVar.e);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{83, 85, 66, 92, 6, 90, 19, Ascii.FS}, "0469a5"), aVar.f);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{92, 0, 19, 8, 6, 67, 37, 10, 69, 94, 91, 9, 80, 5, 53, 26, 19, 82}, "1aacc7"), aVar.g);
            jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{12, 82, 19, 13, 87, 66, 39, 9, 93, 81, 67, 37, 0, 65, 5, 54, 93, 69, 8, 17, 91, 95, 89}, "a3af26"), aVar.h);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        parcel.writeString(jSONObject2.toString());
    }

    @Override // com.miui.zeus.mimo.sdk.a
    public IDownloadListener a(IBinder iBinder) {
        return IDownloadListener.Stub.asInterface(iBinder);
    }

    public final a b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new a(jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{85, 11, 19, 11, 90, 13, 0, 1, 103, 66, 91}, "1dde6b")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{11, 5, 13, 12, 48, 65, 13}, "bfbbe3")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 94, 71, 95, 1}, "f733d4")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{69, 70, 92, 12, 83, 74, Ascii.CAN}, "631a28")), jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{67, 90, 75, 87}, "031215")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{82, 3, 69, 1, 95, 93, 19, Ascii.FS}, "1b1d82")), jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{89, 87, 75, 93, 3, Ascii.ETB, 37, 10, 69, 94, 91, 9, 85, 82, 109, 79, Ascii.SYN, 6}, "4696fc")), jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{89, 4, SignedBytes.MAX_POWER_OF_TWO, 92, 3, 69, 39, 9, 93, 81, 67, 37, 85, Ascii.ETB, 86, 103, 9, 66, 8, 17, 91, 95, 89}, "4e27f1")));
        } catch (Exception e) {
            try {
                Log.e(ijiami_1011.s.s.s.d(new byte[]{32, 10, 70, 88, 15, 86, 0, 1, 115, 83, 67, 15, 11, 11}, "de16c9"), ijiami_1011.s.s.s.d(new byte[]{72, 80, Ascii.SYN, 16, 6, 66, 44, 12, 92, 89, 116, 7, 74, 85, 39, 12, 13, 4, 8, 2, Ascii.DC2, 85, Ascii.ETB, 92, Ascii.CAN}, "81dccb"), e);
                return null;
            } catch (Exception e2) {
                Log.e(ijiami_1011.s.s.s.d(new byte[]{116, 11, SignedBytes.MAX_POWER_OF_TWO, 8, 15, 14, 0, 1, 115, 83, 67, 15, 95, 10}, "0d7fca"), ijiami_1011.s.s.s.d(new byte[]{68, 84, Ascii.SYN, Ascii.NAK, 93, 66, 37, 10, 69, 94, 91, 9, 85, 81, 45, 8, 94, 13, 65, 0, Ascii.DC2, 10, Ascii.ETB}, "45df8b"), e2);
                return null;
            }
        }
    }
}
