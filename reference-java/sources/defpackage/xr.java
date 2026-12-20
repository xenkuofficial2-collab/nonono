package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class xr implements Runnable {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ String ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ boolean K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ int qLct9R1Ik;
    public final /* synthetic */ cs rj2oTU;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ long yzolvGg;

    public xr(cs csVar, String str, String str2, long j, long j2, long j3, long j4, long j5, boolean Ads_z, int i, int i2) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = j;
        this.ETXmI = j2;
        this.yzolvGg = j3;
        this.LyrUgTu = j4;
        this.wZgCypW = j5;
        this.K9OlLG = Ads_z;
        this.VqSO4Lt = i;
        this.qLct9R1Ik = i2;
        this.rj2oTU = csVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.ADIKda);
        hashMap.put("cachedSrc", this.AAWjF6fH);
        hashMap.put("bufferedDuration", Long.toString(this.QVd7WzeM));
        hashMap.put("totalDuration", Long.toString(this.ETXmI));
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue()) {
            hashMap.put("qoeLoadedBytes", Long.toString(this.yzolvGg));
            hashMap.put("qoeCachedBytes", Long.toString(this.LyrUgTu));
            hashMap.put("totalBytes", Long.toString(this.wZgCypW));
            h32.YjE2wtb2.QVd7WzeM.getClass();
            hashMap.put("reportTime", Long.toString(System.currentTimeMillis()));
        }
        hashMap.put("cacheReady", true != this.K9OlLG ? "0" : "1");
        hashMap.put("playerCount", Integer.toString(this.VqSO4Lt));
        hashMap.put("playerPreparedCount", Integer.toString(this.qLct9R1Ik));
        this.rj2oTU.rj2oTU(hashMap);
    }
}
