package com.kwad.framework.filedownloader.message;

import android.os.Parcel;
import com.kwad.framework.filedownloader.message.MessageSnapshot;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d extends MessageSnapshot {

    public static class a extends b implements com.kwad.framework.filedownloader.message.b {
        public a(int i, boolean z, long j) {
            super(i, true, j);
        }
    }

    public static class e extends f {
        public e(int i, long j, long j2) {
            super(i, j, j2);
        }

        @Override // com.kwad.framework.filedownloader.message.d.f, com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) -2;
        }
    }

    public static class f extends d {
        private final long aBQ;
        private final long totalBytes;

        public f(f fVar) {
            this(fVar.getId(), fVar.CN(), fVar.CL());
        }

        public byte AG() {
            return (byte) 1;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final long CL() {
            return this.totalBytes;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final long CN() {
            return this.aBQ;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.aBQ);
            parcel.writeLong(this.totalBytes);
        }

        public f(int i, long j, long j2) {
            super(i);
            this.aBQ = j;
            this.totalBytes = j2;
        }

        public f(Parcel parcel) {
            super(parcel);
            this.aBQ = parcel.readLong();
            this.totalBytes = parcel.readLong();
        }
    }

    public static class i extends j implements com.kwad.framework.filedownloader.message.b {
        public i(int i, long j, long j2) {
            super(i, j, j2);
        }
    }

    public static class j extends f implements MessageSnapshot.a {
        public j(int i, long j, long j2) {
            super(i, j, j2);
        }

        @Override // com.kwad.framework.filedownloader.message.d.f, com.kwad.framework.filedownloader.message.c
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

    public d(int i2) {
        super(i2);
        this.aBS = true;
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    public final int CJ() {
        if (CN() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) CN();
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    public final int CK() {
        if (CL() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) CL();
    }

    public static class g extends d {
        private final long aBQ;

        public g(int i, long j) {
            super(i);
            this.aBQ = j;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) 3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final long CN() {
            return this.aBQ;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.aBQ);
        }

        public g(Parcel parcel) {
            super(parcel);
            this.aBQ = parcel.readLong();
        }
    }

    public static class h extends C0766d {
        private final int aBx;

        public h(int i, long j, Throwable th, int i2) {
            super(i, j, th);
            this.aBx = i2;
        }

        @Override // com.kwad.framework.filedownloader.message.d.C0766d, com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) 5;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final int AK() {
            return this.aBx;
        }

        @Override // com.kwad.framework.filedownloader.message.d.C0766d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kwad.framework.filedownloader.message.d.C0766d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aBx);
        }

        public h(Parcel parcel) {
            super(parcel);
            this.aBx = parcel.readInt();
        }
    }

    public static class b extends d {
        private final boolean aBO;
        private final long totalBytes;

        public b(int i, boolean z, long j) {
            super(i);
            this.aBO = z;
            this.totalBytes = j;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) -3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final long CL() {
            return this.totalBytes;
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
            parcel.writeLong(this.totalBytes);
        }

        public b(Parcel parcel) {
            super(parcel);
            this.aBO = parcel.readByte() != 0;
            this.totalBytes = parcel.readLong();
        }
    }

    /* renamed from: com.kwad.framework.filedownloader.message.d$d, reason: collision with other inner class name */
    public static class C0766d extends d {
        private final long aBQ;
        private final Throwable aBR;

        public C0766d(int i, long j, Throwable th) {
            super(i);
            this.aBQ = j;
            this.aBR = th;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public byte AG() {
            return (byte) -1;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final long CN() {
            return this.aBQ;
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
            parcel.writeLong(this.aBQ);
            parcel.writeSerializable(this.aBR);
        }

        public C0766d(Parcel parcel) {
            super(parcel);
            this.aBQ = parcel.readLong();
            this.aBR = (Throwable) parcel.readSerializable();
        }
    }

    public d(Parcel parcel) {
        super(parcel);
    }

    public static class c extends d {
        private final String aAm;
        private final boolean aBP;
        private final String fileName;
        private final long totalBytes;

        public c(int i, boolean z, long j, String str, String str2) {
            super(i);
            this.aBP = z;
            this.totalBytes = j;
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
        public final long CL() {
            return this.totalBytes;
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
            parcel.writeLong(this.totalBytes);
            parcel.writeString(this.aAm);
            parcel.writeString(this.fileName);
        }

        public c(Parcel parcel) {
            super(parcel);
            this.aBP = parcel.readByte() != 0;
            this.totalBytes = parcel.readLong();
            this.aAm = parcel.readString();
            this.fileName = parcel.readString();
        }
    }
}
