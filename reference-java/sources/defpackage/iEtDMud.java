package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class iEtDMud implements Runnable {
    public final /* synthetic */ WorkMgr_kKz4q AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ iEtDMud(WorkMgr_kKz4q kkz4q, zi ziVar) {
        this.ADIKda = 2;
        this.AAWjF6fH = kkz4q;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        WorkMgr_kKz4q kkz4q = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((ImoVNI) kkz4q.QVd7WzeM).ADIKda.ul9uLJUM();
                break;
            case 1:
                ((ImoVNI) kkz4q.QVd7WzeM).ADIKda.UgSSdblux();
                break;
            default:
                ((ImoVNI) kkz4q.QVd7WzeM).ADIKda.getClass();
                break;
        }
    }

    public /* synthetic */ iEtDMud(WorkMgr_kKz4q kkz4q, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = kkz4q;
    }
}
