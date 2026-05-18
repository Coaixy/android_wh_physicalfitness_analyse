package com.byazt.id;

@com.byazt.od.st(st = {0, 1, 116, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class lg implements Comparable<lg>, Runnable {
    public int mPriority;
    public String name;

    public lg(String str, int i) {
        this.mPriority = 0;
        this.mPriority = i == 0 ? 5 : i;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public void setPriority(int i) {
        this.mPriority = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(lg lgVar) {
        if (getPriority() < lgVar.getPriority()) {
            return 1;
        }
        return getPriority() >= lgVar.getPriority() ? -1 : 0;
    }

    public lg(String str) {
        this.mPriority = 5;
        this.name = str;
    }
}
