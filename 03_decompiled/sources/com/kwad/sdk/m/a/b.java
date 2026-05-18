package com.kwad.sdk.m.a;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public static final String TAG = "Ranger_" + b.class.getSimpleName();
    public Object bmg;
    public String bmh;
    public String bmi;
    public boolean bmj;

    @NonNull
    public String bmk;
    public C0808b bml;
    public b bmm;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public String bmn;
        public String bmo;
        public String bmp;
        public List<String> bmq;
        public List<a> bmr = new ArrayList();
        public Object bms;
        public List<Object> bmt;
        public String className;
        public String fieldName;

        private Object TG() {
            Object obj = null;
            try {
            } catch (Exception e) {
                c.d(b.TAG, Log.getStackTraceString(e));
            }
            if (TextUtils.isEmpty(this.className)) {
                c.w(b.TAG, "SpecialParam className is null");
                return null;
            }
            obj = ab.hJ(this.className);
            c.d(b.TAG, "Class.forName(className):" + this.className + " value:" + obj);
            List<a> list = this.bmr;
            if (list != null && !list.isEmpty()) {
                for (a aVar : this.bmr) {
                    aVar.bms = obj;
                    c.d(b.TAG, "param.ob:" + aVar.bms);
                    try {
                        ab.a(aVar.bms, aVar.fieldName, aVar.getValue());
                    } catch (Exception e2) {
                        c.d(b.TAG, Log.getStackTraceString(e2));
                    }
                }
            }
            c.d(b.TAG, "return value in special:" + obj);
            return obj;
        }

        private Object TH() {
            if (TextUtils.isEmpty(this.bmp)) {
                return aq(this.bmn, this.bmo);
            }
            this.bmt = new ArrayList();
            Iterator<String> it = this.bmq.iterator();
            while (it.hasNext()) {
                Object aq = aq(this.bmp, it.next());
                if (aq != null) {
                    this.bmt.add(aq);
                }
            }
            return this.bmt;
        }

        private static Object aq(String str, String str2) {
            Object obj = null;
            try {
                Class<?> cls = Class.forName(str);
                if (cls == Integer.class) {
                    obj = Integer.valueOf(Integer.parseInt(str2));
                } else if (cls == Long.class) {
                    obj = Long.valueOf(Long.parseLong(str2));
                } else if (cls == Float.class) {
                    obj = Float.valueOf(Float.parseFloat(str2));
                } else if (cls == Boolean.class) {
                    obj = Boolean.valueOf(Boolean.parseBoolean(str2));
                } else if (cls == Double.class) {
                    obj = Double.valueOf(Double.parseDouble(str2));
                } else {
                    if (cls != String.class) {
                        str2 = null;
                    }
                    obj = str2;
                }
            } catch (Exception e) {
                c.w(b.TAG, Log.getStackTraceString(e));
            }
            return obj;
        }

        public final Object getValue() {
            return (TextUtils.isEmpty(this.bmn) && TextUtils.isEmpty(this.bmp)) ? TG() : TH();
        }
    }

    @KsJson
    /* renamed from: com.kwad.sdk.m.a.b$b, reason: collision with other inner class name */
    public static class C0808b extends com.kwad.sdk.core.response.a.a {
        public boolean bmu;
        public List<a> bmv;
        public Object[] bmw;
        public String name;

        public final boolean TF() {
            if (!TextUtils.isEmpty(this.name)) {
                return false;
            }
            List<a> list = this.bmv;
            return (list == null || list.isEmpty()) && this.bmw == null;
        }

        public final Object[] TI() {
            List<a> list = this.bmv;
            if (list == null || list.isEmpty()) {
                return null;
            }
            Object[] objArr = new Object[this.bmv.size()];
            for (int i = 0; i < this.bmv.size(); i++) {
                objArr[i] = this.bmv.get(i).getValue();
            }
            return objArr;
        }
    }

    public final boolean TF() {
        if (this.bmg != null || !TextUtils.isEmpty(this.bmh) || !TextUtils.isEmpty(this.bmi) || !TextUtils.isEmpty(this.bmk)) {
            return false;
        }
        C0808b c0808b = this.bml;
        if (c0808b != null && !c0808b.TF()) {
            return false;
        }
        b bVar = this.bmm;
        return bVar == null || bVar.TF();
    }
}
