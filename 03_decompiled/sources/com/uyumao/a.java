package com.uyumao;

import android.content.Context;
import com.uyumao.j;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f11575a;

    public a(Context context) {
        this.f11575a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Context context = this.f11575a;
            if (j.f11588a == null && context != null) {
                j.f11588a = context.getApplicationContext();
            }
            c.a(this.f11575a, c.a(this.f11575a, j.a.f11589a.a(), (JSONArray) null), false);
        } catch (Throwable unused) {
        }
    }
}
