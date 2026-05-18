package com.getui.gtc.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray<C0407a> f4738a = new SparseArray<>();
    public boolean b = false;
    private String c;

    /* renamed from: com.getui.gtc.entity.a$a, reason: collision with other inner class name */
    public static class C0407a implements Parcelable {
        public static final Parcelable.Creator<C0407a> CREATOR = new Parcelable.Creator<C0407a>() { // from class: com.getui.gtc.entity.a.a.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ C0407a createFromParcel(Parcel parcel) {
                return new C0407a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ C0407a[] newArray(int i) {
                return new C0407a[i];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        public int f4739a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public long g;
        public String h;
        public boolean i;
        public boolean j;

        public C0407a() {
        }

        public final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f4739a);
                jSONObject.put("version", this.b);
                jSONObject.put("name", this.c);
                jSONObject.put("cls_name", this.d);
                jSONObject.put("url", this.h);
                jSONObject.put("isdestroy", this.i);
                jSONObject.put("effective", String.valueOf(this.g));
                jSONObject.put("key", this.f);
                jSONObject.put("checksum", this.e);
            } catch (Exception e) {
                com.getui.gtc.i.c.a.b(e);
            }
            return jSONObject.toString();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f4739a);
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeLong(this.g);
            parcel.writeString(this.h);
            parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        }

        public C0407a(Parcel parcel) {
            this.f4739a = parcel.readInt();
            this.b = parcel.readString();
            this.c = parcel.readString();
            this.d = parcel.readString();
            this.e = parcel.readString();
            this.f = parcel.readString();
            this.g = parcel.readLong();
            this.h = parcel.readString();
            this.i = parcel.readByte() != 0;
            this.j = parcel.readByte() != 0;
        }
    }

    public final C0407a a(int i) {
        SparseArray<C0407a> sparseArray = this.f4738a;
        return sparseArray.get(sparseArray.keyAt(i));
    }

    public final C0407a b(int i) {
        return this.f4738a.get(i);
    }

    public final void c(int i) {
        this.f4738a.removeAt(i);
    }

    public static a a(Map<String, String> map) {
        long j;
        String str = map.get("ext_infos");
        a aVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            a aVar2 = new a();
            aVar2.c = jSONObject.getString("version");
            String str2 = map.get("sdk.gtc.gws.load.enable");
            if (!TextUtils.isEmpty(str2) && !"none".equals(str2)) {
                aVar2.b = Boolean.parseBoolean(str2);
            }
            JSONArray jSONArray = jSONObject.getJSONArray("extensions");
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    C0407a c0407a = new C0407a();
                    c0407a.f4739a = jSONObject2.getInt("id");
                    c0407a.b = jSONObject2.getString("version");
                    c0407a.c = jSONObject2.getString("name");
                    c0407a.d = jSONObject2.getString("cls_name");
                    c0407a.h = jSONObject2.getString("url");
                    c0407a.e = jSONObject2.getString("checksum");
                    c0407a.f = jSONObject2.getString("key");
                    if (jSONObject2.has("isdestroy")) {
                        c0407a.i = jSONObject2.getBoolean("isdestroy");
                    }
                    if (jSONObject2.has("effective")) {
                        try {
                            j = Long.parseLong(jSONObject2.getString("effective")) * 1000;
                        } catch (Exception e) {
                            com.getui.gtc.i.c.a.c(e);
                            j = 0;
                        }
                        c0407a.g = j;
                    }
                    aVar2.f4738a.put(c0407a.f4739a, c0407a);
                }
            }
            aVar = aVar2;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
        String str3 = map.get("sdk.push.plugins");
        if (aVar != null && !TextUtils.isEmpty(str3)) {
            for (String str4 : str3.split(",")) {
                try {
                    C0407a b = aVar.b(Integer.parseInt(str4));
                    if (b != null) {
                        b.j = true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return aVar;
    }

    public final String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.c);
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("extensions", jSONArray);
            int size = this.f4738a.size();
            for (int i = 0; i < size; i++) {
                SparseArray<C0407a> sparseArray = this.f4738a;
                jSONArray.put(i, new JSONObject(sparseArray.get(sparseArray.keyAt(i)).a()));
            }
        } catch (Exception e) {
            com.getui.gtc.i.c.a.b(e);
        }
        return jSONObject.toString();
    }
}
