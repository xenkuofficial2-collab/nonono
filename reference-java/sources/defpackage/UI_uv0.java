package defpackage;

import android.content.Context;
import android.graphics.Region;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import android.view.Window;
import java.Ads_io.BufferedInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class UI_uv0 implements LEYyc0cf, zbZ64Kb3, aeJj2uU, xN5HsWy5r, SDn1yRQ, fxxTPcTzQ, Gb3fAa2C, zueg7c, INDktqpx, m6fd1, aiwnr7FEx, y71, ujfDy, rq, dPByL {
    public static UI_uv0 QVd7WzeM;
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public UI_uv0(long[] jArr) {
        QZ8CF82G qz8cf82g;
        this.ADIKda = 15;
        if (jArr != null) {
            long[] copyOf = Arrays.copyOf(jArr, jArr.length);
            qz8cf82g = new QZ8CF82G(copyOf.length);
            int i = qz8cf82g.whjgU;
            if (i < 0) {
                Analytics_xd5R7wH.pCMOplmOO("");
                throw null;
            }
            if (copyOf.length != 0) {
                int length = copyOf.length + i;
                long[] jArr2 = qz8cf82g.f6rOkeW;
                if (jArr2.length < length) {
                    qz8cf82g.f6rOkeW = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                }
                long[] jArr3 = qz8cf82g.f6rOkeW;
                int i2 = qz8cf82g.whjgU;
                if (i != i2) {
                    vgE25n5N.VIhQS3(jArr3, jArr3, copyOf.length + i, i, i2);
                }
                vgE25n5N.VIhQS3(copyOf, jArr3, i, 0, copyOf.length);
                qz8cf82g.whjgU += copyOf.length;
            }
        } else {
            qz8cf82g = new QZ8CF82G(16);
        }
        this.AAWjF6fH = qz8cf82g;
    }

    public static final UI_uv0 ADIKda(Context context) {
        UI_uv0 uv0Var;
        synchronized (UI_uv0.class) {
            try {
                if (QVd7WzeM == null) {
                    QVd7WzeM = new UI_uv0(context);
                }
                uv0Var = QVd7WzeM;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uv0Var;
    }

    @Override // defpackage.LEYyc0cf
    public void ETXmI(OeH2scV0n oeH2scV0n) {
        ((ExecutorService) this.AAWjF6fH).execute(new yXJDR7(4, oeH2scV0n));
    }

    @Override // defpackage.ujfDy
    public void HFMOOd6dn(p7 p7Var) {
        ((AtomicReference) this.AAWjF6fH).set(p7Var);
    }

    public void QVd7WzeM(q0 q0Var, dFMsijD dfmsijd, Ads_z71 z71Var) {
        synchronized (q0Var.yzolvGg) {
            q0Var.VqSO4Lt = true;
        }
        q0Var.f6rOkeW("post-response");
        ((wQbYB0Rfh) this.AAWjF6fH).AAWjF6fH.post(new WorkMgr_Kbtp3P(8, q0Var, dfmsijd, z71Var));
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        ((pvwaZB) ((zk) this.AAWjF6fH).AAWjF6fH).f6rOkeW.wZgCypW();
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        h40 h40Var = (h40) this.AAWjF6fH;
        String message = th.getMessage();
        synchronized (h40Var) {
            h40Var.jjkMY231E(new ka1(message, 4));
        }
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 19:
                return new ic2VA(((xPgZWIjS) ((UI_uv0) obj).AAWjF6fH).AAWjF6fH);
            default:
                return ((xPgZWIjS) obj).AAWjF6fH;
        }
    }

    @Override // defpackage.zbZ64Kb3
    public void f6rOkeW(NmSZyOoG nmSZyOoG) {
        boolean Ads_z = nmSZyOoG.AAWjF6fH == 0;
        kHWqQYCGQ khwqqycgq = (kHWqQYCGQ) this.AAWjF6fH;
        if (Ads_z) {
            khwqqycgq.ETXmI(null, khwqqycgq.rj2oTU());
            return;
        }
        ZqhwpIqb zqhwpIqb = khwqqycgq.K9OlLG;
        if (zqhwpIqb != null) {
            zqhwpIqb.vnhhF08tq(nmSZyOoG);
        }
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 5:
                return new GLRender_lv1(7, (Context) ((WorkMgr_ODfsaj) obj).AAWjF6fH, new Graphics_gYOzq72AO(15), new PoseTrack_SidGeT8(14));
            default:
                return new qMsgg((LBGuNyY) ((UGWua6aB9) obj).ADIKda);
        }
    }

    public ArrayList l844Z(int i) {
        ArrayList arrayList = new ArrayList();
        PoseTrack_SJR6O0 sjr6o0 = (PoseTrack_SJR6O0) this.AAWjF6fH;
        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
        try {
            FkhE9OMk fkhE9OMk = sjr6o0.whjgU ? sjr6o0.ezDzCv6 : (FkhE9OMk) sjr6o0.l844Z.getValue();
            if (fkhE9OMk != null) {
                DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                xfipftt.ADIKda = 1;
                List list = (List) fkhE9OMk.QVd7WzeM.invoke(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    DataModel_yluye yluyeVar = (DataModel_yluye) list.get(i2);
                    PoseTrack_mLnolHr mlnolhr = sjr6o0.wZgCypW;
                    int intValue = ((Number) yluyeVar.ADIKda).intValue();
                    long j = ((uj7tU9) yluyeVar.AAWjF6fH).f6rOkeW;
                    WorkMgr_kKz4q kkz4q = PoseTrack_SJR6O0.LjzdkTaiR;
                    xfipftt = xfipftt;
                    arrayList.add(mlnolhr.f6rOkeW(intValue, j, false, new GLRender_wD1oe4((ArrayList) null, xfipftt, list, i, fkhE9OMk)));
                }
            }
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
            return arrayList;
        } catch (Throwable th) {
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
            throw th;
        }
    }

    @Override // defpackage.aiwnr7FEx
    public void pCMOplmOO(float f) {
        MediaCodec_gl4grg gl4grgVar = (MediaCodec_gl4grg) this.AAWjF6fH;
        pQ4PwL pq4pwl = gl4grgVar.f8UnRI8.whjgU;
        if (pq4pwl.UgSSdblux != f) {
            pq4pwl.UgSSdblux = f;
            pq4pwl.whjgU(false);
        }
        gl4grgVar.JYycKj(gl4grgVar.ABtCvv);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        h40 h40Var = (h40) this.AAWjF6fH;
        k6 k6Var = (k6) obj;
        synchronized (h40Var) {
            h40Var.jjkMY231E(new Billing_jm(4, k6Var));
        }
    }

    @Override // defpackage.fxxTPcTzQ
    public int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        return ((BufferedInputStream) this.AAWjF6fH).read(bArr, i, i2);
    }

    @Override // defpackage.fxxTPcTzQ
    public long skip(long j) {
        return ((BufferedInputStream) this.AAWjF6fH).skip(j);
    }

    @Override // defpackage.SDn1yRQ
    public otdHhCrB ul9uLJUM(Class cls, Xvwkk4D xvwkk4D) {
        otdHhCrB otdhhcrb;
        chAES chaes;
        dLG4I dlg4i;
        zSwqAfXe f6rOkeW = DHsPDwe.f6rOkeW(cls);
        chAES[] chaesArr = (chAES[]) this.AAWjF6fH;
        chAES[] chaesArr2 = (chAES[]) Arrays.copyOf(chaesArr, chaesArr.length);
        int length = chaesArr2.length;
        int i = 0;
        while (true) {
            otdhhcrb = null;
            if (i >= length) {
                chaes = null;
                break;
            }
            chaes = chaesArr2[i];
            if (chaes.f6rOkeW.equals(f6rOkeW)) {
                break;
            }
            i++;
        }
        if (chaes != null && (dlg4i = chaes.whjgU) != null) {
            otdhhcrb = (otdHhCrB) dlg4i.invoke(xvwkk4D);
        }
        if (otdhhcrb != null) {
            return otdhhcrb;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + Timeline_lw0.YjE2wtb2(f6rOkeW)).toString());
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            ((lk) this.AAWjF6fH).rGxYDgGQl(kyvkgun.UgSSdblux());
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW */
    public void mo303wZgCypW(Object obj) {
        HbE13TyMD hbE13TyMD = (HbE13TyMD) this.AAWjF6fH;
        hbE13TyMD.getClass();
        UI_zs zsVar = ((oi) obj).ADIKda;
        if (zsVar == null || zsVar.kYyJL6z()) {
            hbE13TyMD.f6rOkeW = 1;
        }
    }

    public void yzolvGg() {
        synchronized (UI_uv0.class) {
            WorkMgr_UtE8I3HR0 utE8I3HR0 = (WorkMgr_UtE8I3HR0) this.AAWjF6fH;
            utE8I3HR0.nccOKIk2y("vendor_scoped_gpid_v2_id");
            utE8I3HR0.nccOKIk2y("vendor_scoped_gpid_v2_creation_time");
        }
    }

    @Override // defpackage.zueg7c
    public F40XL5Fw get(int i) {
        return (F40XL5Fw) this.AAWjF6fH;
    }

    public /* synthetic */ UI_uv0(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_uv0(kHWqQYCGQ khwqqycgq) {
        this.ADIKda = 2;
        Objects.requireNonNull(khwqqycgq);
        this.AAWjF6fH = khwqqycgq;
    }

    public UI_uv0(Context context) {
        this.ADIKda = 0;
        if (WorkMgr_UtE8I3HR0.ETXmI == null) {
            WorkMgr_UtE8I3HR0.ETXmI = new WorkMgr_UtE8I3HR0(context);
        }
        this.AAWjF6fH = WorkMgr_UtE8I3HR0.ETXmI;
        GLRender_qv0.O6GpiiET(context);
    }

    public UI_uv0(Handler handler) {
        this.ADIKda = 25;
        this.AAWjF6fH = new wQbYB0Rfh(this, handler);
    }

    public UI_uv0(g6 g6Var, zk zkVar) {
        this.ADIKda = 21;
        this.AAWjF6fH = zkVar;
        Objects.requireNonNull(g6Var);
    }

    public UI_uv0(sf sfVar) {
        Context context;
        this.ADIKda = 27;
        this.AAWjF6fH = sfVar;
        try {
            context = (Context) Pb4JcqXq.VyNX2(sfVar.nRQYckxJL());
        } catch (RemoteException | NullPointerException unused) {
            s90.l844Z();
            context = null;
        }
        if (context != null) {
            try {
                ((sf) this.AAWjF6fH).tDwmhV29(new Pb4JcqXq(new UI_ZQwKjoe6Z(context)));
            } catch (RemoteException unused2) {
                s90.l844Z();
            }
        }
    }

    public UI_uv0(Ads_al alVar, lk lkVar) {
        this.ADIKda = 29;
        this.AAWjF6fH = lkVar;
    }

    public UI_uv0(LBGuNyY lBGuNyY) {
        this.ADIKda = 11;
        Collections.synchronizedMap(new HashMap());
        this.AAWjF6fH = lBGuNyY;
    }

    public UI_uv0(Window window, View view) {
        this.ADIKda = 18;
        UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.AAWjF6fH = new B8maUi(window, ld9agrp2i, 1);
        } else if (i >= 30) {
            this.AAWjF6fH = new UI_dJdsV38(window, ld9agrp2i, 1);
        } else {
            this.AAWjF6fH = new UI_dJdsV38(window, ld9agrp2i, 0);
        }
    }

    public UI_uv0(int i) {
        this.ADIKda = i;
        switch (i) {
            case 14:
                this.AAWjF6fH = new Region();
                break;
            default:
                this.AAWjF6fH = new g6(22);
                break;
        }
    }

    public UI_uv0(Set set, SLua6ZE sLua6ZE) {
        this.ADIKda = 6;
        set.getClass();
        this.AAWjF6fH = sLua6ZE;
    }
}
