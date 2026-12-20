package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class ca0 implements Runnable {
    public final /* synthetic */ Analytics_xm AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ ca0(Analytics_xm xmVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = xmVar;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        Analytics_xm xmVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((da0) xmVar.QVd7WzeM).f6rOkeW.ezDzCv6((ConcurrentHashMap) xmVar.AAWjF6fH);
                break;
            default:
                ((da0) xmVar.QVd7WzeM).f6rOkeW.whjgU((ConcurrentHashMap) xmVar.AAWjF6fH);
                break;
        }
    }
}
