package com.yfanads.android.adx.thirdpart.filedownload.download;

import com.yfanads.android.adx.thirdpart.filedownload.connection.FileDownloadConnection;
import com.yfanads.android.adx.thirdpart.filedownload.database.FileDownloadDatabase;
import com.yfanads.android.adx.thirdpart.filedownload.services.DownloadMgrInitialParams;
import com.yfanads.android.adx.thirdpart.filedownload.services.ForegroundServiceConfig;
import com.yfanads.android.adx.thirdpart.filedownload.stream.FileDownloadOutputStream;
import com.yfanads.android.adx.thirdpart.filedownload.util.FileDownloadHelper;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CustomComponentHolder {
    private FileDownloadHelper.ConnectionCountAdapter connectionCountAdapter;
    private FileDownloadHelper.ConnectionCreator connectionCreator;
    private FileDownloadDatabase database;
    private ForegroundServiceConfig foregroundServiceConfig;
    private FileDownloadHelper.IdGenerator idGenerator;
    private DownloadMgrInitialParams initialParams;
    private FileDownloadHelper.OutputStreamCreator outputStreamCreator;

    public static final class LazyLoader {
        private static final CustomComponentHolder INSTANCE = new CustomComponentHolder();

        private LazyLoader() {
        }
    }

    private FileDownloadHelper.ConnectionCountAdapter getConnectionCountAdapter() {
        FileDownloadHelper.ConnectionCountAdapter connectionCountAdapter = this.connectionCountAdapter;
        if (connectionCountAdapter != null) {
            return connectionCountAdapter;
        }
        synchronized (this) {
            try {
                if (this.connectionCountAdapter == null) {
                    this.connectionCountAdapter = getDownloadMgrInitialParams().createConnectionCountAdapter();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.connectionCountAdapter;
    }

    private FileDownloadHelper.ConnectionCreator getConnectionCreator() {
        FileDownloadHelper.ConnectionCreator connectionCreator = this.connectionCreator;
        if (connectionCreator != null) {
            return connectionCreator;
        }
        synchronized (this) {
            try {
                if (this.connectionCreator == null) {
                    this.connectionCreator = getDownloadMgrInitialParams().createConnectionCreator();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.connectionCreator;
    }

    private DownloadMgrInitialParams getDownloadMgrInitialParams() {
        DownloadMgrInitialParams downloadMgrInitialParams = this.initialParams;
        if (downloadMgrInitialParams != null) {
            return downloadMgrInitialParams;
        }
        synchronized (this) {
            try {
                if (this.initialParams == null) {
                    this.initialParams = new DownloadMgrInitialParams();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.initialParams;
    }

    public static CustomComponentHolder getImpl() {
        return LazyLoader.INSTANCE;
    }

    private FileDownloadHelper.OutputStreamCreator getOutputStreamCreator() {
        FileDownloadHelper.OutputStreamCreator outputStreamCreator = this.outputStreamCreator;
        if (outputStreamCreator != null) {
            return outputStreamCreator;
        }
        synchronized (this) {
            try {
                if (this.outputStreamCreator == null) {
                    this.outputStreamCreator = getDownloadMgrInitialParams().createOutputStreamCreator();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.outputStreamCreator;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(12:5|6|7|(3:61|62|(2:64|(8:66|(1:68)|11|(1:13)(6:27|(4:29|30|31|(2:33|(2:37|(1:39))))(1:60)|40|(1:44)|45|(6:50|(3:52|(1:54)|55)|56|57|58|18))|14|15|17|18)))|9|10|11|(0)(0)|14|15|17|18)|2|3) */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x004e, code lost:
    
        if (r15.getSoFar() <= 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0162, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:62:0x0032, B:64:0x0039, B:66:0x0040, B:68:0x0046, B:11:0x005c, B:27:0x006a, B:29:0x0076, B:10:0x0059), top: B:61:0x0032 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void maintainDatabase(com.yfanads.android.adx.thirdpart.filedownload.database.FileDownloadDatabase.Maintainer r23) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.thirdpart.filedownload.download.CustomComponentHolder.maintainDatabase(com.yfanads.android.adx.thirdpart.filedownload.database.FileDownloadDatabase$Maintainer):void");
    }

    public FileDownloadConnection createConnection(String str) throws IOException {
        return getConnectionCreator().create(str);
    }

    public FileDownloadOutputStream createOutputStream(File file) throws IOException {
        return getOutputStreamCreator().create(file);
    }

    public int determineConnectionCount(int i, String str, String str2, long j) {
        return getConnectionCountAdapter().determineConnectionCount(i, str, str2, j);
    }

    public FileDownloadDatabase getDatabaseInstance() {
        FileDownloadDatabase fileDownloadDatabase = this.database;
        if (fileDownloadDatabase != null) {
            return fileDownloadDatabase;
        }
        synchronized (this) {
            try {
                if (this.database == null) {
                    FileDownloadDatabase createDatabase = getDownloadMgrInitialParams().createDatabase();
                    this.database = createDatabase;
                    maintainDatabase(createDatabase.maintainer());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.database;
    }

    public ForegroundServiceConfig getForegroundConfigInstance() {
        ForegroundServiceConfig foregroundServiceConfig = this.foregroundServiceConfig;
        if (foregroundServiceConfig != null) {
            return foregroundServiceConfig;
        }
        synchronized (this) {
            try {
                if (this.foregroundServiceConfig == null) {
                    this.foregroundServiceConfig = getDownloadMgrInitialParams().createForegroundServiceConfig();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.foregroundServiceConfig;
    }

    public FileDownloadHelper.IdGenerator getIdGeneratorInstance() {
        FileDownloadHelper.IdGenerator idGenerator = this.idGenerator;
        if (idGenerator != null) {
            return idGenerator;
        }
        synchronized (this) {
            try {
                if (this.idGenerator == null) {
                    this.idGenerator = getDownloadMgrInitialParams().createIdGenerator();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.idGenerator;
    }

    public int getMaxNetworkThreadCount() {
        return getDownloadMgrInitialParams().getMaxNetworkThreadCount();
    }

    public boolean isSupportSeek() {
        return getOutputStreamCreator().supportSeek();
    }

    public void setInitCustomMaker(DownloadMgrInitialParams.InitCustomMaker initCustomMaker) {
        synchronized (this) {
            this.initialParams = new DownloadMgrInitialParams(initCustomMaker);
            this.connectionCreator = null;
            this.outputStreamCreator = null;
            this.database = null;
            this.idGenerator = null;
        }
    }
}
