package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class hk0 implements qk0 {
    public final boolean UgSSdblux;
    public final boolean ezDzCv6;
    public final MLInfer_zvu5c f6rOkeW;
    public final boolean l844Z = false;
    public final boolean ul9uLJUM;
    public final MLInfer_zvu5c whjgU;

    public hk0(MLInfer_zvu5c zvu5cVar, MLInfer_zvu5c zvu5cVar2, boolean Ads_z, boolean z2, boolean z3) {
        this.f6rOkeW = zvu5cVar;
        this.whjgU = zvu5cVar2;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = z2;
        this.UgSSdblux = z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
    
        if (r7 <= 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        r1.putString("paidv1_id_android", UI_r6);
        r1.putLong("paidv1_creation_time_android", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.lkzyql3)).booleanValue() == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007a, code lost:
    
        r4 = r9.whjgU;
        r5 = (java.lang.String) r4.AAWjF6fH;
        UI_r6 = r4.ADIKda;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
    
        if (r5 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        if (UI_r6 <= 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
    
        r1.putString("paidv2_id_android", r5);
        r1.putLong("paidv2_creation_time_android", UI_r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0092, code lost:
    
        r1.putBoolean("paidv2_pub_option_android", r9.ezDzCv6);
        r1.putBoolean("paidv2_user_option_android", r9.ul9uLJUM);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.HlWaGV)).booleanValue() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0038, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.E9aJG)).booleanValue() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.F0d4p)).booleanValue() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003a, code lost:
    
        r5 = r9.f6rOkeW;
        UI_r6 = (java.lang.String) r5.AAWjF6fH;
        r7 = r5.ADIKda;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0042, code lost:
    
        if (UI_r6 == null) goto L17;
     */
    @Override // defpackage.qk0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (this.l844Z) {
            return;
        }
        Bundle nccOKIk2y = Graphics_lc1.nccOKIk2y("pii", bundle);
        boolean Ads_z = this.UgSSdblux;
        if (!Ads_z) {
        }
        if (Ads_z) {
        }
        if (!Ads_z) {
        }
        if (Ads_z) {
        }
        if (nccOKIk2y.isEmpty()) {
            return;
        }
        bundle.putBundle("pii", nccOKIk2y);
    }

    public hk0(boolean Ads_z) {
        this.UgSSdblux = Ads_z;
    }
}
