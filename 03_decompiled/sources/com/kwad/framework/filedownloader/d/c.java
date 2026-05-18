package com.kwad.framework.filedownloader.d;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.kwad.framework.filedownloader.f.f;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.kwad.framework.filedownloader.d.c.1
        private static c[] cM(int i) {
            return new c[i];
        }

        private static c e(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ c createFromParcel(Parcel parcel) {
            return e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ c[] newArray(int i) {
            return cM(i);
        }
    };
    private boolean aBS;
    private boolean aCf;
    private final AtomicInteger aCg;
    private final AtomicLong aCh;
    private long aCi;
    private String aCj;
    private String aCk;
    private int aCl;
    private String aoI;
    private String filename;
    private int id;
    private String url;

    public c() {
        this.aCh = new AtomicLong();
        this.aCg = new AtomicInteger();
    }

    private String CY() {
        return this.aCj;
    }

    public final boolean AA() {
        return this.aCf;
    }

    public final byte AG() {
        return (byte) this.aCg.get();
    }

    public final boolean AM() {
        return this.aBS;
    }

    public final ContentValues CU() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(getId()));
        contentValues.put("url", getUrl());
        contentValues.put("path", getPath());
        contentValues.put("status", Byte.valueOf(AG()));
        contentValues.put(FileDownloadModel.SOFAR, Long.valueOf(CW()));
        contentValues.put(FileDownloadModel.TOTAL, Long.valueOf(getTotal()));
        contentValues.put(FileDownloadModel.ERR_MSG, CY());
        contentValues.put(FileDownloadModel.ETAG, CX());
        contentValues.put(FileDownloadModel.CONNECTION_COUNT, Integer.valueOf(CZ()));
        contentValues.put(FileDownloadModel.PATH_AS_DIRECTORY, Boolean.valueOf(AA()));
        if (AA() && getFilename() != null) {
            contentValues.put("filename", getFilename());
        }
        return contentValues;
    }

    public final long CW() {
        return this.aCh.get();
    }

    public final String CX() {
        return this.aCk;
    }

    public final int CZ() {
        return this.aCl;
    }

    public final String Co() {
        if (getTargetFilePath() == null) {
            return null;
        }
        return f.ck(getTargetFilePath());
    }

    public final void Da() {
        this.aCl = 1;
    }

    public final void ac(long j) {
        this.aCh.set(j);
    }

    public final void ad(long j) {
        this.aCh.addAndGet(j);
    }

    public final void ae(long j) {
        this.aBS = j > 2147483647L;
        this.aCi = j;
    }

    public final void cL(int i) {
        this.aCl = i;
    }

    public final void ce(String str) {
        this.aCk = str;
    }

    public final void cf(String str) {
        this.aCj = str;
    }

    public final void cg(String str) {
        this.filename = str;
    }

    public final void d(String str, boolean z) {
        this.aoI = str;
        this.aCf = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPath() {
        return this.aoI;
    }

    public final String getTargetFilePath() {
        return f.a(getPath(), AA(), getFilename());
    }

    public final long getTotal() {
        return this.aCi;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isChunked() {
        return this.aCi == -1;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final String toString() {
        return f.c("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.id), this.url, this.aoI, Integer.valueOf(this.aCg.get()), this.aCh, Long.valueOf(this.aCi), this.aCk, super.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.url);
        parcel.writeString(this.aoI);
        parcel.writeByte(this.aCf ? (byte) 1 : (byte) 0);
        parcel.writeString(this.filename);
        parcel.writeByte((byte) this.aCg.get());
        parcel.writeLong(this.aCh.get());
        parcel.writeLong(this.aCi);
        parcel.writeString(this.aCj);
        parcel.writeString(this.aCk);
        parcel.writeInt(this.aCl);
        parcel.writeByte(this.aBS ? (byte) 1 : (byte) 0);
    }

    public final void d(byte b) {
        this.aCg.set(b);
    }

    public c(Parcel parcel) {
        this.id = parcel.readInt();
        this.url = parcel.readString();
        this.aoI = parcel.readString();
        this.aCf = parcel.readByte() != 0;
        this.filename = parcel.readString();
        this.aCg = new AtomicInteger(parcel.readByte());
        this.aCh = new AtomicLong(parcel.readLong());
        this.aCi = parcel.readLong();
        this.aCj = parcel.readString();
        this.aCk = parcel.readString();
        this.aCl = parcel.readInt();
        this.aBS = parcel.readByte() != 0;
    }
}
