package com.audienceiq.event;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="view_events")
public class ViewEvent {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=80)
    private String sourceEventId;
    @Column(nullable=false, length=80)
    private String viewerId;
    @Column(nullable=false, length=120)
    private String contentTitle;
    @Enumerated(EnumType.STRING) @Column(nullable=false)
    private Platform platform;
    @Column(nullable=false, length=80)
    private String region;
    @Column(nullable=false)
    private Instant viewedAt;
    @Column(nullable=false)
    private int watchSeconds;

    protected ViewEvent() {}
    public ViewEvent(String sourceEventId, String viewerId, String contentTitle, Platform platform,
                     String region, Instant viewedAt, int watchSeconds) {
        this.sourceEventId=sourceEventId; this.viewerId=viewerId; this.contentTitle=contentTitle;
        this.platform=platform; this.region=region; this.viewedAt=viewedAt; this.watchSeconds=watchSeconds;
    }
    public Long getId(){return id;}
    public String getSourceEventId(){return sourceEventId;}
    public String getViewerId(){return viewerId;}
    public String getContentTitle(){return contentTitle;}
    public Platform getPlatform(){return platform;}
    public String getRegion(){return region;}
    public Instant getViewedAt(){return viewedAt;}
    public int getWatchSeconds(){return watchSeconds;}
}
