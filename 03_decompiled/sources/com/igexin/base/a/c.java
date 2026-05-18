package com.igexin.base.a;

import android.os.SystemClock;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class c implements a {
    public String e;
    public String f;

    /* renamed from: a, reason: collision with root package name */
    final List<String> f5942a = new CopyOnWriteArrayList();
    public int b = 10;
    public long c = 30000;
    private final Pattern g = Pattern.compile("(.+)?[$][{](.+)?[}].+");
    private final AtomicBoolean h = new AtomicBoolean(true);
    long d = SystemClock.elapsedRealtime();

    public c() {
        b a2 = b.a();
        if (a2.f5941a.contains(this)) {
            return;
        }
        a2.f5941a.add(this);
    }

    public final String a(String str) {
        try {
            Matcher matcher = this.g.matcher(str);
            return matcher.find() ? str.replaceFirst("[$][{](.+)?[}]", new SimpleDateFormat(matcher.group(2)).format(new Date())) : str;
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    @Override // com.igexin.base.a.a
    public final void enableLog(boolean z) {
        this.h.set(z);
    }

    @Override // com.igexin.base.a.a
    public final boolean isEnabled() {
        return this.h.get();
    }

    @Override // com.igexin.base.a.a
    public final void log(String str) {
        if (isEnabled()) {
            this.f5942a.add(str);
        }
    }
}
