package defpackage;

import android.app.Activity;

/* loaded from: classes.dex */
public final class lDupWm0el extends ZoQjxgQI {
    public /* synthetic */ Object AAWjF6fH;
    public Activity ADIKda;
    public int ETXmI;
    public final /* synthetic */ DepthMeshTextureRenderer QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public lDupWm0el(DepthMeshTextureRenderer mxOrvpb7, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.QVd7WzeM = mxOrvpb7;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.AAWjF6fH = obj;
        this.ETXmI |= Integer.MIN_VALUE;
        return this.QVd7WzeM.rGxYDgGQl(null, this);
    }
}
