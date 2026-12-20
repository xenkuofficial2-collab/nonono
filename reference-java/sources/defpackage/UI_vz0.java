package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class UI_vz0 implements UI_nz0 {
    public final long AAWjF6fH;
    public final String ADIKda;
    public final boolean ETXmI;
    public final f11 HFMOOd6dn;
    public final boolean LyrUgTu;
    public final long QVd7WzeM;
    public final UI_t01 UgSSdblux;
    public final j01 ezDzCv6;
    public final dx0 f6rOkeW;
    public final Executor l844Z;
    public final Object pCMOplmOO = new Object();
    public final ExecutorService ul9uLJUM;
    public uJBfz2bD wZgCypW;
    public final p01 whjgU;
    public final boolean yzolvGg;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [k81] */
    public UI_vz0(dx0 dx0Var, p01 p01Var, j01 j01Var, UI_t01 t01Var, f11 f11Var, zv0 zv0Var, ExecutorService executorService) {
        this.f6rOkeW = dx0Var;
        this.whjgU = p01Var;
        this.ezDzCv6 = j01Var;
        this.ul9uLJUM = executorService;
        this.UgSSdblux = t01Var;
        this.HFMOOd6dn = f11Var;
        this.ADIKda = zv0Var.EdgpIq();
        this.AAWjF6fH = zv0Var.CaRhJh1();
        this.QVd7WzeM = zv0Var.QsFrG();
        this.ETXmI = zv0Var.w1oFEcp8();
        this.yzolvGg = zv0Var.UhKhm3qDn();
        boolean IlzY9q = zv0Var.IlzY9q();
        this.LyrUgTu = IlzY9q;
        this.l844Z = IlzY9q ? new k81(executorService) : executorService;
    }

    public final void AAWjF6fH(GLRender_NOXDWhz nOXDWhz, byte[] bArr, boolean Ads_z) {
        pfhQSRUnJ f6rOkeW = this.HFMOOd6dn.f6rOkeW(20102);
        try {
            try {
                f6rOkeW.f6rOkeW();
                synchronized (this.pCMOplmOO) {
                    this.wZgCypW = uJBfz2bD.efpUr(nOXDWhz, bArr, Ads_z);
                }
                f6rOkeW.ezDzCv6();
            } catch (l1 e) {
                e = e;
                f6rOkeW.whjgU(e);
                throw new FVZOGnye(11, "r: 2", e);
            } catch (o1 e2) {
                e = e2;
                f6rOkeW.whjgU(e);
                throw new FVZOGnye(11, "r: 2", e);
            } catch (Throwable th) {
                f6rOkeW.whjgU(th);
                throw th;
            }
        } catch (Throwable th2) {
            f6rOkeW.ezDzCv6();
            throw th2;
        }
    }

    public final void ADIKda(InputEvent inputEvent) {
        try {
            synchronized (this.pCMOplmOO) {
                try {
                    uJBfz2bD ujbfz2bd = this.wZgCypW;
                    if (ujbfz2bd != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("evt", inputEvent);
                        ((GLRender_NOXDWhz) ujbfz2bd.QVd7WzeM).nccOKIk2y(ujbfz2bd.AAWjF6fH, Optional.Ads_of(hashMap));
                    } else {
                        this.HFMOOd6dn.whjgU(20105);
                    }
                } finally {
                }
            }
        } catch (l1 | o1 e) {
            this.HFMOOd6dn.ul9uLJUM(20104, e);
        }
    }

    @Override // defpackage.UI_nz0
    public final o81 HFMOOd6dn(Context context, String str, View view) {
        return PoseTrack_fr1.IexGxNR(new UI_z60(this, context, str, view, 6), this.l844Z);
    }

    public final String QVd7WzeM(HashMap hashMap) {
        String HFMOOd6dn;
        f11 f11Var = this.HFMOOd6dn;
        try {
            f11Var.f6rOkeW(20110).f6rOkeW();
            synchronized (this.pCMOplmOO) {
                try {
                    uJBfz2bD ujbfz2bd = this.wZgCypW;
                    if (ujbfz2bd == null) {
                        f11Var.whjgU(20109);
                        HFMOOd6dn = "";
                    } else {
                        byte[] bArr = (byte[]) ((GLRender_NOXDWhz) ujbfz2bd.QVd7WzeM).nccOKIk2y(ujbfz2bd.ADIKda, Optional.Ads_of(hashMap));
                        b61 b61Var = d61.l844Z;
                        if (b61Var.whjgU != null) {
                            b61Var = new b61(b61Var.f6rOkeW, (Character) null);
                        }
                        HFMOOd6dn = b61Var.HFMOOd6dn(bArr.length, bArr);
                    }
                } finally {
                }
            }
            return HFMOOd6dn;
        } finally {
        }
    }

    @Override // defpackage.UI_nz0
    public final o81 UgSSdblux(Context context) {
        return PoseTrack_fr1.IexGxNR(new Billing_n5(this, 16, context), this.ul9uLJUM);
    }

    @Override // defpackage.UI_nz0
    public final void ezDzCv6(InputEvent inputEvent) {
        if (!this.LyrUgTu) {
            ADIKda(inputEvent);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            inputEvent = MotionEvent.obtain((MotionEvent) inputEvent);
        }
        this.l844Z.execute(new UI_ut(this, 24, inputEvent));
    }

    @Override // defpackage.UI_nz0
    public final String f6rOkeW() {
        synchronized (this.pCMOplmOO) {
            try {
                uJBfz2bD ujbfz2bd = this.wZgCypW;
                if (ujbfz2bd == null) {
                    return "3.960507516.-1";
                }
                return (String) ujbfz2bd.ETXmI;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.UI_nz0
    public final int l844Z() {
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(HashMap hashMap) {
        String str;
        Long l;
        String str2;
        pfhQSRUnJ f6rOkeW;
        String str3;
        String str4;
        String str5;
        Throwable cause;
        hashMap.put("v", this.ADIKda);
        h2YQEP h2yqep = (h2YQEP) hashMap.get("gs");
        h2YQEP h2yqep2 = (h2YQEP) hashMap.get("ai");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f11 f11Var = this.HFMOOd6dn;
        long j = -1;
        if (h2yqep != null) {
            f6rOkeW = f11Var.f6rOkeW(20107);
            try {
                try {
                    f6rOkeW.f6rOkeW();
                    g4 g4Var = (g4) h2yqep.get(this.QVd7WzeM, timeUnit);
                    if (g4Var != null) {
                        if (g4Var.hRCPsn()) {
                            h5 ZcicS = g4Var.ZcicS();
                            if (ZcicS.wDcZsq()) {
                                pm1 JDp16 = ZcicS.JDp16();
                                Charset charset = StandardCharsets.ISO_8859_1;
                                JDp16.getClass();
                                str4 = JDp16.yzolvGg() == 0 ? "" : JDp16.rj2oTU();
                            } else {
                                str4 = null;
                            }
                            try {
                                l = ZcicS.nccOKIk2y() ? Long.valueOf(ZcicS.efpUr()) : null;
                                try {
                                    str = ZcicS.wG8XtF() ? ZcicS.YjE2wtb2() : null;
                                    r9 = str4;
                                } catch (ClassCastException e) {
                                    e = e;
                                    str5 = "E";
                                    f6rOkeW.whjgU(e);
                                    f6rOkeW.ezDzCv6();
                                    String str6 = str5;
                                    str = r9;
                                    r9 = str4;
                                    str2 = str6;
                                    if (str2.equals("E")) {
                                    }
                                    hashMap.put("int", str2);
                                    if (r9 != null) {
                                    }
                                    if (l != null) {
                                    }
                                    if (str != null) {
                                    }
                                    hashMap.put("UI_gv", Long.valueOf(j));
                                } catch (InterruptedException unused) {
                                    str = null;
                                    r9 = str4;
                                    str2 = "E";
                                    Thread.currentThread().interrupt();
                                    f6rOkeW.ezDzCv6();
                                    if (str2.equals("E")) {
                                    }
                                    hashMap.put("int", str2);
                                    if (r9 != null) {
                                    }
                                    if (l != null) {
                                    }
                                    if (str != null) {
                                    }
                                    hashMap.put("UI_gv", Long.valueOf(j));
                                } catch (ExecutionException e2) {
                                    e = e2;
                                    str5 = "E";
                                    cause = e.getCause();
                                    if (cause != null) {
                                    }
                                    f6rOkeW.whjgU(e);
                                    f6rOkeW.ezDzCv6();
                                    String str62 = str5;
                                    str = r9;
                                    r9 = str4;
                                    str2 = str62;
                                    if (str2.equals("E")) {
                                    }
                                    hashMap.put("int", str2);
                                    if (r9 != null) {
                                    }
                                    if (l != null) {
                                    }
                                    if (str != null) {
                                    }
                                    hashMap.put("UI_gv", Long.valueOf(j));
                                } catch (TimeoutException unused2) {
                                    str = null;
                                    r9 = str4;
                                    str2 = "E";
                                    f11Var.whjgU(20111);
                                    f6rOkeW.ezDzCv6();
                                    if (str2.equals("E")) {
                                    }
                                    hashMap.put("int", str2);
                                    if (r9 != null) {
                                    }
                                    if (l != null) {
                                    }
                                    if (str != null) {
                                    }
                                    hashMap.put("UI_gv", Long.valueOf(j));
                                }
                            } catch (ClassCastException e3) {
                                e = e3;
                                l = null;
                            } catch (InterruptedException unused3) {
                                str = null;
                                l = null;
                            } catch (ExecutionException e4) {
                                e = e4;
                                l = null;
                            } catch (TimeoutException unused4) {
                                str = null;
                                l = null;
                            }
                        } else {
                            str = null;
                            l = null;
                        }
                        try {
                            str2 = g4Var.Kw4VCW3().length() > 1 ? g4Var.Kw4VCW3() : "E";
                        } catch (ClassCastException e5) {
                            e = e5;
                            str4 = r9;
                            r9 = str;
                            str5 = "E";
                            f6rOkeW.whjgU(e);
                            f6rOkeW.ezDzCv6();
                            String str622 = str5;
                            str = r9;
                            r9 = str4;
                            str2 = str622;
                            if (str2.equals("E")) {
                                f6rOkeW = f11Var.f6rOkeW(20108);
                                try {
                                    try {
                                        try {
                                            f6rOkeW.f6rOkeW();
                                            str3 = (String) h2yqep2.get(this.AAWjF6fH, timeUnit);
                                            if (true != PoseTrack_m6rBuRHqC.Nz1TwXGk(str3)) {
                                            }
                                        } catch (InterruptedException unused5) {
                                            Thread.currentThread().interrupt();
                                        } catch (TimeoutException unused6) {
                                            f11Var.whjgU(20112);
                                        }
                                    } catch (ClassCastException PoseTrack_e6) {
                                        f6rOkeW.whjgU(PoseTrack_e6);
                                    } catch (ExecutionException e7) {
                                        e = e7;
                                        Throwable cause2 = e.getCause();
                                        if (cause2 != null) {
                                            e = cause2;
                                        }
                                        f6rOkeW.whjgU(e);
                                    }
                                } finally {
                                }
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (InterruptedException unused7) {
                            str2 = "E";
                            Thread.currentThread().interrupt();
                            f6rOkeW.ezDzCv6();
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (ExecutionException e8) {
                            e = e8;
                            str4 = r9;
                            r9 = str;
                            str5 = "E";
                            cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            f6rOkeW.whjgU(e);
                            f6rOkeW.ezDzCv6();
                            String str6222 = str5;
                            str = r9;
                            r9 = str4;
                            str2 = str6222;
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (TimeoutException unused8) {
                            str2 = "E";
                            f11Var.whjgU(20111);
                            f6rOkeW.ezDzCv6();
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        }
                        try {
                            if (g4Var.NrZbcH()) {
                                j = g4Var.DVehOvVpO();
                            }
                        } catch (ClassCastException e9) {
                            e = e9;
                            String str7 = str2;
                            str4 = r9;
                            r9 = str;
                            str5 = str7;
                            f6rOkeW.whjgU(e);
                            f6rOkeW.ezDzCv6();
                            String str62222 = str5;
                            str = r9;
                            r9 = str4;
                            str2 = str62222;
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (InterruptedException unused9) {
                            Thread.currentThread().interrupt();
                            f6rOkeW.ezDzCv6();
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (ExecutionException e10) {
                            e = e10;
                            String str8 = str2;
                            str4 = r9;
                            r9 = str;
                            str5 = str8;
                            cause = e.getCause();
                            if (cause != null) {
                            }
                            f6rOkeW.whjgU(e);
                            f6rOkeW.ezDzCv6();
                            String str622222 = str5;
                            str = r9;
                            r9 = str4;
                            str2 = str622222;
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (TimeoutException unused10) {
                            f11Var.whjgU(20111);
                            f6rOkeW.ezDzCv6();
                            if (str2.equals("E")) {
                            }
                            hashMap.put("int", str2);
                            if (r9 != null) {
                            }
                            if (l != null) {
                            }
                            if (str != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        }
                    } else {
                        str = null;
                        l = null;
                        str2 = "E";
                    }
                } finally {
                }
            } catch (ClassCastException UI_e11) {
                e = UI_e11;
                str4 = null;
                l = null;
            } catch (InterruptedException unused11) {
                str = null;
                l = null;
            } catch (ExecutionException e12) {
                e = e12;
                str4 = null;
                l = null;
            } catch (TimeoutException unused12) {
                str = null;
                l = null;
            }
            f6rOkeW.ezDzCv6();
        } else {
            str = null;
            l = null;
            str2 = "E";
        }
        if (str2.equals("E") && h2yqep2 != null) {
            f6rOkeW = f11Var.f6rOkeW(20108);
            f6rOkeW.f6rOkeW();
            str3 = (String) h2yqep2.get(this.AAWjF6fH, timeUnit);
            if (true != PoseTrack_m6rBuRHqC.Nz1TwXGk(str3)) {
                str2 = str3;
            }
        }
        hashMap.put("int", str2);
        if (r9 != null) {
            hashMap.put("att", r9);
        }
        if (l != null) {
            hashMap.put("attts", l);
        }
        if (str != null) {
            hashMap.put("attkid", str);
        }
        hashMap.put("UI_gv", Long.valueOf(j));
    }

    @Override // defpackage.UI_nz0
    public final v71 ul9uLJUM() {
        final int i = 1;
        t71 t71Var = t71.ADIKda;
        boolean Ads_z = this.yzolvGg;
        j01 j01Var = this.ezDzCv6;
        if (Ads_z) {
            return PoseTrack_fr1.vnhhF08tq(j01Var.ezDzCv6(), new uz0(this, 1), t71Var);
        }
        v71 rj2oTU = v71.rj2oTU(j01Var.ul9uLJUM());
        dz0 dz0Var = dz0.pCMOplmOO;
        ExecutorService executorService = this.ul9uLJUM;
        final int i2 = 0;
        return PoseTrack_fr1.HyZdy(PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.jFnKp(rj2oTU, Throwable.class, dz0Var, executorService), new o71(this) { // from class: qz0
            public final /* synthetic */ UI_vz0 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.o71
            public final h2YQEP wZgCypW(Object obj) {
                int i3 = i2;
                UI_vz0 vz0Var = this.whjgU;
                switch (i3) {
                    case 0:
                        hx0 hx0Var = (hx0) obj;
                        if (hx0Var != null) {
                            dx0 dx0Var = vz0Var.f6rOkeW;
                            List YjE2wtb2 = hx0Var.YjE2wtb2();
                            synchronized (dx0Var.yzolvGg) {
                                z2 z2Var = dx0Var.K9OlLG;
                                z2Var.whjgU();
                                ((a3) z2Var.AAWjF6fH).HyZdy((in1) YjE2wtb2);
                            }
                        }
                        if (vz0Var.whjgU.f6rOkeW(hx0Var)) {
                            return PoseTrack_fr1.vnhhF08tq(vz0Var.ezDzCv6.whjgU(), new uz0(vz0Var, 0), t71.ADIKda);
                        }
                        vz0Var.HFMOOd6dn.whjgU(20103);
                        throw new FVZOGnye(1);
                    default:
                        return vz0Var.ETXmI ? PoseTrack_fr1.vnhhF08tq(vz0Var.ezDzCv6.ezDzCv6(), new uz0(vz0Var, 1), t71.ADIKda) : PoseTrack_fr1.j8bBm6Bc((Throwable) obj);
                }
            }
        }, executorService), Throwable.class, new o71(this) { // from class: qz0
            public final /* synthetic */ UI_vz0 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.o71
            public final h2YQEP wZgCypW(Object obj) {
                int i3 = i;
                UI_vz0 vz0Var = this.whjgU;
                switch (i3) {
                    case 0:
                        hx0 hx0Var = (hx0) obj;
                        if (hx0Var != null) {
                            dx0 dx0Var = vz0Var.f6rOkeW;
                            List YjE2wtb2 = hx0Var.YjE2wtb2();
                            synchronized (dx0Var.yzolvGg) {
                                z2 z2Var = dx0Var.K9OlLG;
                                z2Var.whjgU();
                                ((a3) z2Var.AAWjF6fH).HyZdy((in1) YjE2wtb2);
                            }
                        }
                        if (vz0Var.whjgU.f6rOkeW(hx0Var)) {
                            return PoseTrack_fr1.vnhhF08tq(vz0Var.ezDzCv6.whjgU(), new uz0(vz0Var, 0), t71.ADIKda);
                        }
                        vz0Var.HFMOOd6dn.whjgU(20103);
                        throw new FVZOGnye(1);
                    default:
                        return vz0Var.ETXmI ? PoseTrack_fr1.vnhhF08tq(vz0Var.ezDzCv6.ezDzCv6(), new uz0(vz0Var, 1), t71.ADIKda) : PoseTrack_fr1.j8bBm6Bc((Throwable) obj);
                }
            }
        }, t71Var);
    }

    @Override // defpackage.UI_nz0
    public final o81 whjgU(Context context, View view, Activity activity) {
        return PoseTrack_fr1.IexGxNR(new UI_z60(this, context, view, activity, 5), this.ul9uLJUM);
    }
}
