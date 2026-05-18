package com.getkeepsafe.relinker;

import android.content.Context;
import android.util.Log;
import com.alibaba.idst.nui.FileUtil;
import com.getkeepsafe.relinker.ReLinker;
import com.getkeepsafe.relinker.elf.ElfParser;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class ReLinkerInstance {
    private static final String LIB_DIR = "lib";
    protected boolean force;
    protected final ReLinker.LibraryInstaller libraryInstaller;
    protected final ReLinker.LibraryLoader libraryLoader;
    protected final Set<String> loadedLibraries;
    protected ReLinker.Logger logger;
    protected boolean recursive;

    public ReLinkerInstance() {
        this(new SystemLibraryLoader(), new ApkLibraryInstaller());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadLibraryInternal(final Context context, final String library, final String version) {
        ElfParser elfParser;
        if (this.loadedLibraries.contains(library) && !this.force) {
            log("%s already loaded previously!", library);
            return;
        }
        try {
            this.libraryLoader.loadLibrary(library);
            this.loadedLibraries.add(library);
            log("%s (%s) was loaded normally!", library, version);
        } catch (UnsatisfiedLinkError e) {
            log("Loading the library normally failed: %s", Log.getStackTraceString(e));
            log("%s (%s) was not loaded normally, re-linking...", library, version);
            File workaroundLibFile = getWorkaroundLibFile(context, library, version);
            if (!workaroundLibFile.exists() || this.force) {
                if (this.force) {
                    log("Forcing a re-link of %s (%s)...", library, version);
                }
                cleanupOldLibFiles(context, library, version);
                this.libraryInstaller.installLibrary(context, this.libraryLoader.supportedAbis(), this.libraryLoader.mapLibraryName(library), workaroundLibFile, this);
            }
            try {
                if (this.recursive) {
                    ElfParser elfParser2 = null;
                    try {
                        elfParser = new ElfParser(workaroundLibFile);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        List<String> parseNeededDependencies = elfParser.parseNeededDependencies();
                        elfParser.close();
                        Iterator<String> it = parseNeededDependencies.iterator();
                        while (it.hasNext()) {
                            loadLibrary(context, this.libraryLoader.unmapLibraryName(it.next()));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        elfParser2 = elfParser;
                        if (elfParser2 != null) {
                            elfParser2.close();
                        }
                        throw th;
                    }
                }
            } catch (IOException unused) {
            }
            this.libraryLoader.loadPath(workaroundLibFile.getAbsolutePath());
            this.loadedLibraries.add(library);
            log("%s (%s) was re-linked!", library, version);
        }
    }

    public void cleanupOldLibFiles(final Context context, final String library, final String currentVersion) {
        File workaroundLibDir = getWorkaroundLibDir(context);
        File workaroundLibFile = getWorkaroundLibFile(context, library, currentVersion);
        final String mapLibraryName = this.libraryLoader.mapLibraryName(library);
        File[] listFiles = workaroundLibDir.listFiles(new FilenameFilter() { // from class: com.getkeepsafe.relinker.ReLinkerInstance.2
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String filename) {
                return filename.startsWith(mapLibraryName);
            }
        });
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (this.force || !file.getAbsolutePath().equals(workaroundLibFile.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public ReLinkerInstance force() {
        this.force = true;
        return this;
    }

    public File getWorkaroundLibDir(final Context context) {
        return context.getDir(LIB_DIR, 0);
    }

    public File getWorkaroundLibFile(final Context context, final String library, final String version) {
        String mapLibraryName = this.libraryLoader.mapLibraryName(library);
        if (TextUtils.isEmpty(version)) {
            return new File(getWorkaroundLibDir(context), mapLibraryName);
        }
        return new File(getWorkaroundLibDir(context), mapLibraryName + FileUtil.FILE_EXTENSION_SEPARATOR + version);
    }

    public void loadLibrary(final Context context, final String library) {
        loadLibrary(context, library, null, null);
    }

    public ReLinkerInstance log(final ReLinker.Logger logger) {
        this.logger = logger;
        return this;
    }

    public ReLinkerInstance recursively() {
        this.recursive = true;
        return this;
    }

    public ReLinkerInstance(final ReLinker.LibraryLoader libraryLoader, final ReLinker.LibraryInstaller libraryInstaller) {
        this.loadedLibraries = new HashSet();
        if (libraryLoader == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (libraryInstaller == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.libraryLoader = libraryLoader;
        this.libraryInstaller = libraryInstaller;
    }

    public void loadLibrary(final Context context, final String library, final String version) {
        loadLibrary(context, library, version, null);
    }

    public void log(final String format, final Object... args) {
        log(String.format(Locale.US, format, args));
    }

    public void loadLibrary(final Context context, final String library, final ReLinker.LoadListener listener) {
        loadLibrary(context, library, null, listener);
    }

    public void log(final String message) {
        ReLinker.Logger logger = this.logger;
        if (logger != null) {
            logger.log(message);
        }
    }

    public void loadLibrary(final Context context, final String library, final String version, final ReLinker.LoadListener listener) {
        if (context != null) {
            if (!TextUtils.isEmpty(library)) {
                log("Beginning load of %s...", library);
                if (listener == null) {
                    loadLibraryInternal(context, library, version);
                    return;
                } else {
                    new Thread(new Runnable() { // from class: com.getkeepsafe.relinker.ReLinkerInstance.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ReLinkerInstance.this.loadLibraryInternal(context, library, version);
                                listener.success();
                            } catch (MissingLibraryException e) {
                                listener.failure(e);
                            } catch (UnsatisfiedLinkError e2) {
                                listener.failure(e2);
                            }
                        }
                    }).start();
                    return;
                }
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }
}
