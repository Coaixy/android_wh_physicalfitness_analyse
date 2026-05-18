package com.byazt.nt;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

@com.byazt.od.st(st = {0, 1, 1028, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ContextWrapper {
    public File dm;
    public File eb;
    public File ix;
    public File k;
    public File l;
    public File mi;
    public File re;
    public final Object st;

    public st(Context context) {
        super(context);
        this.st = new Object();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String[] databaseList() {
        if (st() == null) {
            return super.databaseList();
        }
        String[] databaseList = super.databaseList();
        int length = databaseList.length;
        boolean[] zArr = new boolean[length];
        int i = 0;
        for (int i2 = 0; i2 < databaseList.length; i2++) {
            if (databaseList[i2].startsWith(st())) {
                zArr[i2] = true;
                i++;
            } else {
                zArr[i2] = false;
            }
        }
        String[] strArr = new String[i];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (zArr[i4]) {
                strArr[i3] = databaseList[i4];
                i3++;
            }
        }
        return strArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteDatabase(String str) {
        return st() == null ? super.deleteDatabase(str) : super.deleteDatabase(st(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteFile(String str) {
        return st(getFilesDir(), str).delete();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteSharedPreferences(String str) {
        return st() == null ? super.deleteSharedPreferences(str) : super.deleteSharedPreferences(st(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCacheDir() {
        File st;
        if (st() == null) {
            return super.getCacheDir();
        }
        synchronized (this.st) {
            try {
                if (this.re == null) {
                    this.re = new File(super.getCacheDir(), st());
                }
                st = st(this.re);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCodeCacheDir() {
        File st;
        if (st() == null) {
            return super.getCodeCacheDir();
        }
        synchronized (this.st) {
            try {
                if (this.mi == null) {
                    this.mi = new File(super.getCodeCacheDir(), st());
                }
                st = st(this.mi);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDataDir() {
        File st;
        if (st() == null) {
            return super.getDataDir();
        }
        synchronized (this.st) {
            try {
                if (this.ix == null) {
                    this.ix = new File(ix(), st());
                }
                st = st(this.ix);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDatabasePath(String str) {
        return st() == null ? super.getDatabasePath(str) : super.getDatabasePath(st(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDir(String str, int i) {
        return (i != 0 || st() == null) ? super.getDir(str, i) : st(new File(super.getDir(str, i), st()));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalCacheDir() {
        File st;
        if (st() == null) {
            return super.getExternalCacheDir();
        }
        synchronized (this.st) {
            try {
                if (this.dm == null) {
                    this.dm = new File(super.getExternalCacheDir(), st());
                }
                st = st(this.dm);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalCacheDirs() {
        if (st() == null) {
            return super.getExternalCacheDirs();
        }
        File[] externalCacheDirs = super.getExternalCacheDirs();
        File[] fileArr = new File[externalCacheDirs.length];
        for (int i = 0; i < externalCacheDirs.length; i++) {
            fileArr[i] = st(new File(externalCacheDirs[i], st()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalFilesDir(String str) {
        return st() == null ? super.getExternalFilesDir(str) : st(new File(super.getExternalFilesDir(str), st()));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalFilesDirs(String str) {
        if (st() == null) {
            return super.getExternalFilesDirs(str);
        }
        File[] externalFilesDirs = super.getExternalFilesDirs(str);
        File[] fileArr = new File[externalFilesDirs.length];
        for (int i = 0; i < externalFilesDirs.length; i++) {
            fileArr[i] = st(new File(externalFilesDirs[i], st()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalMediaDirs() {
        if (st() == null) {
            return super.getExternalMediaDirs();
        }
        File[] externalMediaDirs = super.getExternalMediaDirs();
        File[] fileArr = new File[externalMediaDirs.length];
        for (int i = 0; i < externalMediaDirs.length; i++) {
            fileArr[i] = st(new File(externalMediaDirs[i], st()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getFilesDir() {
        File st;
        if (st() == null) {
            return super.getFilesDir();
        }
        synchronized (this.st) {
            try {
                if (this.l == null) {
                    this.l = new File(super.getFilesDir(), st());
                }
                st = st(this.l);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getNoBackupFilesDir() {
        File st;
        if (st() == null) {
            return super.getNoBackupFilesDir();
        }
        synchronized (this.st) {
            try {
                if (this.k == null) {
                    this.k = new File(super.getNoBackupFilesDir(), st());
                }
                st = st(this.k);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getObbDir() {
        File st;
        if (st() == null) {
            return super.getObbDir();
        }
        synchronized (this.st) {
            try {
                if (this.eb == null) {
                    this.eb = new File(super.getObbDir(), st());
                }
                st = st(this.eb);
            } catch (Throwable th) {
                throw th;
            }
        }
        return st;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getObbDirs() {
        if (st() == null) {
            return super.getObbDirs();
        }
        File[] obbDirs = super.getObbDirs();
        File[] fileArr = new File[obbDirs.length];
        for (int i = 0; i < obbDirs.length; i++) {
            fileArr[i] = st(new File(obbDirs[i], st()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i) {
        return (i != 0 || st() == null) ? super.getSharedPreferences(str, i) : super.getSharedPreferences(st(str), i);
    }

    public File ix() {
        return super.getFilesDir().getParentFile();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean moveDatabaseFrom(Context context, String str) {
        if (st() == null) {
            return super.moveDatabaseFrom(context, str);
        }
        throw new UnsupportedOperationException("Calling moveDatabaseFrom in plugins is not supported.");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileInputStream openFileInput(String str) throws FileNotFoundException {
        return st() == null ? super.openFileInput(str) : new FileInputStream(st(getFilesDir(), str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileOutputStream openFileOutput(String str, int i) throws FileNotFoundException {
        return (i != 0 || st() == null) ? super.openFileOutput(str, i) : new FileOutputStream(st(getFilesDir(), str), false);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        return (i != 0 || st() == null) ? super.openOrCreateDatabase(str, i, cursorFactory) : super.openOrCreateDatabase(st(str), i, cursorFactory);
    }

    public String st() {
        return "pangle_com.byted.pangle";
    }

    private String st(String str) {
        return st() + BundleUtil.UNDERLINE_TAG + str;
    }

    private static File st(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        if (i == 0 && st() != null) {
            return super.openOrCreateDatabase(st(str), i, cursorFactory, databaseErrorHandler);
        }
        return super.openOrCreateDatabase(str, i, cursorFactory, databaseErrorHandler);
    }

    private static File st(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }
}
