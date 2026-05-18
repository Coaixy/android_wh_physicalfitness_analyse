package com.byazt.us;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 176, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements mi, Function {
    public mi ix;
    public Function st;

    public dm(mi miVar) {
        this.ix = miVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return Integer.valueOf(this.ix.getFallbackEndCardJudge());
            case 2:
                this.ix.setFallbackEndCardJudge(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 3:
                return Integer.valueOf(this.ix.getCover_height());
            case 4:
                this.ix.setCover_height(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 5:
                return Integer.valueOf(this.ix.getCover_width());
            case 6:
                this.ix.setCover_width(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 7:
                return Integer.valueOf(this.ix.getEndcardRender());
            case 8:
                this.ix.setEndcardRender(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 9:
                return Long.valueOf(this.ix.getSize());
            case 10:
                this.ix.setSize(((Long) sparseArray.get(1)).longValue());
                return null;
            case 11:
                return Double.valueOf(this.ix.getVideo_duration());
            case 12:
                this.ix.setVideo_duration(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 13:
                return Double.valueOf(this.ix.getStart());
            case 14:
                this.ix.setStart(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 15:
                return Float.valueOf(this.ix.getPlay_speed_ratio());
            case 16:
                this.ix.setPlay_speed_ratio(((Float) sparseArray.get(1)).floatValue());
                return null;
            case 17:
                return this.ix.getResolution();
            case 18:
                this.ix.setResolution((String) sparseArray.get(1));
                return null;
            case 19:
                return this.ix.getWidthAndHeight();
            case 20:
                return this.ix.getCover_url();
            case 21:
                this.ix.setCover_url((String) sparseArray.get(1));
                return null;
            case 22:
                return this.ix.getVideo_url();
            case 23:
                this.ix.setVideo_url((String) sparseArray.get(1));
                return null;
            case 24:
                return this.ix.getEndcard();
            case 25:
                this.ix.setEndcard((String) sparseArray.get(1));
                return null;
            case 26:
                return this.ix.getPlayableZipUrl();
            case 27:
                this.ix.setPlayableZipUrl((String) sparseArray.get(1));
                return null;
            case 28:
                return this.ix.getFileHash();
            case 29:
                this.ix.setFileHash((String) sparseArray.get(1));
                return null;
            case 30:
                return Integer.valueOf(this.ix.getVideoPreloadSize());
            case 31:
                this.ix.setVideoPreloadSize(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 32:
                return Integer.valueOf(this.ix.getRewardVideoCachedType());
            case 33:
                this.ix.setRewardVideoCachedType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 34:
                return Integer.valueOf(this.ix.getExecuteCachedType());
            case 35:
                this.ix.setExecuteCachedType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 36:
                return this.ix.toJsonObj();
            case 37:
                return Integer.valueOf(this.ix.getPlayableLoadingShow());
            case 38:
                this.ix.setPlayableLoadingShow(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 39:
                return Integer.valueOf(this.ix.getPlayableLoadingHide());
            case 40:
                this.ix.setPlayableLoadingHide(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 41:
                return Boolean.valueOf(this.ix.isExecCallbackWhenFail());
            case 42:
                return Boolean.valueOf(this.ix.isCacheAllVideo());
            case 43:
                this.ix.setReplayTime(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 44:
                return Integer.valueOf(this.ix.getReplayTime());
            default:
                return null;
        }
    }

    @Override // com.byazt.us.mi
    public int getCover_height() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public String getCover_url() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public int getCover_width() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public String getEndcard() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public int getEndcardRender() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public int getExecuteCachedType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public int getFallbackEndCardJudge() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public String getFileHash() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public float getPlay_speed_ratio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return ((Float) this.st.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.us.mi
    public int getPlayableLoadingHide() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public int getPlayableLoadingShow() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public String getPlayableZipUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public int getReplayTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public String getResolution() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public int getRewardVideoCachedType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public long getSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.us.mi
    public double getStart() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return ((Double) this.st.apply(sparseArray)).doubleValue();
    }

    @Override // com.byazt.us.mi
    public int getVideoPreloadSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.mi
    public double getVideo_duration() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return ((Double) this.st.apply(sparseArray)).doubleValue();
    }

    @Override // com.byazt.us.mi
    public String getVideo_url() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public int[] getWidthAndHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        return (int[]) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public boolean isCacheAllVideo() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.mi
    public boolean isExecCallbackWhenFail() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.mi
    public void setCover_height(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setCover_url(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setCover_width(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setEndcard(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setEndcardRender(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setExecuteCachedType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setFallbackEndCardJudge(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setFileHash(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setPlay_speed_ratio(float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, Float.valueOf(f));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setPlayableLoadingHide(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setPlayableLoadingShow(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setPlayableZipUrl(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setReplayTime(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setResolution(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setRewardVideoCachedType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setSize(long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, Long.valueOf(j));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setStart(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, Double.valueOf(d));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setVideoPreloadSize(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setVideo_duration(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, Double.valueOf(d));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public void setVideo_url(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.mi
    public JSONObject toJsonObj() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        return (JSONObject) this.st.apply(sparseArray);
    }

    public dm(Function function) {
        this.st = function;
    }
}
