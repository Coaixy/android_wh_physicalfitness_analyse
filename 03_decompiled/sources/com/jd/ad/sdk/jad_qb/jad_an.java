package com.jd.ad.sdk.jad_qb;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.jd.ad.sdk.jad_qb.jad_na;
import java.io.InputStream;
import java.util.Collections;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an<Data> implements jad_na<Uri, Data> {
    public final AssetManager jad_an;
    public final InterfaceC0621jad_an<Data> jad_bo;

    /* renamed from: com.jd.ad.sdk.jad_qb.jad_an$jad_an, reason: collision with other inner class name */
    public interface InterfaceC0621jad_an<Data> {
        com.jd.ad.sdk.jad_kv.jad_dq<Data> jad_an(AssetManager assetManager, String str);
    }

    public static class jad_bo implements jad_ob<Uri, AssetFileDescriptor>, InterfaceC0621jad_an<AssetFileDescriptor> {
        public final AssetManager jad_an;

        public jad_bo(AssetManager assetManager) {
            this.jad_an = assetManager;
        }

        @Override // com.jd.ad.sdk.jad_qb.jad_an.InterfaceC0621jad_an
        public com.jd.ad.sdk.jad_kv.jad_dq<AssetFileDescriptor> jad_an(AssetManager assetManager, String str) {
            return new com.jd.ad.sdk.jad_kv.jad_hu(assetManager, str);
        }

        @Override // com.jd.ad.sdk.jad_qb.jad_ob
        @NonNull
        public jad_na<Uri, AssetFileDescriptor> jad_an(jad_re jad_reVar) {
            return new jad_an(this.jad_an, this);
        }
    }

    public static class jad_cp implements jad_ob<Uri, InputStream>, InterfaceC0621jad_an<InputStream> {
        public final AssetManager jad_an;

        public jad_cp(AssetManager assetManager) {
            this.jad_an = assetManager;
        }

        @Override // com.jd.ad.sdk.jad_qb.jad_an.InterfaceC0621jad_an
        public com.jd.ad.sdk.jad_kv.jad_dq<InputStream> jad_an(AssetManager assetManager, String str) {
            return new com.jd.ad.sdk.jad_kv.jad_na(assetManager, str);
        }

        @Override // com.jd.ad.sdk.jad_qb.jad_ob
        @NonNull
        public jad_na<Uri, InputStream> jad_an(jad_re jad_reVar) {
            return new jad_an(this.jad_an, this);
        }
    }

    public jad_an(AssetManager assetManager, InterfaceC0621jad_an<Data> interfaceC0621jad_an) {
        this.jad_an = assetManager;
        this.jad_bo = interfaceC0621jad_an;
    }

    @Override // com.jd.ad.sdk.jad_qb.jad_na
    public jad_na.jad_an jad_an(@NonNull Uri uri, int i, int i2, @NonNull com.jd.ad.sdk.jad_ju.jad_jw jad_jwVar) {
        Uri uri2 = uri;
        String substring = uri2.toString().substring(22);
        return new jad_na.jad_an(new com.jd.ad.sdk.jad_hq.jad_bo(uri2), Collections.emptyList(), this.jad_bo.jad_an(this.jad_an, substring));
    }

    @Override // com.jd.ad.sdk.jad_qb.jad_na
    public boolean jad_an(@NonNull Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }
}
