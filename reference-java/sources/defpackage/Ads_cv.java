package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class Ads_cv {
    public static Ads_cv WAs82OgJ;
    public final or1 A05T2PMh;
    public final or1 AAWjF6fH;
    public final or1 ABtCvv;
    public final or1 ADIKda;
    public final or1 BeCsUfuE;
    public final or1 CaRhJh1;
    public final or1 DVehOvVpO;
    public final or1 DeqBrqJkz;
    public final or1 ETXmI;
    public final or1 EdgpIq;
    public final pu HFMOOd6dn;
    public final or1 HyZdy;
    public final or1 ICM9sxe;
    public final or1 Iae6nVod2;
    public final qr1 IexGxNR;
    public final or1 IlzY9q;
    public final or1 JDp16;
    public final ok0 JYycKj;
    public final vu Je7HgT;
    public final or1 Jtx7w0m;
    public final or1 K54fJgGL;
    public final or1 K9OlLG;
    public final or1 KGq6Kc274;
    public final or1 Kw4VCW3;
    public final or1 LjzdkTaiR;
    public final or1 LyrUgTu;
    public final or1 M2b6zB;
    public final or1 NrZbcH;
    public final tr1 NypfFTf;
    public final or1 Nz1TwXGk;
    public final or1 O6GpiiET;
    public final or1 OOSfM96gc;
    public final or1 OR3ZV9Ue;
    public final or1 QVd7WzeM;
    public final xu QsFrG;
    public final yj0 RB9Whqf;
    public final or1 RJNeFuOXC;
    public final or1 UgSSdblux;
    public final or1 UhKhm3qDn;
    public final or1 UwABhz;
    public final or1 VIhQS3;
    public final or1 VqSO4Lt;
    public final or1 WfEYtijf;
    public final or1 Wfzx5PyIL;
    public final tu YjE2wtb2;
    public final or1 ZcicS;
    public final or1 bZnQgG;
    public final or1 efpUr;
    public final or1 ezDzCv6;
    public final mu f6rOkeW;
    public final or1 f8UnRI8;
    public final wh0 fOimT;
    public final xv hRCPsn;
    public final or1 hnbcH;
    public final or1 j8bBm6Bc;
    public final tv jFnKp;
    public final xx jaf6vzc1U;
    public final or1 jdqpC;
    public final or1 kYyJL6z;
    public final zk0 krCyMP;
    public final or1 l844Z;
    public final nu lfEweIeJ;
    public final wi0 nATouEU;
    public final yu nRQYckxJL;
    public final or1 nccOKIk2y;
    public final or1 nxY6Wnl;
    public final a9 ofb4fG;
    public final or1 oi1me3gJ;
    public final wu pCMOplmOO;
    public final or1 qKXwb9;
    public final or1 qLct9R1Ik;
    public final or1 rDKpR1;
    public final or1 rGxYDgGQl;
    public final ui0 rhcemTaC;
    public final or1 rinpGNjq6;
    public final or1 rj2oTU;
    public final or1 s58UT5AXy;
    public final gk0 tGbU5au;
    public final or1 tbvUv;
    public final or1 u7AVZt5;
    public final or1 udFZ2CUi;
    public final or1 ul9uLJUM;
    public final or1 v1apS;
    public final oi0 vMWSEP5G;
    public final or1 vm8bbaTX;
    public final or1 vnhhF08tq;
    public final or1 vw9q9qHLp;
    public final or1 w1oFEcp8;
    public final or1 wDcZsq;
    public final or1 wG8XtF;
    public final or1 wZgCypW;
    public final Ads_cv whjgU = this;
    public final or1 xBmcM;
    public final or1 y5Wb1RRUB;
    public final or1 yzolvGg;

    public Ads_cv(mu muVar, to toVar) {
        this.f6rOkeW = muVar;
        or1 f6rOkeW = or1.f6rOkeW(EffectDef_r20.ETXmI);
        this.ezDzCv6 = f6rOkeW;
        or1 f6rOkeW2 = or1.f6rOkeW(new ma0(or1.f6rOkeW(EffectDef_a21.UgSSdblux), 14));
        this.ul9uLJUM = f6rOkeW2;
        this.l844Z = or1.f6rOkeW(EffectDef_vg0.pCMOplmOO);
        or1 f6rOkeW3 = or1.f6rOkeW(new ak0(6));
        this.UgSSdblux = f6rOkeW3;
        pu puVar = new pu(muVar);
        this.HFMOOd6dn = puVar;
        int i = 5;
        tr1 f6rOkeW4 = vr1.f6rOkeW(new uu(puVar, or1.f6rOkeW(new ou(muVar, i)), 1));
        wu wuVar = new wu(muVar);
        this.pCMOplmOO = wuVar;
        int i2 = 2;
        or1 f6rOkeW5 = or1.f6rOkeW(new YKige(puVar, i2));
        this.ADIKda = f6rOkeW5;
        int i3 = 0;
        or1 f6rOkeW6 = or1.f6rOkeW(new uu(puVar, f6rOkeW5, i3));
        this.AAWjF6fH = f6rOkeW6;
        or1 f6rOkeW7 = or1.f6rOkeW(new YKige(puVar, 3));
        or1 f6rOkeW8 = or1.f6rOkeW(new YKige(puVar, i3));
        this.QVd7WzeM = f6rOkeW8;
        or1 f6rOkeW9 = or1.f6rOkeW(new fp(f6rOkeW4, new ei6MKI(puVar, wuVar, f6rOkeW6, f6rOkeW7, f6rOkeW8, 0), puVar, 11));
        this.ETXmI = f6rOkeW9;
        or1 f6rOkeW10 = or1.f6rOkeW(new v40(f6rOkeW9, 21));
        this.yzolvGg = f6rOkeW10;
        or1 f6rOkeW11 = or1.f6rOkeW(EffectDef_IbZHUkiv.UgSSdblux);
        this.LyrUgTu = f6rOkeW11;
        this.wZgCypW = or1.f6rOkeW(new ju(f6rOkeW11, f6rOkeW10, i3));
        or1 f6rOkeW12 = or1.f6rOkeW(new p4(puVar, wuVar, i2));
        this.K9OlLG = f6rOkeW12;
        YKige yKige = new YKige(puVar, i);
        or1 f6rOkeW13 = or1.f6rOkeW(EffectDef_mkhcLAB.ADIKda);
        this.VqSO4Lt = f6rOkeW13;
        or1 f6rOkeW14 = or1.f6rOkeW(new UI_op(yKige, f6rOkeW13, 19));
        this.qLct9R1Ik = f6rOkeW14;
        or1 f6rOkeW15 = or1.f6rOkeW(new n2(f6rOkeW14, 3));
        this.rj2oTU = f6rOkeW15;
        or1 f6rOkeW16 = or1.f6rOkeW(new MLInfer_p40(24));
        this.rGxYDgGQl = f6rOkeW16;
        ou ouVar = new ou(muVar, 2);
        or1 f6rOkeW17 = or1.f6rOkeW(new a9(5));
        this.O6GpiiET = f6rOkeW17;
        or1 f6rOkeW18 = or1.f6rOkeW(new ju(f6rOkeW17, f6rOkeW9, 9));
        or1 f6rOkeW19 = or1.f6rOkeW(EffectDef_q6Jrxn.UgSSdblux);
        this.v1apS = f6rOkeW19;
        int i4 = 1;
        or1 f6rOkeW20 = or1.f6rOkeW(new n2(f6rOkeW19, i4));
        int i5 = ur1.ezDzCv6;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(f6rOkeW20);
        g10 g10Var = new g10(new ur1(list, arrayList), 17);
        or1 f6rOkeW21 = or1.f6rOkeW(new ju(f6rOkeW11, f6rOkeW2, i4));
        this.LjzdkTaiR = f6rOkeW21;
        or1 f6rOkeW22 = or1.f6rOkeW(new h3(puVar, wuVar, f6rOkeW13, f6rOkeW21));
        this.kYyJL6z = f6rOkeW22;
        or1 f6rOkeW23 = or1.f6rOkeW(new fb0(f6rOkeW, puVar, ouVar, f6rOkeW14, f6rOkeW2, f6rOkeW18, wuVar, g10Var, f6rOkeW22));
        this.u7AVZt5 = f6rOkeW23;
        or1 f6rOkeW24 = or1.f6rOkeW(new a9(10));
        this.nccOKIk2y = f6rOkeW24;
        or1 f6rOkeW25 = or1.f6rOkeW(new MLInfer_p40(11));
        this.efpUr = f6rOkeW25;
        or1 f6rOkeW26 = or1.f6rOkeW(new p4(puVar, wuVar, 1));
        or1 f6rOkeW27 = or1.f6rOkeW(new YKige(puVar, 7));
        or1 f6rOkeW28 = or1.f6rOkeW(new YKige(puVar, 6));
        or1 f6rOkeW29 = or1.f6rOkeW(new ju(f6rOkeW23, f6rOkeW13, 10));
        or1 f6rOkeW30 = or1.f6rOkeW(new fp(puVar, ouVar, f6rOkeW26, 12));
        this.wG8XtF = f6rOkeW30;
        tu tuVar = new tu(puVar);
        this.YjE2wtb2 = tuVar;
        or1 f6rOkeW31 = or1.f6rOkeW(new e60(f6rOkeW26, f6rOkeW27, f6rOkeW28, puVar, wuVar, f6rOkeW29, f6rOkeW30, tuVar));
        this.wDcZsq = f6rOkeW31;
        ou ouVar2 = new ou(muVar, 3);
        or1 f6rOkeW32 = or1.f6rOkeW(new h00(puVar, f6rOkeW22, wuVar));
        this.JDp16 = f6rOkeW32;
        or1 f6rOkeW33 = or1.f6rOkeW(new YKige(puVar, 8));
        int i6 = 2;
        or1 f6rOkeW34 = or1.f6rOkeW(new a9(i6));
        this.rDKpR1 = f6rOkeW34;
        nu nuVar = new nu(f6rOkeW34);
        this.lfEweIeJ = nuVar;
        this.j8bBm6Bc = or1.f6rOkeW(new wv(puVar, wuVar, f6rOkeW14, f6rOkeW15, f6rOkeW16, f6rOkeW23, f6rOkeW24, f6rOkeW25, f6rOkeW31, ouVar2, f6rOkeW22, yKige, f6rOkeW32, f6rOkeW10, or1.f6rOkeW(new h3(f6rOkeW33, f6rOkeW10, puVar, nuVar, 12))));
        or1 f6rOkeW35 = or1.f6rOkeW(new ma0(f6rOkeW2, 15));
        uu uuVar = new uu(puVar, f6rOkeW10);
        or1 f6rOkeW36 = or1.f6rOkeW(new h3((pr1) nuVar, f6rOkeW2, (tr1) uuVar, f6rOkeW3, 2));
        or1 f6rOkeW37 = or1.f6rOkeW(new e60(puVar, wuVar, f6rOkeW2, f6rOkeW35, yKige, f6rOkeW3, f6rOkeW36, uuVar));
        this.Nz1TwXGk = or1.f6rOkeW(new ju(or1.f6rOkeW(new h3(f6rOkeW37, (pr1) uuVar, (pr1) puVar, f6rOkeW3, 17)), or1.f6rOkeW(new tw(f6rOkeW37, uuVar, puVar, f6rOkeW3, f6rOkeW36, nuVar)), 14));
        qr1 f6rOkeW38 = qr1.f6rOkeW(this);
        this.IexGxNR = f6rOkeW38;
        int i7 = 4;
        or1 f6rOkeW39 = or1.f6rOkeW(new ju(or1.f6rOkeW(new ou(muVar, i7)), or1.f6rOkeW(new ou(muVar, 0)), i6));
        this.BeCsUfuE = f6rOkeW39;
        tv tvVar = new tv(toVar);
        this.jFnKp = tvVar;
        or1 f6rOkeW40 = or1.f6rOkeW(new YKige(puVar, 9));
        this.HyZdy = f6rOkeW40;
        or1 f6rOkeW41 = or1.f6rOkeW(EffectDef_ts0.VqSO4Lt);
        or1 f6rOkeW42 = or1.f6rOkeW(new ma0(f6rOkeW40, 16));
        this.DeqBrqJkz = f6rOkeW42;
        or1 f6rOkeW43 = or1.f6rOkeW(new tw(puVar, f6rOkeW41, f6rOkeW4, f6rOkeW42, f6rOkeW22, f6rOkeW21));
        this.nxY6Wnl = f6rOkeW43;
        or1 f6rOkeW44 = or1.f6rOkeW(new h3((pr1) puVar, f6rOkeW40, f6rOkeW4, f6rOkeW10, 13));
        this.vnhhF08tq = f6rOkeW44;
        or1 f6rOkeW45 = or1.f6rOkeW(new ma0(f6rOkeW39, 12));
        this.udFZ2CUi = f6rOkeW45;
        tr1 f6rOkeW46 = vr1.f6rOkeW(EffectDef_uz.K9OlLG);
        this.NypfFTf = f6rOkeW46;
        or1 f6rOkeW47 = or1.f6rOkeW(new n2(or1.f6rOkeW(new UI_zx(puVar, f6rOkeW, f6rOkeW39, wuVar, tvVar, f6rOkeW40, f6rOkeW43, f6rOkeW10, f6rOkeW44, f6rOkeW45, f6rOkeW46)), i7));
        this.w1oFEcp8 = f6rOkeW47;
        or1 f6rOkeW48 = or1.f6rOkeW(new uu(puVar, f6rOkeW9, 3));
        or1 f6rOkeW49 = or1.f6rOkeW(new p4(puVar, wuVar, 0));
        this.UhKhm3qDn = or1.f6rOkeW(new kTs7NyUru(f6rOkeW38, puVar, f6rOkeW39, f6rOkeW47, f6rOkeW2, f6rOkeW9, f6rOkeW43, wuVar, new h3(f6rOkeW2, f6rOkeW48, f6rOkeW49, f6rOkeW9, 1), f6rOkeW45, f6rOkeW48, f6rOkeW49));
        this.EdgpIq = or1.f6rOkeW(new ma0(f6rOkeW9, 19));
        this.ABtCvv = or1.f6rOkeW(EffectDef_t4.ETXmI);
        int Ads_i8 = 1;
        this.A05T2PMh = or1.f6rOkeW(new YKige(puVar, Ads_i8));
        int UI_i9 = 23;
        int i10 = 15;
        ju juVar = new ju(or1.f6rOkeW(new v5(UI_i9, new ou(muVar, Ads_i8))), or1.f6rOkeW(new v40(f6rOkeW10, 9)), i10);
        int i11 = 17;
        this.VIhQS3 = or1.f6rOkeW(new v5(i11, juVar));
        this.Je7HgT = new vu(f6rOkeW38);
        this.nRQYckxJL = new yu(puVar, f6rOkeW22);
        this.vm8bbaTX = or1.f6rOkeW(EffectDef_merbN6e.jFnKp);
        this.QsFrG = new xu(f6rOkeW34);
        this.CaRhJh1 = or1.f6rOkeW(new v40(f6rOkeW3, 22));
        this.rinpGNjq6 = or1.f6rOkeW(new fp(new fp(puVar, f6rOkeW12, f6rOkeW7, 27), f6rOkeW3, f6rOkeW10, i11));
        this.oi1me3gJ = or1.f6rOkeW(EffectDef_IbZHUkiv.HFMOOd6dn);
        gk0 gk0Var = new gk0(f6rOkeW5, f6rOkeW6, puVar);
        this.tGbU5au = gk0Var;
        this.M2b6zB = or1.f6rOkeW(new fp(gk0Var, f6rOkeW3, f6rOkeW10, UI_i9));
        this.WfEYtijf = or1.f6rOkeW(EffectDef_merbN6e.HyZdy);
        wi0 wi0Var = new wi0(puVar);
        this.nATouEU = wi0Var;
        this.OR3ZV9Ue = or1.f6rOkeW(new fp(wi0Var, f6rOkeW3, f6rOkeW10, 21));
        ok0 ok0Var = new ok0(puVar, wuVar, tuVar);
        this.JYycKj = ok0Var;
        this.RJNeFuOXC = or1.f6rOkeW(new fp(ok0Var, f6rOkeW3, f6rOkeW10, 24));
        zk0 zk0Var = new zk0(puVar);
        this.krCyMP = zk0Var;
        this.IlzY9q = or1.f6rOkeW(new fp(zk0Var, f6rOkeW3, f6rOkeW10, 25));
        this.bZnQgG = or1.f6rOkeW(new fp(new YKige(puVar, 10), f6rOkeW3, f6rOkeW10, i10));
        int i12 = 12;
        this.ICM9sxe = or1.f6rOkeW(new ju(f6rOkeW3, f6rOkeW10, i12));
        this.tbvUv = or1.f6rOkeW(ModelVideoImportPipeline.ETXmI);
        this.y5Wb1RRUB = or1.f6rOkeW(new ju(f6rOkeW3, f6rOkeW10, 13));
        oi0 oi0Var = new oi0(f6rOkeW34);
        this.vMWSEP5G = oi0Var;
        this.K54fJgGL = or1.f6rOkeW(new fp(oi0Var, f6rOkeW3, f6rOkeW10, 19));
        wh0 wh0Var = new wh0(puVar);
        this.fOimT = wh0Var;
        this.Jtx7w0m = or1.f6rOkeW(new fp(wh0Var, f6rOkeW3, f6rOkeW10, 18));
        ui0 ui0Var = new ui0(wuVar);
        this.rhcemTaC = ui0Var;
        this.qKXwb9 = or1.f6rOkeW(new fp(ui0Var, f6rOkeW3, f6rOkeW10, 20));
        or1 f6rOkeW50 = or1.f6rOkeW(new a9(4));
        this.hnbcH = f6rOkeW50;
        yj0 yj0Var = new yj0(puVar, f6rOkeW50);
        this.RB9Whqf = yj0Var;
        this.Kw4VCW3 = or1.f6rOkeW(new fp(yj0Var, f6rOkeW3, f6rOkeW10, 22));
        this.NrZbcH = or1.f6rOkeW(EffectDef_dw.VqSO4Lt);
        this.DVehOvVpO = or1.f6rOkeW(new ou(muVar, 6));
        this.KGq6Kc274 = or1.f6rOkeW(new fp(new YKige(puVar, 11), f6rOkeW3, f6rOkeW10, 16));
        this.hRCPsn = new xv(puVar);
        this.ZcicS = or1.f6rOkeW(EffectDef_yk.UgSSdblux);
        this.vw9q9qHLp = or1.f6rOkeW(Timeline_lw0.UgSSdblux);
        this.OOSfM96gc = or1.f6rOkeW(new n2(f6rOkeW14, 2));
        this.ofb4fG = new a9(8);
        this.Wfzx5PyIL = or1.f6rOkeW(new h00(puVar, wuVar, f6rOkeW22));
        this.jaf6vzc1U = new xx(f6rOkeW2, f6rOkeW3, f6rOkeW10);
        this.s58UT5AXy = or1.f6rOkeW(EffectDef_dw.qLct9R1Ik);
        this.f8UnRI8 = or1.f6rOkeW(EffectDef_uz.VqSO4Lt);
        this.UwABhz = or1.f6rOkeW(new YKige(puVar, 4));
        this.Iae6nVod2 = or1.f6rOkeW(new v40(f6rOkeW10, 5));
        this.jdqpC = or1.f6rOkeW(ModelVideoImportPipeline.QVd7WzeM);
        this.xBmcM = or1.f6rOkeW(new YKige(puVar, i12));
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x007a A[Catch: all -> 0x011d, TRY_ENTER, TryCatch #1 {all -> 0x011d, blocks: (B:4:0x0005, B:9:0x000b, B:11:0x0029, B:14:0x0034, B:15:0x0044, B:18:0x0086, B:20:0x009f, B:21:0x00a5, B:23:0x00db, B:25:0x00f7, B:27:0x00ff, B:30:0x0106, B:32:0x010e, B:34:0x0112, B:35:0x0120, B:37:0x016f, B:39:0x017f, B:41:0x0193, B:42:0x01be, B:44:0x01ce, B:47:0x01df, B:49:0x01f4, B:51:0x01fc, B:55:0x0201, B:56:0x0206, B:58:0x0209, B:60:0x0233, B:62:0x0243, B:64:0x0272, B:67:0x027c, B:68:0x028f, B:70:0x02a1, B:71:0x02cb, B:76:0x01a1, B:78:0x01b1, B:80:0x006c, B:86:0x0072, B:84:0x007a), top: B:3:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Ads_cv f6rOkeW(Context context, pj pjVar, int i) {
        hj0 liteSdkVersion;
        Ads_cv cvVar;
        jq jqVar;
        SharedPreferences sharedPreferences;
        synchronized (Ads_cv.class) {
            try {
                Ads_cv cvVar2 = WAs82OgJ;
                if (cvVar2 != null) {
                    return cvVar2;
                }
                h32 h32Var = h32.YjE2wtb2;
                h32Var.QVd7WzeM.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                PoseTrack_tc.f6rOkeW(context);
                int i2 = 0;
                if (((Boolean) ud.l844Z.udFZ2CUi()).booleanValue() && (sharedPreferences = context.getSharedPreferences("admob", 0)) != null) {
                    sharedPreferences.edit().putInt("init_without_write", PoseTrack_hIZMnwM.j8bBm6Bc(context, "init_without_write") + 1).commit();
                }
                UI_un0 j8bBm6Bc = UI_un0.j8bBm6Bc(context);
                boolean UgSSdblux = UI_d22.UgSSdblux((Context) j8bBm6Bc.AAWjF6fH);
                vQk05GH vqk05gh = new vQk05GH(ModuleDescriptor.MODULE_VERSION, i, 0, true, UgSSdblux);
                l4jguub9i l4jguub9iVar = null;
                if (((Boolean) be.ezDzCv6.udFZ2CUi()).booleanValue()) {
                    gx gxVar = (gx) j8bBm6Bc.QVd7WzeM;
                    if (gxVar != null) {
                        try {
                            liteSdkVersion = gxVar.getLiteSdkVersion();
                        } catch (RemoteException unused) {
                        }
                        if (liteSdkVersion != null) {
                            vqk05gh = new vQk05GH(ModuleDescriptor.MODULE_VERSION, liteSdkVersion.AAWjF6fH, 0, true, UgSSdblux);
                        }
                    }
                    liteSdkVersion = null;
                    if (liteSdkVersion != null) {
                    }
                }
                j8bBm6Bc.Nz1TwXGk(pjVar);
                mu muVar = new mu();
                muVar.f6rOkeW = vqk05gh;
                muVar.ul9uLJUM = new WeakReference(context);
                muVar.whjgU = context.getApplicationContext() != null ? context.getApplicationContext() : context;
                muVar.ezDzCv6 = currentTimeMillis;
                mu muVar2 = new mu();
                muVar2.f6rOkeW = muVar.f6rOkeW;
                muVar2.whjgU = muVar.whjgU;
                muVar2.ul9uLJUM = muVar.ul9uLJUM;
                muVar2.ezDzCv6 = muVar.ezDzCv6;
                Ads_cv cvVar3 = new Ads_cv(muVar2, new to(3));
                qc qcVar = PoseTrack_tc.D8X9FKl;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    hq hqVar = h32Var.l844Z;
                    jq jqVar2 = kq.f6rOkeW;
                    Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                    hqVar.f6rOkeW(jqVar2, (da0) cvVar3.yzolvGg.ul9uLJUM(), context);
                    hq hqVar2 = h32Var.l844Z;
                    if (hqVar2.ul9uLJUM.get() && hqVar2.UgSSdblux >= 0 && hqVar2.HFMOOd6dn >= 0 && hqVar2.l844Z.compareAndSet(false, true) && (jqVar = hqVar2.f6rOkeW) != null) {
                        jqVar.f6rOkeW(new Net_uc(10, hqVar2));
                    }
                }
                ((fc0) cvVar3.K9OlLG.ul9uLJUM()).f6rOkeW();
                ((iu) cvVar3.wZgCypW.ul9uLJUM()).f6rOkeW(context, vqk05gh);
                h32Var.pCMOplmOO.whjgU(context, vqk05gh, (da0) cvVar3.yzolvGg.ul9uLJUM());
                h32Var.AAWjF6fH.LyrUgTu(context);
                h32Var.ezDzCv6.wG8XtF(context);
                h32Var.ezDzCv6.YjE2wtb2(context);
                EffectDef_FnJjO.kYyJL6z(context);
                h32Var.HFMOOd6dn.UgSSdblux(context);
                h32Var.nccOKIk2y.f6rOkeW(context);
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.dJwVW)).booleanValue()) {
                    String str = (String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kKMXOGsie);
                    if (!str.isEmpty()) {
                        if (Arrays.asList(str.split(",")).contains(context.getPackageName())) {
                            ((x80) cvVar3.VIhQS3.ul9uLJUM()).f6rOkeW(h32Var.HFMOOd6dn);
                        }
                    }
                } else if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.F0MdPqD)).booleanValue()) {
                    ((x80) cvVar3.VIhQS3.ul9uLJUM()).f6rOkeW(h32Var.HFMOOd6dn);
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.WKGzlHT)).booleanValue()) {
                    vbdRqQ9rg vbdrqq9rg = (vbdRqQ9rg) cvVar3.QVd7WzeM.ul9uLJUM();
                    AtomicBoolean atomicBoolean = vbdrqq9rg.whjgU;
                    if (!atomicBoolean.get()) {
                        int i3 = vbdrqq9rg.f6rOkeW.getSharedPreferences("admob", 0).getInt("advertised_memory_tier", 0);
                        l4jguub9i[] values = l4jguub9i.values();
                        int length = values.length;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            l4jguub9i l4jguub9iVar2 = values[i2];
                            if (l4jguub9iVar2.ADIKda == i3) {
                                l4jguub9iVar = l4jguub9iVar2;
                                break;
                            }
                            i2++;
                        }
                        if (l4jguub9iVar != null) {
                            vbdrqq9rg.ezDzCv6.set(l4jguub9iVar);
                        }
                        atomicBoolean.set(true);
                    }
                }
                ((fl) cvVar3.A05T2PMh.ul9uLJUM()).f6rOkeW();
                Graphics_hp.AAWjF6fH(context);
                h32Var.u7AVZt5.l844Z = (da0) cvVar3.yzolvGg.ul9uLJUM();
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue()) {
                    if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Dvw0y)).booleanValue()) {
                        ja jaVar = new ja(new JFQRMx(context, 9));
                        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(new rd0(context), 24, (jq) cvVar3.l844Z.ul9uLJUM());
                        try {
                            utE8I3HR0.qLct9R1Ik(new GLRender_NOXDWhz(new UI_SfPYoFu(context, vqk05gh, jaVar, utE8I3HR0), h32Var.pCMOplmOO.HFMOOd6dn().rGxYDgGQl()));
                        } catch (Exception e) {
                            String valueOf = String.valueOf(e.getMessage());
                            int i4 = s90.whjgU;
                            s90.ul9uLJUM("Error in offline signals database startup: ".concat(valueOf));
                        }
                    }
                }
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.kppSbArm)).booleanValue()) {
                    Context context2 = cvVar3.f6rOkeW.whjgU;
                    Graphics_ucfY3hUbt.lfEweIeJ(context2);
                    jq jqVar3 = kq.f6rOkeW;
                    Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                    cvVar = cvVar3;
                    jqVar3.execute(new UI_n50(8, new Net_M1A8Hm7(12, cvVar, context2, jqVar3, false)));
                } else {
                    cvVar = cvVar3;
                }
                WAs82OgJ = cvVar;
                return cvVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final lp0 ezDzCv6() {
        return (lp0) this.kYyJL6z.ul9uLJUM();
    }

    public final Executor whjgU() {
        return (Executor) this.ezDzCv6.ul9uLJUM();
    }
}
