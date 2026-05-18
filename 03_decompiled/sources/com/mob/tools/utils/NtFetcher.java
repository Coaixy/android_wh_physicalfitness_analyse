package com.mob.tools.utils;

import android.content.Context;
import com.mob.tools.proguard.PublicMemberKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NtFetcher implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private static NtFetcher f7079a;
    private final Context b;

    public NtFetcher(Context context) {
        this.b = context;
    }

    public static NtFetcher getInstance(Context context) {
        if (f7079a == null) {
            synchronized (NtFetcher.class) {
                try {
                    if (f7079a == null) {
                        f7079a = new NtFetcher(context);
                    }
                } finally {
                }
            }
        }
        return f7079a;
    }

    public int getDtNtType() {
        return cn.fly.tools.utils.NtFetcher.getInstance(this.b).getDtNtType();
    }

    public String getNetworkTypeDesensitized() {
        return cn.fly.tools.utils.NtFetcher.getInstance(this.b).getNetworkTypeDesensitized();
    }

    public String getNtType() {
        return cn.fly.tools.utils.NtFetcher.getInstance(this.b).getNtType(false);
    }

    public void recycle() {
        cn.fly.tools.utils.NtFetcher.getInstance(this.b).recycle();
    }
}
