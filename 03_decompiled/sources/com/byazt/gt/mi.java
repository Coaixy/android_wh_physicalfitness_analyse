package com.byazt.gt;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.byazt.eox.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public SQLiteStatement dm;
    public SQLiteStatement eb;
    public final String ix;
    public final String[] k;
    public final String[] l;
    public SQLiteStatement mi;
    public SQLiteStatement re;
    public final SQLiteDatabase st;

    public mi(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String[] strArr2) {
        this.st = sQLiteDatabase;
        this.ix = str;
        this.l = strArr;
        this.k = strArr2;
    }

    public SQLiteStatement ix() {
        if (this.mi == null) {
            SQLiteStatement compileStatement = this.st.compileStatement(lg.st(this.ix, this.k));
            synchronized (this) {
                try {
                    if (this.mi == null) {
                        this.mi = compileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.mi != compileStatement) {
                compileStatement.close();
            }
        }
        return this.mi;
    }

    public SQLiteStatement k() {
        if (this.dm == null) {
            SQLiteStatement compileStatement = this.st.compileStatement(lg.ix(this.ix, this.l, this.k));
            synchronized (this) {
                try {
                    if (this.dm == null) {
                        this.dm = compileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.dm != compileStatement) {
                compileStatement.close();
            }
        }
        return this.dm;
    }

    public SQLiteStatement l() {
        if (this.re == null) {
            SQLiteStatement compileStatement = this.st.compileStatement(lg.st(this.ix, this.l, this.k));
            synchronized (this) {
                try {
                    if (this.re == null) {
                        this.re = compileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.re != compileStatement) {
                compileStatement.close();
            }
        }
        return this.re;
    }

    public SQLiteStatement st() {
        if (this.eb == null) {
            SQLiteStatement compileStatement = this.st.compileStatement(lg.st("INSERT INTO ", this.ix, this.l));
            synchronized (this) {
                try {
                    if (this.eb == null) {
                        this.eb = compileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.eb != compileStatement) {
                compileStatement.close();
            }
        }
        return this.eb;
    }
}
