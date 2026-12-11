package com.adjust.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ResponseData {
    public ActivityKind activityKind;
    public String adid;
    public AdjustAttribution attribution;
    public JSONObject jsonResponse;
    public String message;
    public boolean success;
    public String timestamp;
    public TrackingState trackingState;
    public boolean willRetry;

    protected ResponseData() {
    }

    /* JADX INFO: renamed from: com.adjust.sdk.ResponseData$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adjust$sdk$ActivityKind;

        static {
            int[] iArr = new int[ActivityKind.values().length];
            $SwitchMap$com$adjust$sdk$ActivityKind = iArr;
            try {
                iArr[ActivityKind.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adjust$sdk$ActivityKind[ActivityKind.CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adjust$sdk$ActivityKind[ActivityKind.ATTRIBUTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adjust$sdk$ActivityKind[ActivityKind.EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static ResponseData buildResponseData(ActivityPackage activityPackage) {
        ResponseData sessionResponseData;
        ResponseData sdkClickResponseData;
        ActivityKind activityKind = activityPackage.getActivityKind();
        int i = AnonymousClass1.$SwitchMap$com$adjust$sdk$ActivityKind[activityKind.ordinal()];
        if (i == 1) {
            sessionResponseData = new SessionResponseData(activityPackage);
        } else {
            if (i == 2) {
                sdkClickResponseData = new SdkClickResponseData();
            } else if (i == 3) {
                sdkClickResponseData = new AttributionResponseData();
            } else if (i == 4) {
                sessionResponseData = new EventResponseData(activityPackage);
            } else {
                sdkClickResponseData = new ResponseData();
            }
            sdkClickResponseData.activityKind = activityKind;
            return sdkClickResponseData;
        }
        sdkClickResponseData = sessionResponseData;
        sdkClickResponseData.activityKind = activityKind;
        return sdkClickResponseData;
    }

    public String toString() {
        return Util.formatString("message:%s timestamp:%s json:%s", this.message, this.timestamp, this.jsonResponse);
    }
}
