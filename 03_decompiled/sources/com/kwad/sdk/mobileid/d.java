package com.kwad.sdk.mobileid;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private String bhW;
    private String errorReason;
    private boolean success;

    public d(boolean z, String str) {
        this.success = z;
        this.errorReason = str;
    }

    public final String Sc() {
        return this.errorReason;
    }

    public final String Sd() {
        return this.bhW;
    }

    public final void gZ(String str) {
        this.bhW = str;
    }

    public final boolean isSuccess() {
        return this.success;
    }

    public final String toString() {
        return "UaidErrorReason{success=" + this.success + ", errorReason='" + this.errorReason + "', extraErrorMsg='" + this.bhW + "'}";
    }
}
