package com.kwad.framework.filedownloader.message;

import android.os.Parcel;
import com.kwad.framework.filedownloader.message.MessageSnapshot;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class h extends MessageSnapshot {

    public static class a extends b implements com.kwad.framework.filedownloader.message.b {
        public a(int i, boolean z, int i2) {
            super(i, true, i2);
        }
    }

    public static class e extends f {
        public e(int i, int i2, int i3) {
            super(i, i2, i3);
        }

        @Override // com.kwad.framework.filedownloader.message.h.f, com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) -2;
        }
    }

    public static class f extends h {
        private final int aCc;
        private final int aCd;

        public f(f fVar) {
            this(fVar.getId(), fVar.CJ(), fVar.CK());
        }

        public byte AG() {
            return (byte) 1;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int CJ() {
            return this.aCd;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int CK() {
            return this.aCc;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCd);
            parcel.writeInt(this.aCc);
        }

        public f(int i, int i2, int i3) {
            super(i);
            this.aCd = i2;
            this.aCc = i3;
        }

        public f(Parcel parcel) {
            super(parcel);
            this.aCd = parcel.readInt();
            this.aCc = parcel.readInt();
        }
    }

    public static class i extends j implements com.kwad.framework.filedownloader.message.b {
        public i(int i, int i2, int i3) {
            super(i, i2, i3);
        }
    }

    public static class j extends f implements MessageSnapshot.a {
        public j(int i, int i2, int i3) {
            super(i, i2, i3);
        }

        @Override // com.kwad.framework.filedownloader.message.h.f, com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) -4;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot.a
        public final MessageSnapshot CP() {
            return new f(this);
        }

        public j(Parcel parcel) {
            super(parcel);
        }
    }

    public h(int i2) {
        super(i2);
        this.aBS = false;
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    public final long CL() {
        return CK();
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    public final long CN() {
        return CJ();
    }

    public static class g extends h {
        private final int aCd;

        public g(int i, int i2) {
            super(i);
            this.aCd = i2;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) 3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int CJ() {
            return this.aCd;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCd);
        }

        public g(Parcel parcel) {
            super(parcel);
            this.aCd = parcel.readInt();
        }
    }

    /* renamed from: com.kwad.framework.filedownloader.message.h$h, reason: collision with other inner class name */
    public static class C0767h extends d {
        private final int aBx;

        public C0767h(int i, int i2, Throwable th, int i3) {
            super(i, i2, th);
            this.aBx = i3;
        }

        @Override // com.kwad.framework.filedownloader.message.h.d, com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) 5;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int AK() {
            return this.aBx;
        }

        @Override // com.kwad.framework.filedownloader.message.h.d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.h.d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aBx);
        }

        public C0767h(Parcel parcel) {
            super(parcel);
            this.aBx = parcel.readInt();
        }
    }

    public static class b extends h {
        private final boolean aBO;
        private final int aCc;

        public b(int i, boolean z, int i2) {
            super(i);
            this.aBO = z;
            this.aCc = i2;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) -3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int CK() {
            return this.aCc;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final boolean CM() {
            return this.aBO;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.aBO ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.aCc);
        }

        public b(Parcel parcel) {
            super(parcel);
            this.aBO = parcel.readByte() != 0;
            this.aCc = parcel.readInt();
        }
    }

    public static class d extends h {
        private final Throwable aBR;
        private final int aCd;

        public d(int i, int i2, Throwable th) {
            super(i);
            this.aCd = i2;
            this.aBR = th;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public byte AG() {
            return (byte) -1;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int CJ() {
            return this.aCd;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final Throwable CO() {
            return this.aBR;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCd);
            parcel.writeSerializable(this.aBR);
        }

        public d(Parcel parcel) {
            super(parcel);
            this.aCd = parcel.readInt();
            this.aBR = (Throwable) parcel.readSerializable();
        }
    }

    public h(Parcel parcel) {
        super(parcel);
    }

    public static class c extends h {
        private final String aAm;
        private final boolean aBP;
        private final int aCc;
        private final String fileName;

        public c(int i, boolean z, int i2, String str, String str2) {
            super(i);
            this.aBP = z;
            this.aCc = i2;
            this.aAm = str;
            this.fileName = str2;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) 2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final boolean CB() {
            return this.aBP;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int CK() {
            return this.aCc;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final String getEtag() {
            return this.aAm;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final String getFileName() {
            return this.fileName;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.aBP ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.aCc);
            parcel.writeString(this.aAm);
            parcel.writeString(this.fileName);
        }

        public c(Parcel parcel) {
            super(parcel);
            this.aBP = parcel.readByte() != 0;
            this.aCc = parcel.readInt();
            this.aAm = parcel.readString();
            this.fileName = parcel.readString();
        }
    }
}
