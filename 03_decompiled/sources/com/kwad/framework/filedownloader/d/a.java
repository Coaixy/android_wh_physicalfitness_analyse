package com.kwad.framework.filedownloader.d;

import android.content.ContentValues;
import com.kwad.framework.filedownloader.f.f;
import com.yfanads.android.adx.thirdpart.filedownload.model.ConnectionModel;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private long aAr;
    private long aAs;
    private long aAt;
    private int id;
    private int index;

    public static long y(List<a> list) {
        long j = 0;
        for (a aVar : list) {
            j += aVar.CS() - aVar.getStartOffset();
        }
        return j;
    }

    public final long CS() {
        return this.aAs;
    }

    public final long CT() {
        return this.aAt;
    }

    public final ContentValues CU() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.id));
        contentValues.put(ConnectionModel.INDEX, Integer.valueOf(this.index));
        contentValues.put(ConnectionModel.START_OFFSET, Long.valueOf(this.aAr));
        contentValues.put(ConnectionModel.CURRENT_OFFSET, Long.valueOf(this.aAs));
        contentValues.put(ConnectionModel.END_OFFSET, Long.valueOf(this.aAt));
        return contentValues;
    }

    public final void aa(long j) {
        this.aAs = j;
    }

    public final void ab(long j) {
        this.aAt = j;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final long getStartOffset() {
        return this.aAr;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setStartOffset(long j) {
        this.aAr = j;
    }

    public final String toString() {
        return f.c("id[%d] index[%d] range[%d, %d) current offset(%d)", Integer.valueOf(this.id), Integer.valueOf(this.index), Long.valueOf(this.aAr), Long.valueOf(this.aAt), Long.valueOf(this.aAs));
    }
}
