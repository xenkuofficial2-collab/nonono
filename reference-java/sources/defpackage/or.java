package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class or implements Runnable {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ or(Object obj, boolean Ads_z, long j, int i) {
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = j;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        long j = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        Object obj = this.ETXmI;
        switch (i) {
            case 0:
                ((UI_pr) obj).QVd7WzeM.rhcemTaC(j, Ads_z);
                break;
            default:
                ((UI_zs) obj).rhcemTaC(j, Ads_z);
                break;
        }
    }
}
