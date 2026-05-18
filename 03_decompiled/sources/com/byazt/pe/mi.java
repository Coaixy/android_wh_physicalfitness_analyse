package com.byazt.pe;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 1541, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static final Object l = new Object();
    public Context ix;
    public st st;

    @com.byazt.od.st(st = {0, 1, 1541, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public class st {
        public SQLiteDatabase ix = null;

        public st() {
        }

        private void ix() {
            try {
                synchronized (mi.l) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.ix;
                        if (sQLiteDatabase != null) {
                            if (!sQLiteDatabase.isOpen()) {
                            }
                        }
                        SQLiteDatabase writableDatabase = new dm(mi.this.getContext(), "tt_mediation_open_sdk.db", 4).getWritableDatabase();
                        this.ix = writableDatabase;
                        writableDatabase.setLockingEnabled(false);
                    } finally {
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
                l();
            }
        }

        private boolean l() {
            SQLiteDatabase sQLiteDatabase = this.ix;
            return sQLiteDatabase != null && sQLiteDatabase.isOpen() && sQLiteDatabase.inTransaction();
        }

        public SQLiteDatabase st() {
            ix();
            return this.ix;
        }
    }

    public mi(Context context) {
        try {
            this.ix = context == null ? com.byazt.cm.ix.getContext() : context.getApplicationContext();
            if (this.st == null) {
                this.st = new st();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        Context context = this.ix;
        return context == null ? com.byazt.cm.ix.getContext() : context;
    }

    public st st() {
        return this.st;
    }
}
