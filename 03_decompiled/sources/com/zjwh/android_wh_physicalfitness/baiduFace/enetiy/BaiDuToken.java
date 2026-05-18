package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BaiDuToken;", "", "refresh_token", "", "expires_in", "", "session_key", "access_token", "scope", "session_secret", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccess_token", "()Ljava/lang/String;", "getExpires_in", "()I", "getScope", "getSession_key", "getSession_secret", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BaiDuToken {

    @NotNull
    private final String access_token;
    private final int expires_in;

    @NotNull
    private final String refresh_token;

    @NotNull
    private final String scope;

    @NotNull
    private final String session_key;

    @NotNull
    private final String session_secret;

    public BaiDuToken(@NotNull String refresh_token, int i, @NotNull String session_key, @NotNull String access_token, @NotNull String scope, @NotNull String session_secret) {
        Intrinsics.checkNotNullParameter(refresh_token, "refresh_token");
        Intrinsics.checkNotNullParameter(session_key, "session_key");
        Intrinsics.checkNotNullParameter(access_token, "access_token");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(session_secret, "session_secret");
        this.refresh_token = refresh_token;
        this.expires_in = i;
        this.session_key = session_key;
        this.access_token = access_token;
        this.scope = scope;
        this.session_secret = session_secret;
    }

    /* renamed from: component1, reason: from getter */
    private final String getRefresh_token() {
        return this.refresh_token;
    }

    public static /* synthetic */ BaiDuToken copy$default(BaiDuToken baiDuToken, String str, int i, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = baiDuToken.refresh_token;
        }
        if ((i2 & 2) != 0) {
            i = baiDuToken.expires_in;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = baiDuToken.session_key;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = baiDuToken.access_token;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = baiDuToken.scope;
        }
        String str8 = str4;
        if ((i2 & 32) != 0) {
            str5 = baiDuToken.session_secret;
        }
        return baiDuToken.copy(str, i3, str6, str7, str8, str5);
    }

    /* renamed from: component2, reason: from getter */
    public final int getExpires_in() {
        return this.expires_in;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSession_key() {
        return this.session_key;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAccess_token() {
        return this.access_token;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getSession_secret() {
        return this.session_secret;
    }

    @NotNull
    public final BaiDuToken copy(@NotNull String refresh_token, int expires_in, @NotNull String session_key, @NotNull String access_token, @NotNull String scope, @NotNull String session_secret) {
        Intrinsics.checkNotNullParameter(refresh_token, "refresh_token");
        Intrinsics.checkNotNullParameter(session_key, "session_key");
        Intrinsics.checkNotNullParameter(access_token, "access_token");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(session_secret, "session_secret");
        return new BaiDuToken(refresh_token, expires_in, session_key, access_token, scope, session_secret);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaiDuToken)) {
            return false;
        }
        BaiDuToken baiDuToken = (BaiDuToken) other;
        return Intrinsics.areEqual(this.refresh_token, baiDuToken.refresh_token) && this.expires_in == baiDuToken.expires_in && Intrinsics.areEqual(this.session_key, baiDuToken.session_key) && Intrinsics.areEqual(this.access_token, baiDuToken.access_token) && Intrinsics.areEqual(this.scope, baiDuToken.scope) && Intrinsics.areEqual(this.session_secret, baiDuToken.session_secret);
    }

    @NotNull
    public final String getAccess_token() {
        return this.access_token;
    }

    public final int getExpires_in() {
        return this.expires_in;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    public final String getSession_key() {
        return this.session_key;
    }

    @NotNull
    public final String getSession_secret() {
        return this.session_secret;
    }

    public int hashCode() {
        return (((((((((this.refresh_token.hashCode() * 31) + Integer.hashCode(this.expires_in)) * 31) + this.session_key.hashCode()) * 31) + this.access_token.hashCode()) * 31) + this.scope.hashCode()) * 31) + this.session_secret.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaiDuToken(refresh_token=" + this.refresh_token + ", expires_in=" + this.expires_in + ", session_key=" + this.session_key + ", access_token=" + this.access_token + ", scope=" + this.scope + ", session_secret=" + this.session_secret + ")";
    }
}
