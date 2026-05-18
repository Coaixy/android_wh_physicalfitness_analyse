package com.opos.exoplayer.core.metadata;

import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f7853a = new a();

    public static class a implements c {
        @Override // com.opos.exoplayer.core.metadata.c
        public boolean a(Format format) {
            String str = format.f;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str);
        }

        @Override // com.opos.exoplayer.core.metadata.c
        public com.opos.exoplayer.core.metadata.a b(Format format) {
            String str = format.f;
            str.hashCode();
            switch (str) {
                case "application/id3":
                    return new com.opos.exoplayer.core.metadata.id3.a();
                case "application/x-emsg":
                    return new com.opos.exoplayer.core.metadata.emsg.a();
                case "application/x-scte35":
                    return new com.opos.exoplayer.core.metadata.scte35.a();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    }

    boolean a(Format format);

    com.opos.exoplayer.core.metadata.a b(Format format);
}
