package com.kwad.sdk.core.network;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public int aSi = -1;
    public Exception aSj;
    public String aSk;
    public int code;

    public final boolean LZ() {
        return this.code == 200;
    }

    @NonNull
    public final String toString() {
        return "BaseResponse{code=" + this.code + ", rawCode=" + this.aSi + ", rawException=" + this.aSj + ", body='" + this.aSk + "'}";
    }
}
