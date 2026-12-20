package defpackage;

import android.util.Log;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class grGlwcCMe implements Callable {
    public final /* synthetic */ Thread ezDzCv6;
    public final /* synthetic */ long f6rOkeW;
    public final /* synthetic */ Analytics_TUrrQLH l844Z;
    public final /* synthetic */ MLInfer_uJAF4F ul9uLJUM;
    public final /* synthetic */ Throwable whjgU;

    public grGlwcCMe(Analytics_TUrrQLH tUrrQLH, long j, Throwable th, Thread thread, MLInfer_uJAF4F ujaf4f) {
        this.l844Z = tUrrQLH;
        this.f6rOkeW = j;
        this.whjgU = th;
        this.ezDzCv6 = thread;
        this.ul9uLJUM = ujaf4f;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Ads_VXsn68o vXsn68o;
        String str;
        long j = this.f6rOkeW;
        long j2 = j / 1000;
        Analytics_TUrrQLH tUrrQLH = this.l844Z;
        String l844Z = tUrrQLH.l844Z();
        if (l844Z == null) {
            return PoseTrack_RG1xsfDXV.wZgCypW(null);
        }
        WorkMgr_kKz4q kkz4q = tUrrQLH.ezDzCv6;
        kkz4q.getClass();
        try {
            Ads_VXsn68o vXsn68o2 = (Ads_VXsn68o) kkz4q.QVd7WzeM;
            String str2 = (String) kkz4q.AAWjF6fH;
            vXsn68o2.getClass();
            new File((File) vXsn68o2.QVd7WzeM, str2).createNewFile();
        } catch (IOException unused) {
        }
        Graphics_vIPEtc6 vipetc6 = tUrrQLH.yzolvGg;
        vipetc6.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        vipetc6.VqSO4Lt(this.whjgU, this.ezDzCv6, "crash", new xRXz3OJ(l844Z, j2, LQieKsISC.ADIKda), true);
        try {
            vXsn68o = tUrrQLH.HFMOOd6dn;
            str = ".ae" + j;
            vXsn68o.getClass();
        } catch (IOException unused2) {
        }
        if (!new File((File) vXsn68o.QVd7WzeM, str).createNewFile()) {
            throw new IOException("Create new file failed.");
        }
        MLInfer_uJAF4F ujaf4f = this.ul9uLJUM;
        tUrrQLH.whjgU(false, ujaf4f, false);
        tUrrQLH.ezDzCv6(new p6viW().f6rOkeW, Boolean.FALSE);
        return !tUrrQLH.whjgU.LyrUgTu() ? PoseTrack_RG1xsfDXV.wZgCypW(null) : ((pvwaZB) ((AtomicReference) ujaf4f.qLct9R1Ik).get()).f6rOkeW.QVd7WzeM((oTeQW) tUrrQLH.l844Z.AAWjF6fH, new Ads_rg0(this, l844Z));
    }
}
