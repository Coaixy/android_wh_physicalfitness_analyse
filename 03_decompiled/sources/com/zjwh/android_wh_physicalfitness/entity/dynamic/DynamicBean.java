package com.zjwh.android_wh_physicalfitness.entity.dynamic;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DynamicBean {
    private String avatarUrl;
    private int collectionNum;
    private long collectionTime;
    private int commentCount;
    private List<DynamicCommentBean> commentList;
    private String content;
    private Integer dynamicStatus;
    private int dynamicType;
    private List<DynamicFileBean> files;
    private int gender;
    private List<GoodsListBean> gids;
    private boolean hasCollected;
    private String headPendantUrl;
    private int id;
    private int imageRate = -1;
    private int interestStatus;
    private int isLiked;
    private int itemType;
    private String jumpUrl;
    private int likeCount;
    private LinkBean linkBind;
    private String nickName;
    private String personalizedComponentsUrl;
    private List<DynamicTagBean> tagList;
    private boolean talent;
    private long time;
    private int topicId;
    private Integer topicPersonNumber;

    @SerializedName(alternate = {"title"}, value = "topicTitle")
    private String topicTitle;
    private int uid;
    private String university;
    private int viewType;

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public int getCollectionNum() {
        return this.collectionNum;
    }

    public long getCollectionTime() {
        return this.collectionTime;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public List<DynamicCommentBean> getCommentList() {
        return this.commentList;
    }

    public String getContent() {
        return this.content;
    }

    public Integer getDynamicStatus() {
        return this.dynamicStatus;
    }

    public int getDynamicType() {
        return this.dynamicType;
    }

    public List<DynamicFileBean> getFiles() {
        return this.files;
    }

    public int getGender() {
        return this.gender;
    }

    public List<GoodsListBean> getGids() {
        return this.gids;
    }

    public String getHeadPendantUrl() {
        return this.headPendantUrl;
    }

    public int getId() {
        return this.id;
    }

    public int getImageRate() {
        return this.imageRate;
    }

    public int getInterestStatus() {
        return this.interestStatus;
    }

    public int getIsLiked() {
        return this.isLiked;
    }

    public int getItemType() {
        return this.itemType;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public LinkBean getLinkBind() {
        return this.linkBind;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getPersonalizedComponentsUrl() {
        return this.personalizedComponentsUrl;
    }

    public List<DynamicTagBean> getTagList() {
        return this.tagList;
    }

    public long getTime() {
        return this.time;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public Integer getTopicPersonNumber() {
        return this.topicPersonNumber;
    }

    public String getTopicTitle() {
        return this.topicTitle;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUniversity() {
        return this.university;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isHasCollected() {
        return this.hasCollected;
    }

    public boolean isTalent() {
        return this.talent;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public void setCollectionNum(int collectionNum) {
        this.collectionNum = collectionNum;
    }

    public void setCollectionTime(long collectionTime) {
        this.collectionTime = collectionTime;
    }

    public void setCommentCount(int commentCount) {
        this.commentCount = commentCount;
    }

    public void setCommentList(List<DynamicCommentBean> commentList) {
        this.commentList = commentList;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDynamicStatus(Integer dynamicStatus) {
        this.dynamicStatus = dynamicStatus;
    }

    public void setDynamicType(int dynamicType) {
        this.dynamicType = dynamicType;
    }

    public void setFiles(List<DynamicFileBean> files) {
        this.files = files;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setGids(List<GoodsListBean> gids) {
        this.gids = gids;
    }

    public void setHasCollected(boolean hasCollected) {
        this.hasCollected = hasCollected;
    }

    public void setHeadPendantUrl(String headPendantUrl) {
        this.headPendantUrl = headPendantUrl;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setImageRate(int imageRate) {
        this.imageRate = imageRate;
    }

    public void setInterestStatus(int interestStatus) {
        this.interestStatus = interestStatus;
    }

    public void setIsLiked(int isLiked) {
        this.isLiked = isLiked;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public void setJumpUrl(String jumpUrl) {
        this.jumpUrl = jumpUrl;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }

    public void setLinkBind(LinkBean linkBind) {
        this.linkBind = linkBind;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public void setPersonalizedComponentsUrl(String personalizedComponentsUrl) {
        this.personalizedComponentsUrl = personalizedComponentsUrl;
    }

    public void setTagList(List<DynamicTagBean> tagList) {
        this.tagList = tagList;
    }

    public void setTalent(boolean talent) {
        this.talent = talent;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setTopicPersonNumber(Integer topicPersonNumber) {
        this.topicPersonNumber = topicPersonNumber;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }
}
