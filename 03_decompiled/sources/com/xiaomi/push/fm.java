package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fm implements fq {

    /* renamed from: a, reason: collision with root package name */
    private String f12208a;

    /* renamed from: a, reason: collision with other field name */
    private List<fm> f493a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f494a;
    private String b;

    /* renamed from: b, reason: collision with other field name */
    private String[] f495b;
    private String c;

    public fm(String str, String str2, String[] strArr, String[] strArr2) {
        this.f493a = null;
        this.f12208a = str;
        this.b = str2;
        this.f494a = strArr;
        this.f495b = strArr2;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f12208a);
        bundle.putString("ext_ns", this.b);
        bundle.putString("ext_text", this.c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f494a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f494a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f495b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<fm> list = this.f493a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f493a));
        }
        return bundle;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return !TextUtils.isEmpty(this.c) ? fy.b(this.c) : this.c;
    }

    @Override // com.xiaomi.push.fq
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f12208a);
        if (!TextUtils.isEmpty(this.b)) {
            sb.append(" xmlns=\"");
            sb.append(this.b);
            sb.append("\"");
        }
        String[] strArr = this.f494a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f494a.length; i++) {
                if (!TextUtils.isEmpty(this.f495b[i])) {
                    sb.append(PPSLabelView.Code);
                    sb.append(this.f494a[i]);
                    sb.append("=\"");
                    sb.append(fy.a(this.f495b[i]));
                    sb.append("\"");
                }
            }
        }
        if (TextUtils.isEmpty(this.c)) {
            List<fm> list = this.f493a;
            if (list == null || list.size() <= 0) {
                sb.append("/>");
                return sb.toString();
            }
            sb.append(">");
            Iterator<fm> it = this.f493a.iterator();
            while (it.hasNext()) {
                sb.append(it.next().d());
            }
        } else {
            sb.append(">");
            sb.append(this.c);
        }
        sb.append("</");
        sb.append(this.f12208a);
        sb.append(">");
        return sb.toString();
    }

    public String toString() {
        return d();
    }

    public fm(String str, String str2, String[] strArr, String[] strArr2, String str3, List<fm> list) {
        this.f12208a = str;
        this.b = str2;
        this.f494a = strArr;
        this.f495b = strArr2;
        this.c = str3;
        this.f493a = list;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Parcelable m510a() {
        return a();
    }

    public static fm a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> keySet = bundle2.keySet();
        String[] strArr = new String[keySet.size()];
        String[] strArr2 = new String[keySet.size()];
        int i = 0;
        for (String str : keySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new fm(string, string2, strArr, strArr2, string3, arrayList);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m511a() {
        return this.f12208a;
    }

    public String a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (this.f494a == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.f494a;
            if (i >= strArr.length) {
                return null;
            }
            if (str.equals(strArr[i])) {
                return this.f495b[i];
            }
            i++;
        }
    }

    public void a(fm fmVar) {
        if (this.f493a == null) {
            this.f493a = new ArrayList();
        }
        if (this.f493a.contains(fmVar)) {
            return;
        }
        this.f493a.add(fmVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m512a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.c = str;
        } else {
            this.c = fy.a(str);
        }
    }

    public static Parcelable[] a(List<fm> list) {
        return a((fm[]) list.toArray(new fm[list.size()]));
    }

    public static Parcelable[] a(fm[] fmVarArr) {
        if (fmVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[fmVarArr.length];
        for (int i = 0; i < fmVarArr.length; i++) {
            parcelableArr[i] = fmVarArr[i].m510a();
        }
        return parcelableArr;
    }
}
