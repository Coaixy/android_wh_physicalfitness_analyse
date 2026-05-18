package com.byazt.b;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 187, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {

    /* renamed from: com.byazt.b.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0109ix {
        void st(Bitmap bitmap);
    }

    public static void st(long j, String str, InterfaceC0109ix interfaceC0109ix) {
        new st(interfaceC0109ix, j).st((Object[]) new String[]{str});
    }

    @com.byazt.od.st(st = {0, 1, 187, 29})
    public static class st extends com.byazt.yo.ix<String, Integer, Bitmap> {
        public InterfaceC0109ix ix;
        public long l;

        public st(InterfaceC0109ix interfaceC0109ix, long j) {
            this.ix = interfaceC0109ix;
            this.l = j;
        }

        @Override // android.os.AsyncTask
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            Bitmap bitmap = null;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                String str = strArr[0];
                if (str.startsWith("http")) {
                    mediaMetadataRetriever.setDataSource(str, new HashMap());
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                bitmap = mediaMetadataRetriever.getFrameAtTime(this.l * 1000, 3);
                mediaMetadataRetriever.release();
                return bitmap;
            } catch (Throwable th) {
                com.byazt.k.l.l("MediaUtils", "MediaUtils doInBackground : ", th);
                return bitmap;
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            InterfaceC0109ix interfaceC0109ix = this.ix;
            if (interfaceC0109ix != null) {
                interfaceC0109ix.st(bitmap);
            }
        }
    }
}
