package com.kwad.sdk.ip.direct;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements Comparable<c> {
    private String ip;
    private boolean success;
    private int weight;
    private float bgr = -1.0f;
    private int bgx = 20;
    private int bgw = 3;
    private StringBuffer bgy = new StringBuffer();

    public c(String str) {
        this.ip = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        return (int) (this.bgr - cVar.bgr);
    }

    public final int Rp() {
        return this.bgw;
    }

    public final float Rq() {
        return this.bgr;
    }

    public final void ca(boolean z) {
        this.success = z;
    }

    public final void eR(int i) {
        this.weight = i;
    }

    public final String getIp() {
        return this.ip;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final boolean isSuccess() {
        return this.success;
    }

    public final void q(float f) {
        this.bgr = f;
    }

    public final String toString() {
        return "PingNetEntity{ip='" + this.ip + "', pingCount=" + this.bgw + ", pingWaitTime=" + this.bgx + ", pingTime='" + this.bgr + " ms', success=" + this.success + '}';
    }
}
