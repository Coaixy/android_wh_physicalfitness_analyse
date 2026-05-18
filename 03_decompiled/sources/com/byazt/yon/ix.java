package com.byazt.yon;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import com.yfanads.android.adx.thirdpart.filedownload.model.ConnectionModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 144, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Parcelable {
    public static final Parcelable.Creator<ix> CREATOR = new Parcelable.Creator<ix>() { // from class: com.byazt.yon.ix.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public ix createFromParcel(Parcel parcel) {
            return new ix(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public ix[] newArray(int i) {
            return new ix[i];
        }
    };
    public static final String st = "ix";
    public AtomicBoolean ax;
    public AtomicInteger dm;
    public long eb;
    public com.byazt.zrc.ix ek;
    public int ix;
    public AtomicLong k;
    public long l;
    public long lg;
    public List<ix> m;
    public int mi;
    public long re;
    public int sl;
    public boolean t;
    public ix v;

    @com.byazt.od.st(st = {0, 1, 144, 29})
    public static class st {
        public ix dm;
        public long eb;
        public long ix;
        public long k;
        public long l;
        public long mi;
        public int re;
        public int st;

        public st(int i) {
            this.st = i;
        }

        public st eb(long j) {
            this.mi = j;
            return this;
        }

        public st ix(long j) {
            this.l = j;
            return this;
        }

        public st k(long j) {
            this.eb = j;
            return this;
        }

        public st l(long j) {
            this.k = j;
            return this;
        }

        public st st(long j) {
            this.ix = j;
            return this;
        }

        public st st(int i) {
            this.re = i;
            return this;
        }

        public st st(ix ixVar) {
            this.dm = ixVar;
            return this;
        }

        public ix st() {
            return new ix(this);
        }
    }

    public long ax() {
        if (!k() || !re()) {
            return t();
        }
        long j = 0;
        for (int i = 0; i < this.m.size(); i++) {
            ix ixVar = this.m.get(i);
            if (ixVar != null) {
                if (!ixVar.lg()) {
                    return ixVar.t();
                }
                if (j < ixVar.t()) {
                    j = ixVar.t();
                }
            }
        }
        return j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean dm() {
        ix ixVar = this.v;
        if (ixVar == null) {
            return true;
        }
        if (!ixVar.re()) {
            return false;
        }
        for (int i = 0; i < this.v.mi().size(); i++) {
            ix ixVar2 = this.v.mi().get(i);
            if (ixVar2 != null) {
                int indexOf = this.v.mi().indexOf(this);
                if (indexOf > i && !ixVar2.lg()) {
                    return false;
                }
                if (indexOf == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public long e() {
        return this.eb;
    }

    public ix eb() {
        ix ixVar = !k() ? this.v : this;
        if (ixVar == null || !ixVar.re()) {
            return null;
        }
        return ixVar.mi().get(0);
    }

    public long ek() {
        long ax = ax() - this.l;
        if (re()) {
            ax = 0;
            for (int i = 0; i < this.m.size(); i++) {
                ix ixVar = this.m.get(i);
                if (ixVar != null) {
                    ax += ixVar.ax() - ixVar.sl();
                }
            }
        }
        return ax;
    }

    public void f() {
        this.lg = ax();
    }

    public int ix() {
        AtomicInteger atomicInteger = this.dm;
        if (atomicInteger == null) {
            return -1;
        }
        return atomicInteger.get();
    }

    public long iy() {
        return this.re;
    }

    public boolean k() {
        return ix() == -1;
    }

    public boolean l() {
        AtomicBoolean atomicBoolean = this.ax;
        if (atomicBoolean == null) {
            return false;
        }
        return atomicBoolean.get();
    }

    public boolean lg() {
        long j = this.l;
        if (k()) {
            long j2 = this.lg;
            if (j2 > this.l) {
                j = j2;
            }
        }
        return ax() - j >= this.re;
    }

    public long m() {
        ix ixVar = this.v;
        if (ixVar != null && ixVar.mi() != null) {
            int indexOf = this.v.mi().indexOf(this);
            boolean z = false;
            for (int i = 0; i < this.v.mi().size(); i++) {
                ix ixVar2 = this.v.mi().get(i);
                if (ixVar2 != null) {
                    if (z) {
                        return ixVar2.ax();
                    }
                    if (indexOf == i) {
                        z = true;
                    }
                }
            }
        }
        return -1L;
    }

    public List<ix> mi() {
        return this.m;
    }

    public int q() {
        return this.mi;
    }

    public boolean re() {
        List<ix> list = this.m;
        return list != null && list.size() > 0;
    }

    public long sl() {
        return this.l;
    }

    public ContentValues st() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(this.ix));
        contentValues.put("chunkIndex", Integer.valueOf(this.mi));
        contentValues.put(ConnectionModel.START_OFFSET, Long.valueOf(this.l));
        contentValues.put("curOffset", Long.valueOf(ax()));
        contentValues.put(ConnectionModel.END_OFFSET, Long.valueOf(this.eb));
        contentValues.put("chunkContentLen", Long.valueOf(this.re));
        contentValues.put("hostChunkIndex", Integer.valueOf(ix()));
        return contentValues;
    }

    public long t() {
        AtomicLong atomicLong = this.k;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public int v() {
        return this.ix;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ix);
        parcel.writeLong(this.l);
        AtomicLong atomicLong = this.k;
        parcel.writeLong(atomicLong != null ? atomicLong.get() : 0L);
        parcel.writeLong(this.eb);
        parcel.writeLong(this.re);
        parcel.writeInt(this.mi);
        AtomicInteger atomicInteger = this.dm;
        parcel.writeInt(atomicInteger != null ? atomicInteger.get() : -1);
    }

    private ix(st stVar) {
        if (stVar == null) {
            return;
        }
        this.ix = stVar.st;
        this.l = stVar.ix;
        this.k = new AtomicLong(stVar.l);
        this.eb = stVar.k;
        this.re = stVar.eb;
        this.mi = stVar.re;
        this.lg = stVar.mi;
        this.dm = new AtomicInteger(-1);
        st(stVar.dm);
        this.ax = new AtomicBoolean(false);
    }

    public void ix(boolean z) {
        this.t = z;
    }

    public void l(int i) {
        this.mi = i;
    }

    public void ix(int i) {
        this.ix = i;
    }

    public long l(boolean z) {
        long ax = ax();
        long j = this.re;
        long j2 = this.lg;
        long j3 = j - (ax - j2);
        if (!z && ax == j2) {
            j3 = j - (ax - this.l);
        }
        com.byazt.vej.st.ix("DownloadChunk", "contentLength:" + this.re + " curOffset:" + ax() + " oldOffset:" + this.lg + " retainLen:" + j3);
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    public void ix(long j) {
        AtomicLong atomicLong = this.k;
        if (atomicLong != null) {
            atomicLong.set(j);
        } else {
            this.k = new AtomicLong(j);
        }
    }

    public void st(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        this.sl = 0;
        sQLiteStatement.clearBindings();
        int i = this.sl + 1;
        this.sl = i;
        sQLiteStatement.bindLong(i, this.ix);
        int i2 = this.sl + 1;
        this.sl = i2;
        sQLiteStatement.bindLong(i2, this.mi);
        int i3 = this.sl + 1;
        this.sl = i3;
        sQLiteStatement.bindLong(i3, this.l);
        int i4 = this.sl + 1;
        this.sl = i4;
        sQLiteStatement.bindLong(i4, ax());
        int i5 = this.sl + 1;
        this.sl = i5;
        sQLiteStatement.bindLong(i5, this.eb);
        int i6 = this.sl + 1;
        this.sl = i6;
        sQLiteStatement.bindLong(i6, this.re);
        int i7 = this.sl + 1;
        this.sl = i7;
        sQLiteStatement.bindLong(i7, ix());
    }

    public ix(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        this.ix = cursor.getInt(cursor.getColumnIndex("_id"));
        this.mi = cursor.getInt(cursor.getColumnIndex("chunkIndex"));
        this.l = cursor.getLong(cursor.getColumnIndex(ConnectionModel.START_OFFSET));
        int columnIndex = cursor.getColumnIndex("curOffset");
        if (columnIndex != -1) {
            this.k = new AtomicLong(cursor.getLong(columnIndex));
        } else {
            this.k = new AtomicLong(0L);
        }
        this.eb = cursor.getLong(cursor.getColumnIndex(ConnectionModel.END_OFFSET));
        int columnIndex2 = cursor.getColumnIndex("hostChunkIndex");
        if (columnIndex2 != -1) {
            this.dm = new AtomicInteger(cursor.getInt(columnIndex2));
        } else {
            this.dm = new AtomicInteger(-1);
        }
        int columnIndex3 = cursor.getColumnIndex("chunkContentLen");
        if (columnIndex3 != -1) {
            this.re = cursor.getLong(columnIndex3);
        }
        this.ax = new AtomicBoolean(false);
    }

    public void st(int i) {
        AtomicInteger atomicInteger = this.dm;
        if (atomicInteger == null) {
            this.dm = new AtomicInteger(i);
        } else {
            atomicInteger.set(i);
        }
    }

    public void st(com.byazt.zrc.ix ixVar) {
        this.ek = ixVar;
        f();
    }

    public void st(boolean z) {
        AtomicBoolean atomicBoolean = this.ax;
        if (atomicBoolean == null) {
            this.ax = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
        this.ek = null;
    }

    public ix(Parcel parcel) {
        this.ix = parcel.readInt();
        this.l = parcel.readLong();
        this.k = new AtomicLong(parcel.readLong());
        this.eb = parcel.readLong();
        this.re = parcel.readLong();
        this.mi = parcel.readInt();
        this.dm = new AtomicInteger(parcel.readInt());
    }

    public void st(ix ixVar) {
        this.v = ixVar;
        if (ixVar != null) {
            st(ixVar.q());
        }
    }

    public void st(List<ix> list) {
        this.m = list;
    }

    public void st(long j) {
        this.re = j;
    }

    public List<ix> st(int i, long j) {
        ix ixVar;
        long e;
        long j2;
        long j3;
        long j4;
        ix ixVar2 = this;
        int i2 = i;
        if (!k() || re()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long t = t();
        long l = ixVar2.l(true);
        long j5 = l / i2;
        com.byazt.vej.st.ix(st, "retainLen:" + l + " divideChunkForReuse chunkSize:" + j5 + " current host downloadChunk index:" + ixVar2.mi);
        int i3 = 0;
        while (i3 < i2) {
            if (i3 == 0) {
                j2 = sl();
            } else {
                int i4 = i2 - 1;
                if (i3 == i4) {
                    long e2 = e();
                    j3 = e2;
                    j4 = e2 > t ? (e2 - t) + 1 : l - (i4 * j5);
                    j2 = t;
                    long j6 = l;
                    long j7 = j4;
                    ix st2 = new st(ixVar2.ix).st((-i3) - 1).st(j2).ix(t).eb(t).l(j3).k(j7).st(ixVar2).st();
                    com.byazt.vej.st.ix(st, "divide sub chunk : " + i3 + " startOffset:" + j2 + " curOffset:" + t + " endOffset:" + j3 + " contentLen:" + j7);
                    arrayList.add(st2);
                    t += j5;
                    i3++;
                    ixVar2 = this;
                    i2 = i;
                    l = j6;
                } else {
                    j2 = t;
                }
            }
            j3 = (t + j5) - 1;
            j4 = j5;
            long j62 = l;
            long j72 = j4;
            ix st22 = new st(ixVar2.ix).st((-i3) - 1).st(j2).ix(t).eb(t).l(j3).k(j72).st(ixVar2).st();
            com.byazt.vej.st.ix(st, "divide sub chunk : " + i3 + " startOffset:" + j2 + " curOffset:" + t + " endOffset:" + j3 + " contentLen:" + j72);
            arrayList.add(st22);
            t += j5;
            i3++;
            ixVar2 = this;
            i2 = i;
            l = j62;
        }
        long j8 = 0;
        for (int size = arrayList.size() - 1; size > 0; size--) {
            ix ixVar3 = arrayList.get(size);
            if (ixVar3 != null) {
                j8 += ixVar3.iy();
            }
        }
        com.byazt.vej.st.ix(st, "reuseChunkContentLen:".concat(String.valueOf(j8)));
        ix ixVar4 = arrayList.get(0);
        if (ixVar4 != null) {
            if (e() == 0) {
                e = j - sl();
            } else {
                e = (e() - sl()) + 1;
            }
            ixVar4.st(e - j8);
            ixVar = this;
            ixVar4.l(ixVar.mi);
            com.byazt.zrc.ix ixVar5 = ixVar.ek;
            if (ixVar5 != null) {
                ixVar5.st(ixVar4.e(), iy() - j8);
            }
        } else {
            ixVar = this;
        }
        ixVar.st(arrayList);
        return arrayList;
    }
}
