package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class wr implements Runnable {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ String ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ Net_ds yzolvGg;

    public wr(Net_ds dsVar, String str, String str2, int i, int i2) {
        this.ADIKda = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
        this.yzolvGg = dsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap hashMap = new HashMap();
        hashMap.put("event", "precacheProgress");
        hashMap.put("src", this.ADIKda);
        hashMap.put("cachedSrc", this.AAWjF6fH);
        hashMap.put("bytesLoaded", Integer.toString(this.QVd7WzeM));
        hashMap.put("totalBytes", Integer.toString(this.ETXmI));
        hashMap.put("cacheReady", "0");
        this.yzolvGg.rj2oTU(hashMap);
    }
}
