package com.mob;

import com.mob.tools.proguard.PublicMemberKeeper;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RHolder implements PublicMemberKeeper {
    private static volatile RHolder d;

    /* renamed from: a, reason: collision with root package name */
    protected int f7019a;
    protected int b;
    protected int c;

    public static RHolder getInstance() {
        if (d == null) {
            synchronized (RHolder.class) {
                try {
                    if (d == null) {
                        d = new RHolder();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public int getActivityThemeId() {
        return this.f7019a;
    }

    public int getDialogLayoutId() {
        return this.b;
    }

    public int getDialogThemeId() {
        return this.c;
    }

    public RHolder setActivityThemeId(int i) {
        this.f7019a = i;
        return d;
    }

    public RHolder setDialogLayoutId(int i) {
        this.b = i;
        return d;
    }

    public RHolder setDialogThemeId(int i) {
        this.c = i;
        return d;
    }
}
