package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static List<a> f12386a = new CopyOnWriteArrayList();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f12387a;

        /* renamed from: a, reason: collision with other field name */
        public final long f1011a;

        /* renamed from: a, reason: collision with other field name */
        public final String f1012a;

        /* renamed from: a, reason: collision with other field name */
        public final Notification.Action[] f1013a;

        public a(String str, long j, int i, Notification.Action[] actionArr) {
            this.f1012a = str;
            this.f1011a = j;
            this.f12387a = i;
            this.f1013a = actionArr;
        }
    }

    private static void a() {
        for (int size = f12386a.size() - 1; size >= 0; size--) {
            a aVar = f12386a.get(size);
            if (SystemClock.elapsedRealtime() - aVar.f1011a > 5000) {
                f12386a.remove(aVar);
            }
        }
        if (f12386a.size() > 10) {
            f12386a.remove(0);
        }
    }

    public static void a(Context context, StatusBarNotification statusBarNotification, int i) {
        if (!com.xiaomi.push.j.m708a(context) || i <= 0 || statusBarNotification == null) {
            return;
        }
        a(new a(statusBarNotification.getKey(), SystemClock.elapsedRealtime(), i, ag.m774a(statusBarNotification.getNotification())));
    }

    private static void a(a aVar) {
        f12386a.add(aVar);
        a();
    }
}
