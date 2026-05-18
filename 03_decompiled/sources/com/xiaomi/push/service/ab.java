package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.dw;
import com.xiaomi.push.hc;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class ab {
    public abstract long a(Context context, dw dwVar, Map<String, String> map);

    public abstract dw a(Context context, int i, String str, Map<String, String> map);

    public abstract void a(hc hcVar, Map<String, String> map, int i, Notification notification);

    public abstract void a(String str);

    /* renamed from: a, reason: collision with other method in class */
    public abstract boolean m754a(Context context, int i, String str, Map<String, String> map);

    public abstract boolean a(Map<String, String> map, int i, Notification notification);
}
