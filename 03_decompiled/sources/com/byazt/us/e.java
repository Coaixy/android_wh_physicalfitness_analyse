package com.byazt.us;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.List;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 176, 106})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements ek, Function {
    public ek ix;
    public Function st;

    public e(ek ekVar) {
        this.ix = ekVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return this.ix.getPassThroughJson();
            case 2:
                return Integer.valueOf(this.ix.getPitayaCacheSize());
            case 3:
                return Integer.valueOf(this.ix.getPitayaCode());
            case 4:
                return this.ix.getPitayaErrorMsg();
            case 5:
                return this.ix.getCacheParentDir();
            case 6:
                this.ix.setCacheParentDir((String) sparseArray.get(1));
                return null;
            case 7:
                this.ix.setVideoSkipResult(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 8:
                return Integer.valueOf(this.ix.getVideoSkipResult());
            case 9:
                return Integer.valueOf(this.ix.getPreloadSize());
            case 10:
                return Boolean.valueOf(this.ix.isAudio());
            case 11:
                this.ix.setAudio(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 12:
                return this.ix.getCid();
            case 13:
                this.ix.setCid((String) sparseArray.get(1));
                return null;
            case 14:
                return Integer.valueOf(this.ix.getWidth());
            case 15:
                this.ix.setWidth(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 16:
                return Integer.valueOf(this.ix.getHeight());
            case 17:
                this.ix.setHeight(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 18:
                return this.ix.getPlayTrackUrls();
            case 19:
                this.ix.setPlayTrackUrls((List) sparseArray.get(1));
                return null;
            case 20:
                return this.ix.getLogExtra();
            case 21:
                this.ix.setLogExtra((String) sparseArray.get(1));
                return null;
            case 22:
                return Long.valueOf(this.ix.getCurrent());
            case 23:
                this.ix.setCurrent(((Long) sparseArray.get(1)).longValue());
                return null;
            case 24:
                return Boolean.valueOf(this.ix.isQuiet());
            case 25:
                this.ix.setQuiet(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 26:
                return Long.valueOf(this.ix.getVideoSize());
            case 27:
                return Boolean.valueOf(this.ix.isPreloadAll());
            case 28:
                return this.ix.getCodeId();
            case 29:
                this.ix.setCodeId((String) sparseArray.get(1));
                return null;
            case 30:
                return Integer.valueOf(this.ix.getScene());
            case 31:
                this.ix.setScene(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 32:
                return Boolean.valueOf(this.ix.isH265());
            case 33:
                return Float.valueOf(this.ix.getPlaySpeedRatio());
            case 34:
                return this.ix.getUrl();
            case 35:
                return this.ix.getFileNameKey();
            case 36:
                return Integer.valueOf(this.ix.getPlayerType());
            case 37:
                this.ix.setPlayerType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 38:
                this.ix.putExtra((String) sparseArray.get(1), sparseArray.get(2));
                return null;
            case 39:
                return this.ix.getExtra((String) sparseArray.get(1));
            case 40:
                return this.ix.removeExtra((String) sparseArray.get(1));
            case 41:
                return Integer.valueOf(this.ix.getConnectTimeOutMills());
            case 42:
                this.ix.setConnectTimeOutMills(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 43:
                return Integer.valueOf(this.ix.getReadTimeOutMills());
            case 44:
                this.ix.setReadTimeOutMills(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 45:
                return Integer.valueOf(this.ix.getWriteTimeOutMills());
            case 46:
                this.ix.setWriteTimeOutMills(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 47:
                return Integer.valueOf(this.ix.getSourceType());
            case 48:
                this.ix.setSourceType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 49:
                return Integer.valueOf(this.ix.getVideoEncodeType());
            case 50:
                this.ix.setVideoEncodeType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 51:
                mi videoH264 = this.ix.getVideoH264();
                return videoH264 != null ? new dm(videoH264) : videoH264;
            case 52:
                Object obj2 = sparseArray.get(1);
                if (obj2 != null) {
                    obj2 = new dm((Function) obj2);
                }
                this.ix.setVideoH264((mi) obj2);
                return null;
            case 53:
                mi videoH265 = this.ix.getVideoH265();
                return videoH265 != null ? new dm(videoH265) : videoH265;
            case 54:
                mi currentVideoInfo = this.ix.getCurrentVideoInfo();
                return currentVideoInfo != null ? new dm(currentVideoInfo) : currentVideoInfo;
            case 55:
                Object obj3 = sparseArray.get(1);
                if (obj3 != null) {
                    obj3 = new dm((Function) obj3);
                }
                this.ix.setVideoH265((mi) obj3);
                return null;
            default:
                return null;
        }
    }

    @Override // com.byazt.us.ek
    public String getCacheParentDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public String getCid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public String getCodeId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public int getConnectTimeOutMills() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public long getCurrent() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.ek
    public mi getCurrentVideoInfo() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 54);
        ?? apply = this.st.apply(sparseArray);
        dm dmVar = apply;
        if (apply != 0) {
            dmVar = new dm((Function) apply);
        }
        return dmVar;
    }

    @Override // com.byazt.us.ek
    public Object getExtra(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        sparseArray.put(1, str);
        return this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public String getFileNameKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public int getHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public String getLogExtra() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public JSONObject getPassThroughJson() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (JSONObject) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public int getPitayaCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getPitayaCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public String getPitayaErrorMsg() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public float getPlaySpeedRatio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        return ((Float) this.st.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.us.ek
    public List getPlayTrackUrls() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return (List) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public int getPlayerType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getPreloadSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getReadTimeOutMills() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getScene() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getSourceType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 47);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public String getUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public int getVideoEncodeType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 49);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.ek
    public mi getVideoH264() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 51);
        ?? apply = this.st.apply(sparseArray);
        dm dmVar = apply;
        if (apply != 0) {
            dmVar = new dm((Function) apply);
        }
        return dmVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.ek
    public mi getVideoH265() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 53);
        ?? apply = this.st.apply(sparseArray);
        dm dmVar = apply;
        if (apply != 0) {
            dmVar = new dm((Function) apply);
        }
        return dmVar;
    }

    @Override // com.byazt.us.ek
    public long getVideoSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.us.ek
    public int getVideoSkipResult() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public int getWriteTimeOutMills() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 45);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.ek
    public boolean isAudio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.ek
    public boolean isH265() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.ek
    public boolean isPreloadAll() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.ek
    public boolean isQuiet() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.ek
    public void putExtra(String str, Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        sparseArray.put(1, str);
        sparseArray.put(2, obj);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public Object removeExtra(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        sparseArray.put(1, str);
        return this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setAudio(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setCacheParentDir(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setCid(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setCodeId(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setConnectTimeOutMills(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setCurrent(long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, Long.valueOf(j));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setHeight(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setLogExtra(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setPlayTrackUrls(List list) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        sparseArray.put(1, list);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setPlayerType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setQuiet(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setReadTimeOutMills(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setScene(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setSourceType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 48);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setVideoEncodeType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 50);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setVideoH264(mi miVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 52);
        if (miVar != null) {
            miVar = new dm(miVar);
        }
        sparseArray.put(1, miVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setVideoH265(mi miVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 55);
        if (miVar != null) {
            miVar = new dm(miVar);
        }
        sparseArray.put(1, miVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setVideoSkipResult(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setWidth(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.ek
    public void setWriteTimeOutMills(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 46);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    public e(Function function) {
        this.st = function;
    }
}
