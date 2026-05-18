package com.alipay.security.mobile.module.d;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private File f2435a;
    private com.alipay.security.mobile.module.http.v2.a b;

    public b(String str, com.alipay.security.mobile.module.http.v2.a aVar) {
        this.f2435a = null;
        this.b = null;
        this.f2435a = new File(str);
        this.b = aVar;
    }

    private static String a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        try {
            File file = this.f2435a;
            if (file == null) {
                return;
            }
            if (file.exists() && this.f2435a.isDirectory() && this.f2435a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f2435a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() < 2) {
                        return;
                    }
                    str2 = (String) arrayList.get(arrayList.size() - 2);
                    size--;
                }
                if (!this.b.a(a(com.alipay.security.mobile.module.a.b.a(this.f2435a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f2435a, (String) arrayList.get(i)).delete();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a() {
        new Thread(new c(this)).start();
    }
}
