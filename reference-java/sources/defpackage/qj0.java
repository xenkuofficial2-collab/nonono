package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class qj0 implements Runnable {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;

    public /* synthetic */ qj0(int i, Object obj, boolean Ads_z, boolean z2) {
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        boolean Ads_z = this.QVd7WzeM;
        boolean z2 = this.AAWjF6fH;
        Object obj = this.ETXmI;
        switch (i) {
            case 0:
                ((ns1) obj).ul9uLJUM(z2, Ads_z);
                break;
            default:
                ((AssetMgmt_rZXh6A5) ((ss89Nh) obj).AAWjF6fH).O6GpiiET(z2, Ads_z);
                break;
        }
    }
}
