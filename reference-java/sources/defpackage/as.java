package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class as implements Runnable {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ String ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ int K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ fs qLct9R1Ik;
    public final /* synthetic */ boolean wZgCypW;
    public final /* synthetic */ long yzolvGg;

    public as(fs fsVar, String str, String str2, int i, int i2, long j, long j2, boolean Ads_z, int i3, int i4) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
        this.yzolvGg = j;
        this.LyrUgTu = j2;
        this.wZgCypW = Ads_z;
        this.K9OlLG = i3;
        this.VqSO4Lt = i4;
        this.qLct9R1Ik = fsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.ADIKda);
        hashMap.put("cachedSrc", this.AAWjF6fH);
        hashMap.put("bytesLoaded", Integer.toString(this.QVd7WzeM));
        hashMap.put("totalBytes", Integer.toString(this.ETXmI));
        hashMap.put("bufferedDuration", Long.toString(this.yzolvGg));
        hashMap.put("totalDuration", Long.toString(this.LyrUgTu));
        hashMap.put("cacheReady", true != this.wZgCypW ? "0" : "1");
        hashMap.put("playerCount", Integer.toString(this.K9OlLG));
        hashMap.put("playerPreparedCount", Integer.toString(this.VqSO4Lt));
        this.qLct9R1Ik.rj2oTU(hashMap);
    }
}
