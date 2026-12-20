package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.os.Trace;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.style.LayerStyleManager;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class GLRender_Yh9SB1 {
    public final LinkedHashMap A05T2PMh;
    public UI_ld9AgrP2i AAWjF6fH;
    public volatile eLrpWci2 ABtCvv;
    public GLRender_JSgGb7 ADIKda;
    public volatile long BeCsUfuE;
    public int CaRhJh1;
    public volatile long DVehOvVpO;
    public volatile rji1AGQ3U DeqBrqJkz;
    public UI_uv0 ETXmI;
    public volatile int EdgpIq;
    public volatile boolean GzHHoVv;
    public GLRender_co48WC HFMOOd6dn;
    public volatile GLRender_Bf9bOH HyZdy;
    public int ICM9sxe;
    public int Iae6nVod2;
    public int IexGxNR;
    public int IlzY9q;
    public volatile OeH2scV0n JDp16;
    public boolean JYycKj;
    public final LinkedHashMap Je7HgT;
    public long Jtx7w0m;
    public long K54fJgGL;
    public volatile int K9OlLG;
    public volatile long KGq6Kc274;
    public volatile long Kw4VCW3;
    public volatile long LjzdkTaiR;
    public GLRender_OJUnVTXYQ LyrUgTu;
    public final HashSet M2b6zB;
    public long MknLd6D;
    public long NrZbcH;
    public volatile Graphics_LOUczobE NypfFTf;
    public long Nz1TwXGk;
    public volatile int O6GpiiET;
    public final int[] OOSfM96gc;
    public int OR3ZV9Ue;
    public GLRender_qv0 QVd7WzeM;
    public int QsFrG;
    public long RB9Whqf;
    public int RJNeFuOXC;
    public sf5P1PBnt SVzd8;
    public GLRender_lntaN UgSSdblux;
    public volatile wGMl1V UhKhm3qDn;
    public long UwABhz;
    public final WorkMgr_kKz4q VIhQS3;
    public volatile float VqSO4Lt;
    public long WAs82OgJ;
    public boolean WfEYtijf;
    public long Wfzx5PyIL;
    public volatile boolean YjE2wtb2;
    public int ZcicS;
    public int bZnQgG;
    public long efpUr;
    public final tw5kSC8X ezDzCv6;
    public final GLRender_iAknp f6rOkeW;
    public boolean f8UnRI8;
    public long fOimT;
    public volatile boolean hRCPsn;
    public int hnbcH;
    public int j8bBm6Bc;
    public volatile int jFnKp;
    public Rpx5juwcg jaf6vzc1U;
    public long jdqpC;
    public volatile wGMl1V kYyJL6z;
    public int kpJ6UDC;
    public int krCyMP;
    public GLRender_GX4rmNf l844Z;
    public int lfEweIeJ;
    public long mGCpGuKJ;
    public boolean nATouEU;
    public boolean nRQYckxJL;
    public int nccOKIk2y;
    public volatile boolean nxY6Wnl;
    public long ofb4fG;
    public int oi1me3gJ;
    public GLRender_QLRQuka pCMOplmOO;
    public int pKfbhz1;
    public long qKXwb9;
    public volatile long qLct9R1Ik;
    public int rDKpR1;
    public volatile long rGxYDgGQl;
    public long rhcemTaC;
    public int rinpGNjq6;
    public volatile long rj2oTU;
    public int s58UT5AXy;
    public final JAvXTOIr7 tDwmhV29;
    public final ArrayList tGbU5au;
    public long tbvUv;
    public volatile boolean u7AVZt5;
    public volatile int udFZ2CUi;
    public gRCyGQy ul9uLJUM;
    public volatile long v1apS;
    public long vMWSEP5G;
    public int vm8bbaTX;
    public volatile Graphics_HFC7p vnhhF08tq;
    public long vw9q9qHLp;
    public volatile Rpx5juwcg w1oFEcp8;
    public volatile boolean wDcZsq;
    public volatile boolean wG8XtF;
    public volatile int wZgCypW;
    public final xuhRWx0Hg whjgU;
    public long xBmcM;
    public long y5Wb1RRUB;
    public igY21M yzolvGg;

    public GLRender_Yh9SB1(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xuhRWx0Hg xuhrwx0hg, tw5kSC8X tw5ksc8x, xPgZWIjS xpgzwijs) {
        iaknp.getClass();
        this.f6rOkeW = iaknp;
        this.whjgU = xuhrwx0hg;
        this.ezDzCv6 = tw5ksc8x;
        this.VqSO4Lt = 1.0f;
        this.O6GpiiET = 30;
        this.v1apS = -1L;
        this.LjzdkTaiR = -1L;
        this.BeCsUfuE = 100663296L;
        this.jFnKp = 600;
        this.DeqBrqJkz = rji1AGQ3U.ADIKda;
        this.udFZ2CUi = 256;
        this.A05T2PMh = new LinkedHashMap(32, 0.75f, true);
        this.VIhQS3 = new WorkMgr_kKz4q(5);
        this.Je7HgT = new LinkedHashMap(64);
        this.oi1me3gJ = -1;
        this.tGbU5au = new ArrayList(4);
        this.M2b6zB = new HashSet();
        this.vMWSEP5G = Long.MIN_VALUE;
        new HashMap();
        this.rhcemTaC = Long.MIN_VALUE;
        this.OOSfM96gc = new int[V52WZf.wZgCypW.l844Z()];
        this.ofb4fG = -1L;
        this.Wfzx5PyIL = -1L;
        this.jdqpC = -1L;
        this.xBmcM = Long.MIN_VALUE;
        this.SVzd8 = sf5P1PBnt.ADIKda;
        this.tDwmhV29 = new JAvXTOIr7();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x031d A[LOOP:2: B:77:0x0317->B:79:0x031d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x034b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ETXmI(GLRender_Yh9SB1 yh9SB1, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        GLRender_JSgGb7 jSgGb7;
        long j3;
        HashMap hashMap;
        HashMap hashMap2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        xuhRWx0Hg xuhrwx0hg;
        long j4;
        xuhRWx0Hg xuhrwx0hg2;
        List list2;
        bGT0H10G bgt0h10g;
        HashMap hashMap3;
        HashMap hashMap4;
        xuhRWx0Hg xuhrwx0hg3;
        LinkedHashMap linkedHashMap2;
        GLRender_qv0 qv0Var;
        GLRender_JSgGb7 jSgGb72;
        List list3;
        Map map5;
        Map map6;
        List list4;
        GLRender_qcMlACWN qcmlacwn;
        PquFic3D pquFic3D;
        GLRender_JSgGb7 nccOKIk2y = yh9SB1.nccOKIk2y();
        list.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        xuhRWx0Hg xuhrwx0hg4 = nccOKIk2y.ezDzCv6;
        LinkedHashMap linkedHashMap3 = xuhrwx0hg4.ZcicS;
        HashMap hashMap5 = xuhrwx0hg4.OOSfM96gc;
        HashMap hashMap6 = xuhrwx0hg4.vw9q9qHLp;
        long j5 = xuhrwx0hg4.ofb4fG;
        nccOKIk2y.ezDzCv6.ZcicS = new LinkedHashMap();
        nccOKIk2y.ezDzCv6.OOSfM96gc = new HashMap();
        HashMap hashMap7 = new HashMap();
        xuhRWx0Hg xuhrwx0hg5 = nccOKIk2y.ezDzCv6;
        xuhrwx0hg5.vw9q9qHLp = hashMap7;
        xuhrwx0hg5.ofb4fG = j;
        if (xuhrwx0hg5.Nz1TwXGk == 0 && (pquFic3D = (qcmlacwn = (GLRender_qcMlACWN) nccOKIk2y.ETXmI.ADIKda).Je7HgT) != null) {
            int i = qcmlacwn.vm8bbaTX + 1;
            qcmlacwn.vm8bbaTX = i;
            if (i > 2) {
                pquFic3D.ezDzCv6();
                qcmlacwn.Je7HgT = null;
            }
        }
        try {
            xuhrwx0hg = nccOKIk2y.ezDzCv6;
            j4 = xuhrwx0hg.Je7HgT;
            xuhrwx0hg.Je7HgT = j;
        } catch (Throwable th) {
            th = th;
            jSgGb7 = nccOKIk2y;
            j3 = j5;
            hashMap = hashMap5;
            hashMap2 = hashMap6;
            linkedHashMap = linkedHashMap3;
        }
        try {
            List vm8bbaTX = EffectDef_r20.vm8bbaTX(PoseTrack_hIZMnwM.u7AVZt5(list, j, xuhrwx0hg.wZgCypW));
            Map v1apS = GLRender_JSgGb7.v1apS(vm8bbaTX, map3);
            nccOKIk2y.ul9uLJUM.AAWjF6fH = Timeline_vOY1MgJ.LyrUgTu(vm8bbaTX);
            try {
                ixiNe ul9uLJUM = nccOKIk2y.ezDzCv6.ul9uLJUM(vm8bbaTX, map, j, j2, map2);
                try {
                    xuhRWx0Hg xuhrwx0hg6 = nccOKIk2y.ezDzCv6;
                    xuhrwx0hg6.whjgU = ul9uLJUM;
                    if (xuhrwx0hg6.Nz1TwXGk == 0) {
                        xuhrwx0hg6.krCyMP = ul9uLJUM;
                    }
                    if (nccOKIk2y.ezDzCv6.M2b6zB == null) {
                        list2 = vm8bbaTX;
                        bgt0h10g = EffectDef_p54LN8d.vm8bbaTX(list2, j, j2, map2, nccOKIk2y.ezDzCv6.wZgCypW);
                    } else {
                        list2 = vm8bbaTX;
                        bgt0h10g = null;
                    }
                    xuhRWx0Hg xuhrwx0hg7 = nccOKIk2y.ezDzCv6;
                    xuhrwx0hg7.WfEYtijf = null;
                    nccOKIk2y.YjE2wtb2 = list2;
                    if (!((HashMap) xuhrwx0hg7.Wfzx5PyIL.AAWjF6fH).isEmpty()) {
                        Collection values = ((HashMap) nccOKIk2y.ezDzCv6.Wfzx5PyIL.AAWjF6fH).values();
                        values.getClass();
                        Iterator it2 = values.iterator();
                        while (it2.hasNext()) {
                            ((LinkedHashMap) it2.next()).clear();
                        }
                    }
                    bGT0H10G bgt0h10g2 = bgt0h10g;
                    jSgGb7 = nccOKIk2y;
                    Map map7 = v1apS;
                    try {
                        Analytics_xm kYyJL6z = jSgGb7.kYyJL6z(j, j2, list2, map, map2, map7, map4);
                        List list5 = (List) kYyJL6z.AAWjF6fH;
                        Map map8 = (Map) kYyJL6z.QVd7WzeM;
                        jSgGb7.ezDzCv6.WfEYtijf = jSgGb7.WfEYtijf(bgt0h10g2, list5, map8);
                        try {
                            jSgGb7.UgSSdblux.BeCsUfuE(fArr, j, j2, list5, map8, map2, map7, map4);
                            jSgGb7 = jSgGb7;
                            List<NNs2qiH1> sUIDbO = jSgGb7.sUIDbO(j, j2, list5, map8, map2, map7, map4);
                            jSgGb7.ezDzCv6.EdgpIq = sUIDbO.isEmpty();
                            for (NNs2qiH1 nNs2qiH1 : sUIDbO) {
                                try {
                                    try {
                                        if ((nNs2qiH1.ul9uLJUM == null || nNs2qiH1.f6rOkeW()) ? false : true) {
                                            hashMap3 = hashMap5;
                                            hashMap4 = hashMap6;
                                            xuhrwx0hg3 = xuhrwx0hg;
                                        } else {
                                            if (nNs2qiH1.f6rOkeW()) {
                                                try {
                                                    qv0Var = jSgGb7.ETXmI;
                                                    GLRender_JSgGb7 jSgGb73 = jSgGb7;
                                                    try {
                                                        list3 = nNs2qiH1.ul9uLJUM;
                                                        list3.getClass();
                                                        map5 = map8;
                                                        map6 = map7;
                                                        jSgGb72 = jSgGb73;
                                                        list4 = list5;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        jSgGb72 = jSgGb73;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    hashMap = hashMap5;
                                                    hashMap2 = hashMap6;
                                                    xuhrwx0hg2 = xuhrwx0hg;
                                                    linkedHashMap = linkedHashMap3;
                                                    j4 = j4;
                                                    j3 = j5;
                                                    try {
                                                        xuhrwx0hg2.Je7HgT = j4;
                                                        throw th;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        Collection<GLRender_Ua1erJ78> values2 = jSgGb7.ezDzCv6.ZcicS.values();
                                                        values2.getClass();
                                                        for (GLRender_Ua1erJ78 ua1erJ78 : values2) {
                                                            PquFic3D kYyJL6z2 = ((GLRender_qcMlACWN) jSgGb7.ETXmI.ADIKda).kYyJL6z();
                                                            ua1erJ78.getClass();
                                                            kYyJL6z2.pCMOplmOO(ua1erJ78);
                                                        }
                                                        Collection values3 = jSgGb7.ezDzCv6.vw9q9qHLp.values();
                                                        values3.getClass();
                                                        it = values3.iterator();
                                                        while (it.hasNext()) {
                                                            Iterator it3 = ((Map) it.next()).values().iterator();
                                                            while (it3.hasNext()) {
                                                                ((GLRender_qcMlACWN) jSgGb7.ETXmI.ADIKda).kYyJL6z().pCMOplmOO((GLRender_Ua1erJ78) it3.next());
                                                            }
                                                        }
                                                        xuhRWx0Hg xuhrwx0hg8 = jSgGb7.ezDzCv6;
                                                        linkedHashMap.getClass();
                                                        xuhrwx0hg8.ZcicS = linkedHashMap;
                                                        xuhRWx0Hg xuhrwx0hg9 = jSgGb7.ezDzCv6;
                                                        hashMap.getClass();
                                                        xuhrwx0hg9.OOSfM96gc = hashMap;
                                                        xuhRWx0Hg xuhrwx0hg10 = jSgGb7.ezDzCv6;
                                                        hashMap2.getClass();
                                                        xuhrwx0hg10.vw9q9qHLp = hashMap2;
                                                        jSgGb7.ezDzCv6.ofb4fG = j3;
                                                        throw th;
                                                    }
                                                }
                                                try {
                                                    qv0Var.LyrUgTu(list3, fArr, j, j2, list4, map5, map2, map6, map4);
                                                    list5 = list4;
                                                    map8 = map5;
                                                    map7 = map6;
                                                    hashMap3 = hashMap5;
                                                    hashMap4 = hashMap6;
                                                    xuhrwx0hg3 = xuhrwx0hg;
                                                    linkedHashMap2 = linkedHashMap3;
                                                    jSgGb7 = jSgGb72;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    hashMap = hashMap5;
                                                    hashMap2 = hashMap6;
                                                    xuhrwx0hg2 = xuhrwx0hg;
                                                    linkedHashMap = linkedHashMap3;
                                                    jSgGb7 = jSgGb72;
                                                    j4 = j4;
                                                    j3 = j5;
                                                    xuhrwx0hg2.Je7HgT = j4;
                                                    throw th;
                                                }
                                            } else {
                                                GLRender_JSgGb7 jSgGb74 = jSgGb7;
                                                try {
                                                    wrznDVW wrzndvw = nNs2qiH1.f6rOkeW;
                                                    boolean Ads_z = wrzndvw.ul9uLJUM instanceof WqvhZ9;
                                                    xuhRWx0Hg xuhrwx0hg11 = xuhrwx0hg;
                                                    List list6 = nNs2qiH1.whjgU;
                                                    if (Ads_z) {
                                                        xuhrwx0hg3 = xuhrwx0hg11;
                                                        Map map9 = map8;
                                                        hashMap3 = hashMap5;
                                                        hashMap4 = hashMap6;
                                                        jSgGb7 = jSgGb74;
                                                        Map map10 = map7;
                                                        List list7 = list5;
                                                        try {
                                                            jSgGb7.IexGxNR(wrzndvw, 0, fArr, j, j2, list7, map9, map2, map10, map4, list6);
                                                            list5 = list7;
                                                            map8 = map9;
                                                            map7 = map10;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            hashMap = hashMap3;
                                                            hashMap2 = hashMap4;
                                                            linkedHashMap = linkedHashMap3;
                                                            j4 = j4;
                                                            j3 = j5;
                                                            xuhrwx0hg2 = xuhrwx0hg3;
                                                            xuhrwx0hg2.Je7HgT = j4;
                                                            throw th;
                                                        }
                                                    } else {
                                                        xuhrwx0hg3 = xuhrwx0hg11;
                                                        hashMap3 = hashMap5;
                                                        hashMap4 = hashMap6;
                                                        jSgGb7 = jSgGb74;
                                                        try {
                                                            List list8 = list5;
                                                            Map map11 = map7;
                                                            linkedHashMap2 = linkedHashMap3;
                                                            Map map12 = map8;
                                                            try {
                                                                jSgGb7.nRQYckxJL(wrzndvw, fArr, j, j2, list8, map12, map2, map11, -1L, -1, map4, list6, nNs2qiH1.ezDzCv6);
                                                                list5 = list8;
                                                                map8 = map12;
                                                                map7 = map11;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                hashMap = hashMap3;
                                                                hashMap2 = hashMap4;
                                                                linkedHashMap = linkedHashMap2;
                                                                j4 = j4;
                                                                j3 = j5;
                                                                xuhrwx0hg2 = xuhrwx0hg3;
                                                                xuhrwx0hg2.Je7HgT = j4;
                                                                throw th;
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            linkedHashMap2 = linkedHashMap3;
                                                            hashMap = hashMap3;
                                                            hashMap2 = hashMap4;
                                                            linkedHashMap = linkedHashMap2;
                                                            j4 = j4;
                                                            j3 = j5;
                                                            xuhrwx0hg2 = xuhrwx0hg3;
                                                            xuhrwx0hg2.Je7HgT = j4;
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    hashMap3 = hashMap5;
                                                    hashMap4 = hashMap6;
                                                    xuhrwx0hg3 = xuhrwx0hg;
                                                    linkedHashMap2 = linkedHashMap3;
                                                    jSgGb7 = jSgGb74;
                                                }
                                            }
                                            hashMap5 = hashMap3;
                                            hashMap6 = hashMap4;
                                            linkedHashMap3 = linkedHashMap2;
                                            xuhrwx0hg = xuhrwx0hg3;
                                        }
                                        linkedHashMap2 = linkedHashMap3;
                                        hashMap5 = hashMap3;
                                        hashMap6 = hashMap4;
                                        linkedHashMap3 = linkedHashMap2;
                                        xuhrwx0hg = xuhrwx0hg3;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        hashMap3 = hashMap5;
                                        hashMap4 = hashMap6;
                                        xuhrwx0hg3 = xuhrwx0hg;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    hashMap3 = hashMap5;
                                    hashMap4 = hashMap6;
                                    xuhrwx0hg3 = xuhrwx0hg;
                                }
                            }
                            HashMap hashMap8 = hashMap5;
                            HashMap hashMap9 = hashMap6;
                            LinkedHashMap linkedHashMap4 = linkedHashMap3;
                            try {
                                xuhrwx0hg.Je7HgT = j4;
                                Collection<GLRender_Ua1erJ78> values4 = jSgGb7.ezDzCv6.ZcicS.values();
                                values4.getClass();
                                for (GLRender_Ua1erJ78 ua1erJ782 : values4) {
                                    PquFic3D kYyJL6z3 = ((GLRender_qcMlACWN) jSgGb7.ETXmI.ADIKda).kYyJL6z();
                                    ua1erJ782.getClass();
                                    kYyJL6z3.pCMOplmOO(ua1erJ782);
                                }
                                Collection values5 = jSgGb7.ezDzCv6.vw9q9qHLp.values();
                                values5.getClass();
                                Iterator it4 = values5.iterator();
                                while (it4.hasNext()) {
                                    Iterator it5 = ((Map) it4.next()).values().iterator();
                                    while (it5.hasNext()) {
                                        ((GLRender_qcMlACWN) jSgGb7.ETXmI.ADIKda).kYyJL6z().pCMOplmOO((GLRender_Ua1erJ78) it5.next());
                                    }
                                }
                                xuhRWx0Hg xuhrwx0hg12 = jSgGb7.ezDzCv6;
                                linkedHashMap4.getClass();
                                xuhrwx0hg12.ZcicS = linkedHashMap4;
                                xuhRWx0Hg xuhrwx0hg13 = jSgGb7.ezDzCv6;
                                hashMap8.getClass();
                                xuhrwx0hg13.OOSfM96gc = hashMap8;
                                xuhRWx0Hg xuhrwx0hg14 = jSgGb7.ezDzCv6;
                                hashMap9.getClass();
                                xuhrwx0hg14.vw9q9qHLp = hashMap9;
                                jSgGb7.ezDzCv6.ofb4fG = j5;
                            } catch (Throwable th12) {
                                th = th12;
                                hashMap = hashMap8;
                                hashMap2 = hashMap9;
                                linkedHashMap = linkedHashMap4;
                                j3 = j5;
                                Collection<GLRender_Ua1erJ78> values22 = jSgGb7.ezDzCv6.ZcicS.values();
                                values22.getClass();
                                while (r3.hasNext()) {
                                }
                                Collection values32 = jSgGb7.ezDzCv6.vw9q9qHLp.values();
                                values32.getClass();
                                it = values32.iterator();
                                while (it.hasNext()) {
                                }
                                xuhRWx0Hg xuhrwx0hg82 = jSgGb7.ezDzCv6;
                                linkedHashMap.getClass();
                                xuhrwx0hg82.ZcicS = linkedHashMap;
                                xuhRWx0Hg xuhrwx0hg92 = jSgGb7.ezDzCv6;
                                hashMap.getClass();
                                xuhrwx0hg92.OOSfM96gc = hashMap;
                                xuhRWx0Hg xuhrwx0hg102 = jSgGb7.ezDzCv6;
                                hashMap2.getClass();
                                xuhrwx0hg102.vw9q9qHLp = hashMap2;
                                jSgGb7.ezDzCv6.ofb4fG = j3;
                                throw th;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            jSgGb7 = jSgGb7;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    jSgGb7 = nccOKIk2y;
                    j3 = j5;
                    hashMap = hashMap5;
                    hashMap2 = hashMap6;
                    xuhrwx0hg2 = xuhrwx0hg;
                    linkedHashMap = linkedHashMap3;
                    j4 = j4;
                }
            } catch (Throwable th16) {
                th = th16;
                j4 = j4;
                jSgGb7 = nccOKIk2y;
                j3 = j5;
                hashMap = hashMap5;
                hashMap2 = hashMap6;
                xuhrwx0hg2 = xuhrwx0hg;
                linkedHashMap = linkedHashMap3;
                xuhrwx0hg2.Je7HgT = j4;
                throw th;
            }
        } catch (Throwable th17) {
            th = th17;
        }
    }

    public static void oi1me3gJ(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (((Number) ((Map.Entry) obj).getValue()).longValue() >= 1048576) {
                arrayList.add(obj);
            }
        }
        BVWVeKmIb.RB9Whqf(BVWVeKmIb.pKfbhz1(arrayList, new Z7Ehm3(13)), " ", null, null, new PoseTrack_ySJ5HDW(11), 30);
    }

    public final void A05T2PMh(long j, int i, int i2) {
        this.A05T2PMh.remove(Long.valueOf(j));
        sAkN1kFKd sakn1kfkd = (sAkN1kFKd) this.Je7HgT.get(Long.valueOf(j));
        if (sakn1kfkd != null) {
            sakn1kfkd.f6rOkeW = i;
            sakn1kfkd.whjgU = this.K9OlLG;
            sakn1kfkd.ezDzCv6 = i2;
            return;
        }
        if (this.Je7HgT.size() >= 4096) {
            Set keySet = this.Je7HgT.keySet();
            keySet.getClass();
            Long l = (Long) BVWVeKmIb.fOimT(keySet);
            if (l != null) {
            }
        }
        LinkedHashMap linkedHashMap = this.Je7HgT;
        Long valueOf = Long.valueOf(j);
        int i3 = this.K9OlLG;
        sAkN1kFKd sakn1kfkd2 = new sAkN1kFKd();
        sakn1kfkd2.f6rOkeW = i;
        sakn1kfkd2.whjgU = i3;
        sakn1kfkd2.ezDzCv6 = i2;
        linkedHashMap.put(valueOf, sakn1kfkd2);
    }

    public final int AAWjF6fH(Yq3eB yq3eB) {
        JAvXTOIr7 jAvXTOIr7 = this.tDwmhV29;
        if (yq3eB == null) {
            Integer num = (Integer) (jAvXTOIr7.isEmpty() ? null : jAvXTOIr7.removeFirst());
            if (num != null) {
                return num.intValue();
            }
            return LjzdkTaiR().pCMOplmOO(this.vm8bbaTX, this.QsFrG, null, "frameCache");
        }
        int i = yq3eB.f6rOkeW;
        WorkMgr_kKz4q kkz4q = this.VIhQS3;
        nbqLHb nbqlhb = (nbqLHb) ((HashMap) kkz4q.QVd7WzeM).get(Integer.valueOf(i));
        if ((nbqlhb != null ? nbqlhb.whjgU : 1) > 1) {
            EdgpIq(i);
            Integer num2 = (Integer) (jAvXTOIr7.isEmpty() ? null : jAvXTOIr7.removeFirst());
            if (num2 != null) {
                return num2.intValue();
            }
            return LjzdkTaiR().pCMOplmOO(this.vm8bbaTX, this.QsFrG, null, "frameCache");
        }
        HashMap hashMap = (HashMap) kkz4q.AAWjF6fH;
        nbqLHb nbqlhb2 = (nbqLHb) ((HashMap) kkz4q.QVd7WzeM).remove(Integer.valueOf(i));
        if (nbqlhb2 != null) {
            long j = nbqlhb2.f6rOkeW;
            int i2 = nbqlhb2.whjgU;
            if (i2 > 1) {
                MLInfer_w0AmcI.UgSSdblux(lwH0w.yzolvGg("unregister Ads_of a shared texture (", " held ", i, "x)", i2));
                return 0;
            }
            Integer num3 = (Integer) hashMap.get(Long.valueOf(j));
            if (num3 != null && num3.intValue() == i) {
                hashMap.remove(Long.valueOf(j));
            }
        }
        return i;
    }

    public final void ABtCvv() {
        ((GLRender_qcMlACWN) JDp16().AAWjF6fH).NypfFTf();
    }

    public final void ADIKda() {
        Collection values = this.A05T2PMh.values();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Yq3eB) it.next()).f6rOkeW));
        }
        Iterator it2 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList)).iterator();
        while (it2.hasNext()) {
            QVd7WzeM(new int[]{((Number) it2.next()).intValue()});
        }
        this.A05T2PMh.clear();
        WorkMgr_kKz4q kkz4q = this.VIhQS3;
        ((HashMap) kkz4q.AAWjF6fH).clear();
        ((HashMap) kkz4q.QVd7WzeM).clear();
        this.Je7HgT.clear();
        Iterator it3 = this.tDwmhV29.iterator();
        while (it3.hasNext()) {
            QVd7WzeM(new int[]{((Number) it3.next()).intValue()});
        }
        this.tDwmhV29.clear();
        this.RJNeFuOXC = 0;
        this.oi1me3gJ = -1;
        this.tbvUv = 0L;
        this.y5Wb1RRUB = 0L;
        this.f8UnRI8 = true;
        Graphics_LOUczobE lOUczobE = this.NypfFTf;
        if (lOUczobE != null) {
            lOUczobE.invoke(iSrlW8ZYG.ADIKda);
        }
    }

    public final boolean BeCsUfuE(long j) {
        if (this.v1apS < 0) {
            return false;
        }
        LinkedHashMap linkedHashMap = this.A05T2PMh;
        long j2 = this.whjgU.v1apS;
        Yq3eB yq3eB = (Yq3eB) linkedHashMap.get(Long.valueOf((j + j2) / j2));
        return yq3eB != null && yq3eB.ezDzCv6 && yq3eB.ul9uLJUM == this.K9OlLG;
    }

    public final void CaRhJh1(int i) {
        this.whjgU.UgSSdblux = i;
    }

    public final void DeqBrqJkz(long j, V52WZf v52WZf, boolean Ads_z) {
        if (this.kYyJL6z == null) {
            return;
        }
        long j2 = this.Wfzx5PyIL;
        if (j2 >= 0 && j < j2) {
            rj2oTU();
        }
        this.Wfzx5PyIL = j;
        int[] iArr = this.OOSfM96gc;
        int ordinal = v52WZf.ordinal();
        iArr[ordinal] = iArr[ordinal] + 1;
        if (v52WZf.ordinal() < 2 || this.ofb4fG >= 0) {
            return;
        }
        this.ofb4fG = j;
    }

    public final void EdgpIq(int i) {
        if (i == 0) {
            return;
        }
        WorkMgr_kKz4q kkz4q = this.VIhQS3;
        HashMap hashMap = (HashMap) kkz4q.AAWjF6fH;
        HashMap hashMap2 = (HashMap) kkz4q.QVd7WzeM;
        nbqLHb nbqlhb = (nbqLHb) hashMap2.get(Integer.valueOf(i));
        if (nbqlhb != null) {
            long j = nbqlhb.f6rOkeW;
            int i2 = nbqlhb.whjgU - 1;
            nbqlhb.whjgU = i2;
            if (i2 > 0) {
                return;
            }
            hashMap2.remove(Integer.valueOf(i));
            Integer num = (Integer) hashMap.get(Long.valueOf(j));
            if (num != null && num.intValue() == i) {
                hashMap.remove(Long.valueOf(j));
            }
        }
        if (i == this.RJNeFuOXC) {
            this.RJNeFuOXC = 0;
        }
        JAvXTOIr7 jAvXTOIr7 = this.tDwmhV29;
        if (jAvXTOIr7.QVd7WzeM < 6) {
            jAvXTOIr7.addLast(Integer.valueOf(i));
        } else {
            QVd7WzeM(new int[]{i});
        }
    }

    public final Bitmap HFMOOd6dn(int i, int i2) {
        int i3;
        int i4;
        GLRender_DoSOwRon doSOwRon = YjE2wtb2().UgSSdblux;
        if (doSOwRon != null && i != 0 && this.whjgU.hRCPsn != 0 && (i3 = this.vm8bbaTX) > 0 && (i4 = this.QsFrG) > 0) {
            float f = i2;
            int max = Math.max(i3, i4);
            if (max < 1) {
                max = 1;
            }
            float f2 = f / max;
            int i5 = this.vm8bbaTX;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (i5 * f2), 1, i5);
            int i6 = this.QsFrG;
            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) (i6 * f2), 1, i6);
            int i7 = this.IlzY9q;
            if (i7 == 0 || this.bZnQgG != Nz1TwXGk || this.ICM9sxe != Nz1TwXGk2) {
                if (i7 != 0) {
                    QVd7WzeM(new int[]{i7});
                }
                this.IlzY9q = LjzdkTaiR().pCMOplmOO(Nz1TwXGk, Nz1TwXGk2, null, "thumb");
                this.bZnQgG = Nz1TwXGk;
                this.ICM9sxe = Nz1TwXGk2;
            }
            this.f6rOkeW.getClass();
            boolean glIsEnabled = GLES20.glIsEnabled(3042);
            this.f6rOkeW.getClass();
            GLES20.glDisable(3042);
            GLRender_iAknp.ul9uLJUM(this.f6rOkeW, this.whjgU.hRCPsn);
            GLRender_iAknp.wZgCypW(this.f6rOkeW, this.IlzY9q);
            this.f6rOkeW.getClass();
            GLES20.glViewport(0, 0, Nz1TwXGk, Nz1TwXGk2);
            LjzdkTaiR().ezDzCv6(doSOwRon, 3553, i, this.whjgU.nccOKIk2y, LjzdkTaiR().AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 0);
            ByteBuffer w1oFEcp8 = EffectDef_vg0.w1oFEcp8(Nz1TwXGk * Nz1TwXGk2 * 4);
            this.f6rOkeW.getClass();
            GLES20.glReadPixels(0, 0, Nz1TwXGk, Nz1TwXGk2, 6408, 5121, w1oFEcp8);
            GLRender_iAknp.ul9uLJUM(this.f6rOkeW, 0);
            if (glIsEnabled) {
                this.f6rOkeW.getClass();
                GLES20.glEnable(3042);
            }
            if (GLES20.glGetError() == 0) {
                long j = LjzdkTaiR().ADIKda;
                w1oFEcp8.rewind();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(Nz1TwXGk, Nz1TwXGk2, config);
                createBitmap.getClass();
                createBitmap.copyPixelsFromBuffer(w1oFEcp8);
                Bitmap createBitmap2 = Bitmap.createBitmap(Nz1TwXGk, Nz1TwXGk2, config);
                createBitmap2.getClass();
                Canvas canvas = new Canvas(createBitmap2);
                canvas.drawColor((int) j, PorterDuff.Mode.SRC);
                canvas.scale(1.0f, -1.0f, Nz1TwXGk / 2.0f, Nz1TwXGk2 / 2.0f);
                canvas.drawBitmap(createBitmap, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (Paint) null);
                createBitmap.recycle();
                return createBitmap2;
            }
        }
        return null;
    }

    public final int HyZdy(long j, List list) {
        lfMxK lfEweIeJ;
        GLRender_qv0 efpUr = efpUr();
        list.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) efpUr.ADIKda;
        RBMrQ CaRhJh1 = qcmlacwn.CaRhJh1(j, false);
        int intValue = CaRhJh1 != null ? ((Number) CaRhJh1.ETXmI.getValue()).intValue() : 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if ((wrzndvw.ul9uLJUM instanceof uPkbNEF) && (lfEweIeJ = qcmlacwn.lfEweIeJ(wrzndvw, j)) != null) {
                intValue = lfEweIeJ.whjgU(new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2047), qcmlacwn.rDKpR1().vnhhF08tq(lfEweIeJ.f6rOkeW), j) + (intValue * 31);
            }
        }
        return intValue;
    }

    public final void IexGxNR(RuntimeException runtimeException) {
        jsGAsd.f6rOkeW(runtimeException);
        UhKhm3qDn();
        int i = this.ZcicS;
        this.ZcicS = i + 1;
        if (i > 4) {
            i = 4;
        }
        long j = 1000 << i;
        if (j > 16000) {
            j = 16000;
        }
        this.vw9q9qHLp = SystemClock.uptimeMillis() + j;
        vm8bbaTX(j);
    }

    public final UI_ld9AgrP2i JDp16() {
        UI_ld9AgrP2i ld9agrp2i = this.AAWjF6fH;
        if (ld9agrp2i != null) {
            return ld9agrp2i;
        }
        EffectDef_kpF3wsvz.IlzY9q("video");
        throw null;
    }

    public final void Je7HgT() {
        long j;
        Collection values = this.A05T2PMh.values();
        int i = 0;
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator it = values.iterator();
            while (it.hasNext()) {
                if (((Yq3eB) it.next()).ezDzCv6 && (i = i + 1) < 0) {
                    oq9Xze3p.VIhQS3();
                    throw null;
                }
            }
        }
        int size = this.Je7HgT.size() + i;
        if (size == this.oi1me3gJ) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - this.MknLd6D < 250) {
            if (this.GzHHoVv) {
                return;
            }
            this.GzHHoVv = true;
            this.ezDzCv6.ezDzCv6(250L, new Y0PHfW(this, 1));
            return;
        }
        this.MknLd6D = uptimeMillis;
        this.oi1me3gJ = size;
        Graphics_LOUczobE lOUczobE = this.NypfFTf;
        if (lOUczobE == null) {
            return;
        }
        Set<Map.Entry> entrySet = this.A05T2PMh.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            Long l = ((Yq3eB) entry.getValue()).ezDzCv6 ? (Long) entry.getKey() : null;
            if (l != null) {
                arrayList.add(l);
            }
        }
        Set keySet = this.Je7HgT.keySet();
        keySet.getClass();
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.UwABhz(keySet, arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = kpJ6UDC.iterator();
        long j2 = Long.MIN_VALUE;
        long j3 = Long.MIN_VALUE;
        long j4 = Long.MIN_VALUE;
        while (it2.hasNext()) {
            long longValue = ((Number) it2.next()).longValue();
            if (j3 == j2) {
                j = j2;
            } else if (longValue - j4 <= 2) {
                j4 = longValue;
            } else {
                j = j2;
                long j5 = this.whjgU.v1apS;
                arrayList2.add(new wGMl1V(j3 * j5, (j4 + 1) * j5));
            }
            j3 = longValue;
            j4 = j3;
            j2 = j;
        }
        if (j3 != j2) {
            long j6 = this.whjgU.v1apS;
            arrayList2.add(new wGMl1V(j3 * j6, (j4 + 1) * j6));
        }
        lOUczobE.invoke(arrayList2);
    }

    public final Map K9OlLG(List list, List list2, Map map, long j) {
        m9fuUr m9fuur;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        GLRender_JSgGb7 nccOKIk2y = nccOKIk2y();
        list.getClass();
        list2.getClass();
        map.getClass();
        if (list.size() < 2) {
            nccOKIk2y.ezDzCv6.rGxYDgGQl = null;
            nccOKIk2y.ezDzCv6.O6GpiiET = null;
            nccOKIk2y.ezDzCv6.fOimT = null;
            nccOKIk2y.ezDzCv6.Jtx7w0m = null;
            return lQieKsISC;
        }
        xJ46S0Zd xj46s0zd = (xJ46S0Zd) BVWVeKmIb.K54fJgGL(list);
        xJ46S0Zd xj46s0zd2 = (xJ46S0Zd) BVWVeKmIb.Kw4VCW3(list);
        nccOKIk2y.ezDzCv6.O6GpiiET = new DataModel_yluye(Long.valueOf(xj46s0zd.f6rOkeW), Long.valueOf(xj46s0zd2.f6rOkeW));
        nccOKIk2y.ezDzCv6.fOimT = xj46s0zd.ezDzCv6;
        nccOKIk2y.ezDzCv6.Jtx7w0m = xj46s0zd2.ezDzCv6;
        ixiNe ul9uLJUM = nccOKIk2y.ezDzCv6.ul9uLJUM(list2, xj46s0zd.whjgU, xj46s0zd.f6rOkeW, j, map);
        ixiNe ul9uLJUM2 = nccOKIk2y.ezDzCv6.ul9uLJUM(list2, xj46s0zd2.whjgU, xj46s0zd2.f6rOkeW, j, map);
        nccOKIk2y.ezDzCv6.rGxYDgGQl = ul9uLJUM.equals(ul9uLJUM2) ? null : new DataModel_yluye(ul9uLJUM, ul9uLJUM2);
        boolean ADIKda = Timeline_vOY1MgJ.ADIKda(list2);
        Map map2 = xj46s0zd.whjgU;
        if (ADIKda) {
            map2 = (Map) Timeline_vOY1MgJ.Je7HgT(list2, map2, nccOKIk2y.DVehOvVpO(list2, map2, lQieKsISC)).QVd7WzeM;
        }
        Map map3 = xj46s0zd2.whjgU;
        if (ADIKda) {
            map3 = (Map) Timeline_vOY1MgJ.Je7HgT(list2, map3, nccOKIk2y.DVehOvVpO(list2, map3, lQieKsISC)).QVd7WzeM;
        }
        Set<String> jFnKp = Timeline_vOY1MgJ.jFnKp(list2, nccOKIk2y.ezDzCv6.VqSO4Lt);
        ArrayList arrayList = new ArrayList();
        for (String str : jFnKp) {
            m9fuUr m9fuur2 = (m9fuUr) map2.get(str);
            DataModel_yluye yluyeVar = (m9fuur2 == null || (m9fuur = (m9fuUr) map3.get(str)) == null) ? null : new DataModel_yluye(str, new DataModel_yluye(m9fuur2, m9fuur));
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList);
    }

    public final GLRender_GX4rmNf LjzdkTaiR() {
        GLRender_GX4rmNf gX4rmNf = this.l844Z;
        if (gX4rmNf != null) {
            return gX4rmNf;
        }
        EffectDef_kpF3wsvz.IlzY9q("drawing");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x013c, code lost:
    
        r34 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0296, code lost:
    
        r0 = r13;
        r23 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x01ae, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0261 A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:20:0x0124, B:22:0x012c, B:24:0x0130, B:74:0x0147, B:78:0x0159, B:80:0x0175, B:82:0x0181, B:84:0x0191, B:87:0x0197, B:89:0x019d, B:90:0x01a9, B:92:0x01a0, B:94:0x01a4, B:95:0x01a7, B:97:0x01b3, B:100:0x01c6, B:102:0x01e7, B:118:0x01fe, B:119:0x0204, B:109:0x0205, B:120:0x0218, B:121:0x0223, B:124:0x023b, B:127:0x0243, B:130:0x0250, B:145:0x025a, B:141:0x028e, B:132:0x0261, B:137:0x0274, B:149:0x01dd), top: B:19:0x0124 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void LyrUgTu(Rpx5juwcg rpx5juwcg, long j) {
        long j2;
        int i;
        Pd4ELsId pd4ELsId;
        long j3;
        int i2;
        long uptimeMillis;
        Rpx5juwcg rpx5juwcg2;
        Rpx5juwcg rpx5juwcg3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        int i3;
        YAxeHcn2 yAxeHcn2;
        int ordinal;
        int i4;
        long j9;
        Pd4ELsId pd4ELsId2 = Pd4ELsId.ADIKda;
        Pd4ELsId pd4ELsId3 = Pd4ELsId.QVd7WzeM;
        JDp16().ETXmI();
        xIoW1C xiow1c = this.whjgU.f6rOkeW;
        long j10 = this.whjgU.oi1me3gJ;
        List list = this.whjgU.K9OlLG;
        pCMOplmOO(this.whjgU.rinpGNjq6, j10, list);
        VqSO4Lt(xiow1c);
        int[] udFZ2CUi = Graphics_yhKfRoIU.udFZ2CUi(xiow1c.f6rOkeW(), LjzdkTaiR().QVd7WzeM, LjzdkTaiR().ETXmI);
        dLG4I dlg4i = this.whjgU.LyrUgTu;
        if (dlg4i == null || !this.nRQYckxJL || this.CaRhJh1 <= 0) {
            this.f6rOkeW.getClass();
            GLES20.glClearColor(0.059f, 0.059f, 0.059f, 1.0f);
            this.f6rOkeW.getClass();
            GLES20.glClear(16384);
            ul9uLJUM(this.RJNeFuOXC, udFZ2CUi);
            vm8bbaTX(32L);
            return;
        }
        int i5 = xiow1c.ezDzCv6;
        if (i5 < 1) {
            i5 = 1;
        }
        long j11 = i5;
        long round = Math.round((rpx5juwcg.ADIKda * j11) / 1000.0d);
        long j12 = j10;
        long max = Math.max(round, Math.round((rpx5juwcg.AAWjF6fH * j11) / 1000.0d));
        int i6 = (this.K9OlLG * 31) + this.rinpGNjq6;
        if (rpx5juwcg != this.jaf6vzc1U) {
            this.jaf6vzc1U = rpx5juwcg;
            this.jdqpC = -1L;
            this.kpJ6UDC = 0;
            this.f8UnRI8 = true;
        }
        if (this.f8UnRI8 || i6 != this.s58UT5AXy) {
            this.f8UnRI8 = false;
            this.s58UT5AXy = i6;
            this.UwABhz = round;
            this.Iae6nVod2 = 0;
            this.xBmcM = Long.MIN_VALUE;
            GLRender_Bf9bOH bf9bOH = this.HyZdy;
            int i7 = this.CaRhJh1;
            if (bf9bOH != null) {
                long j13 = this.vm8bbaTX * this.QsFrG * 4;
                int UgSSdblux = this.tDwmhV29.QVd7WzeM + UgSSdblux();
                long longValue = ((Number) bf9bOH.f6rOkeW()).longValue();
                if (i7 <= 0 || j13 <= 0) {
                    i7 = i7;
                } else {
                    long j14 = UgSSdblux * j13;
                    if (longValue < 0) {
                        longValue = 0;
                    }
                    i7 = (int) EffectDef_p54LN8d.BeCsUfuE(((longValue / 2) + j14) / j13, Math.min(8, i7), i7);
                }
            }
            this.pKfbhz1 = i7;
            int min = Math.min(i7, this.CaRhJh1);
            if (min != this.EdgpIq) {
                this.EdgpIq = min;
                eLrpWci2 elrpwci2 = this.ABtCvv;
                if (elrpwci2 != null) {
                    elrpwci2.invoke(Integer.valueOf(min));
                }
            }
        }
        float[] y5Wb1RRUB = Graphics_yhKfRoIU.y5Wb1RRUB(xiow1c.f6rOkeW, xiow1c.whjgU);
        long j15 = rpx5juwcg.AAWjF6fH;
        this.whjgU.s58UT5AXy = true;
        int Ads_i8 = 0;
        while (true) {
            List list2 = list;
            try {
                if (this.UwABhz > max) {
                    break;
                }
                int UI_i9 = Ads_i8 + 1;
                if (Ads_i8 > 0 && SystemClock.uptimeMillis() - j >= 48) {
                    break;
                }
                long j16 = round;
                long j17 = this.UwABhz;
                long j18 = j16;
                j4 = j15;
                long floor = (long) Math.floor(((j17 * 1000.0d) / (i5 < 1 ? 1 : i5)) + 0.5d);
                long j19 = floor / this.whjgU.v1apS;
                if (this.A05T2PMh.get(Long.valueOf(j19)) != null || this.Je7HgT.containsKey(Long.valueOf(j19))) {
                    j5 = j17;
                } else {
                    j5 = j17;
                    if (UgSSdblux() >= Math.min(this.pKfbhz1, this.CaRhJh1) && !qLct9R1Ik()) {
                        int i10 = this.pKfbhz1;
                        int i11 = this.CaRhJh1;
                        this.SVzd8 = i10 < i11 ? sf5P1PBnt.AAWjF6fH : i11 >= this.jFnKp ? sf5P1PBnt.QVd7WzeM : sf5P1PBnt.ADIKda;
                        j2 = floor;
                        pd4ELsId = pd4ELsId3;
                    }
                }
                try {
                    j6 = j19;
                    i4 = i5;
                    j9 = j12;
                    j8 = j5;
                    i3 = 1;
                } catch (RuntimeException e) {
                    e = e;
                    j6 = j19;
                    j7 = j12;
                    list = list2;
                    j8 = j5;
                    i3 = 1;
                }
                try {
                    yAxeHcn2 = w1oFEcp8(j8, i4, j9, list2, this.whjgU.QsFrG, this.whjgU.CaRhJh1, dlg4i, y5Wb1RRUB);
                    i5 = i4;
                    j7 = j9;
                    list = list2;
                } catch (RuntimeException e2) {
                    e = e2;
                    i5 = i4;
                    j7 = j9;
                    list = list2;
                    HashSet hashSet = jsGAsd.f6rOkeW;
                    jsGAsd.f6rOkeW(e);
                    UhKhm3qDn();
                    yAxeHcn2 = YAxeHcn2.ETXmI;
                    ordinal = yAxeHcn2.ordinal();
                    if (ordinal != 0) {
                    }
                    long j20 = j6;
                    int i12 = i3;
                    j12 = j7;
                    Yq3eB yq3eB = (Yq3eB) this.A05T2PMh.get(Long.valueOf(j20));
                    if (yAxeHcn2 != YAxeHcn2.AAWjF6fH) {
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (this.xBmcM != j8) {
                    }
                    vm8bbaTX(32L);
                    pd4ELsId = pd4ELsId2;
                    i = i12;
                    j2 = j4;
                    if (pd4ELsId == pd4ELsId2) {
                    }
                    this.f6rOkeW.getClass();
                    GLES20.glClearColor(0.059f, 0.059f, 0.059f, 1.0f);
                    this.f6rOkeW.getClass();
                    GLES20.glClear(16384);
                    j3 = this.jdqpC;
                    if (j3 >= 0) {
                    }
                    ul9uLJUM(i2, udFZ2CUi);
                    uptimeMillis = SystemClock.uptimeMillis();
                    int i13 = (int) ((max - j18) + 1);
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (this.UwABhz - j18), 0, i13);
                    if (pd4ELsId == pd4ELsId2) {
                    }
                    this.mGCpGuKJ = uptimeMillis;
                    if (pd4ELsId == pd4ELsId3) {
                    }
                    rpx5juwcg2 = rpx5juwcg;
                    Pd4ELsId pd4ELsId4 = pd4ELsId;
                    pd4ELsId = pd4ELsId4;
                    ((Graphics_EP5YqZ) rpx5juwcg2.QVd7WzeM).invoke(new U8xC5s(rpx5juwcg2.ADIKda, rpx5juwcg2.AAWjF6fH, Nz1TwXGk, i13, pd4ELsId4, j2, this.Iae6nVod2, r26, r26 != null ? Math.min(this.pKfbhz1, this.CaRhJh1) : 0));
                    if (pd4ELsId == pd4ELsId2) {
                    }
                }
                ordinal = yAxeHcn2.ordinal();
                if (ordinal != 0 || ordinal == i3) {
                    long j202 = j6;
                    int i122 = i3;
                    j12 = j7;
                    Yq3eB yq3eB2 = (Yq3eB) this.A05T2PMh.get(Long.valueOf(j202));
                    if (yAxeHcn2 != YAxeHcn2.AAWjF6fH || (yq3eB2 != null && !yq3eB2.ezDzCv6)) {
                        long uptimeMillis22 = SystemClock.uptimeMillis();
                        if (this.xBmcM != j8) {
                            if (uptimeMillis22 - this.WAs82OgJ <= (Timeline_vOY1MgJ.LyrUgTu(list) ? 60000L : 3000L)) {
                                break;
                            }
                            this.Iae6nVod2++;
                            this.UwABhz++;
                            this.xBmcM = Long.MIN_VALUE;
                            Ads_i8 = UI_i9;
                            round = j18;
                            j15 = j4;
                        } else {
                            this.xBmcM = j8;
                            this.WAs82OgJ = uptimeMillis22;
                            break;
                        }
                    }
                    this.jdqpC = j202;
                    this.UwABhz++;
                    this.xBmcM = Long.MIN_VALUE;
                    Ads_i8 = UI_i9;
                    round = j18;
                    j15 = j4;
                } else {
                    if (ordinal == 2) {
                        this.jdqpC = j6;
                        this.UwABhz++;
                    } else if (ordinal == 3) {
                        this.Iae6nVod2 += i3;
                        this.UwABhz++;
                    } else {
                        if (ordinal != 4) {
                            throw new FVZOGnye(false);
                        }
                        i = i3;
                        pd4ELsId = pd4ELsId2;
                    }
                    j12 = j7;
                    Ads_i8 = UI_i9;
                    round = j18;
                    j15 = j4;
                }
                if (pd4ELsId == pd4ELsId2 && this.UwABhz > max) {
                    pd4ELsId = Pd4ELsId.AAWjF6fH;
                }
                this.f6rOkeW.getClass();
                GLES20.glClearColor(0.059f, 0.059f, 0.059f, 1.0f);
                this.f6rOkeW.getClass();
                GLES20.glClear(16384);
                j3 = this.jdqpC;
                if (j3 >= 0) {
                    Yq3eB yq3eB3 = (Yq3eB) this.A05T2PMh.get(Long.valueOf(j3));
                    i2 = yq3eB3 != null ? yq3eB3.f6rOkeW : 0;
                } else {
                    i2 = this.RJNeFuOXC;
                }
                ul9uLJUM(i2, udFZ2CUi);
                uptimeMillis = SystemClock.uptimeMillis();
                int i132 = (int) ((max - j18) + 1);
                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) (this.UwABhz - j18), 0, i132);
                if (pd4ELsId == pd4ELsId2 || uptimeMillis - this.mGCpGuKJ >= 125) {
                    this.mGCpGuKJ = uptimeMillis;
                    sf5P1PBnt sf5p1pbnt = pd4ELsId == pd4ELsId3 ? this.SVzd8 : null;
                    rpx5juwcg2 = rpx5juwcg;
                    Pd4ELsId pd4ELsId42 = pd4ELsId;
                    pd4ELsId = pd4ELsId42;
                    ((Graphics_EP5YqZ) rpx5juwcg2.QVd7WzeM).invoke(new U8xC5s(rpx5juwcg2.ADIKda, rpx5juwcg2.AAWjF6fH, Nz1TwXGk2, i132, pd4ELsId42, j2, this.Iae6nVod2, sf5p1pbnt, sf5p1pbnt != null ? Math.min(this.pKfbhz1, this.CaRhJh1) : 0));
                } else {
                    rpx5juwcg2 = rpx5juwcg;
                }
                if (pd4ELsId == pd4ELsId2) {
                    if (i == 0) {
                        this.ezDzCv6.ul9uLJUM();
                        return;
                    }
                    return;
                }
                this.A05T2PMh.size();
                if (pd4ELsId == pd4ELsId3) {
                    Objects.toString(this.SVzd8);
                }
                pd4ELsId.toString();
                if (this.w1oFEcp8 == rpx5juwcg2) {
                    rpx5juwcg3 = null;
                    this.w1oFEcp8 = null;
                } else {
                    rpx5juwcg3 = null;
                }
                this.jaf6vzc1U = rpx5juwcg3;
                ABtCvv();
                Je7HgT();
                this.ezDzCv6.ul9uLJUM();
                return;
            } finally {
                this.whjgU.s58UT5AXy = false;
            }
        }
        j2 = j4;
        if (pd4ELsId == pd4ELsId2) {
            pd4ELsId = Pd4ELsId.AAWjF6fH;
        }
        this.f6rOkeW.getClass();
        GLES20.glClearColor(0.059f, 0.059f, 0.059f, 1.0f);
        this.f6rOkeW.getClass();
        GLES20.glClear(16384);
        j3 = this.jdqpC;
        if (j3 >= 0) {
        }
        ul9uLJUM(i2, udFZ2CUi);
        uptimeMillis = SystemClock.uptimeMillis();
        int i1322 = (int) ((max - j18) + 1);
        int Nz1TwXGk22 = EffectDef_p54LN8d.Nz1TwXGk((int) (this.UwABhz - j18), 0, i1322);
        if (pd4ELsId == pd4ELsId2) {
        }
        this.mGCpGuKJ = uptimeMillis;
        if (pd4ELsId == pd4ELsId3) {
        }
        rpx5juwcg2 = rpx5juwcg;
        Pd4ELsId pd4ELsId422 = pd4ELsId;
        pd4ELsId = pd4ELsId422;
        ((Graphics_EP5YqZ) rpx5juwcg2.QVd7WzeM).invoke(new U8xC5s(rpx5juwcg2.ADIKda, rpx5juwcg2.AAWjF6fH, Nz1TwXGk22, i1322, pd4ELsId422, j2, this.Iae6nVod2, sf5p1pbnt, sf5p1pbnt != null ? Math.min(this.pKfbhz1, this.CaRhJh1) : 0));
        if (pd4ELsId == pd4ELsId2) {
        }
    }

    public final void M2b6zB(int i) {
        if (this.UhKhm3qDn != null) {
            while (UgSSdblux() > i && qLct9R1Ik()) {
            }
        }
        while (UgSSdblux() > i) {
            Iterator it = this.A05T2PMh.entrySet().iterator();
            if (!it.hasNext()) {
                return;
            }
            EdgpIq(((Yq3eB) ((Map.Entry) it.next()).getValue()).f6rOkeW);
            it.remove();
        }
    }

    public final void NypfFTf(xIoW1C xiow1c, long j, long j2, List list, Map map, Map map2, Map map3, Map map4, float[] fArr) {
        long j3;
        int i = this.wZgCypW + 31;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if (wrzndvw.ul9uLJUM instanceof FLGIkr) {
                i = ((Long.hashCode(wrzndvw.ezDzCv6(j2)) + x81uH1X.UgSSdblux(wrzndvw.pCMOplmOO, cJndfciT.ETXmI(i * 31, 31, wrzndvw.f6rOkeW), 31)) * 31) + (!EffectDef_kpF3wsvz.efpUr(map2.get(wrzndvw.f6rOkeW), Boolean.FALSE) ? 1 : 0);
            }
        }
        if (i != this.hnbcH) {
            this.hnbcH = i;
            this.tbvUv = 0L;
            this.y5Wb1RRUB = 0L;
        }
        dLG4I dlg4i = this.whjgU.LyrUgTu;
        if (dlg4i != null && this.nRQYckxJL && this.CaRhJh1 > 0 && UgSSdblux() < this.CaRhJh1) {
            GLRender_JSgGb7 nccOKIk2y = nccOKIk2y();
            map2.getClass();
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    wrznDVW wrzndvw2 = (wrznDVW) it2.next();
                    if (wrzndvw2.AAWjF6fH != null && GLRender_JSgGb7.QVd7WzeM(wrzndvw2)) {
                        break;
                    }
                }
            }
            List sUIDbO = nccOKIk2y.sUIDbO(j, j2, list, map, map2, map3, map4);
            if (sUIDbO == null || !sUIDbO.isEmpty()) {
                Iterator it3 = sUIDbO.iterator();
                while (it3.hasNext()) {
                    if (GLRender_JSgGb7.QVd7WzeM(((NNs2qiH1) it3.next()).f6rOkeW)) {
                        long uptimeMillis = SystemClock.uptimeMillis() - this.KGq6Kc274;
                        if (uptimeMillis < 96) {
                            vm8bbaTX(96 - uptimeMillis);
                            return;
                        }
                    }
                }
            }
            int i2 = xiow1c.ezDzCv6;
            int i3 = i2 < 1 ? 1 : i2;
            long j4 = i3;
            long round = Math.round((j * j4) / 1000.0d);
            long round2 = Math.round((j4 * j2) / 1000.0d);
            long min = Math.min(round2, Math.min(this.CaRhJh1 - 1, 300) + round);
            long max = Math.max(round + 1, this.tbvUv);
            int i4 = 0;
            int i5 = 0;
            while (max <= min) {
                dLG4I dlg4i2 = dlg4i;
                long j5 = round2;
                long j6 = max;
                int ordinal = w1oFEcp8(j6, i3, j2, list, map2, map3, dlg4i2, fArr).ordinal();
                if (ordinal == 0) {
                    this.tbvUv = j6;
                    this.ezDzCv6.ul9uLJUM();
                    return;
                }
                if (ordinal == 1) {
                    vm8bbaTX(50L);
                    return;
                }
                if (ordinal == 2) {
                    max = j6 + 1;
                    this.tbvUv = max;
                    int i6 = i5 + 1;
                    if (i6 >= 8) {
                        this.ezDzCv6.ul9uLJUM();
                        return;
                    }
                    i5 = i6;
                } else if (ordinal != 3) {
                    if (ordinal == 4) {
                        return;
                    }
                    Analytics_hLre3N.ADIKda();
                    return;
                } else {
                    max = j6 + 1;
                    this.tbvUv = max;
                    int i7 = i4 + 1;
                    if (i7 >= 24) {
                        this.ezDzCv6.ul9uLJUM();
                        return;
                    }
                    i4 = i7;
                }
                dlg4i = dlg4i2;
                round2 = j5;
            }
            dLG4I dlg4i3 = dlg4i;
            long j7 = round2;
            long j8 = this.y5Wb1RRUB;
            int Ads_i8 = 0;
            while (j8 <= j7) {
                if (j8 <= round || j8 > min) {
                    long j9 = j8;
                    int ordinal2 = w1oFEcp8(j9, i3, j2, list, map2, map3, dlg4i3, fArr).ordinal();
                    if (ordinal2 == 0) {
                        this.y5Wb1RRUB = j9;
                        this.ezDzCv6.ul9uLJUM();
                        return;
                    }
                    if (ordinal2 == 1) {
                        vm8bbaTX(50L);
                        return;
                    }
                    if (ordinal2 == 2) {
                        j3 = j9 + 1;
                        this.y5Wb1RRUB = j3;
                        int UI_i9 = i5 + 1;
                        if (UI_i9 >= 8) {
                            this.ezDzCv6.ul9uLJUM();
                            return;
                        } else {
                            i5 = UI_i9;
                            Ads_i8 = 0;
                        }
                    } else {
                        if (ordinal2 != 3) {
                            if (ordinal2 == 4) {
                                return;
                            }
                            Analytics_hLre3N.ADIKda();
                            return;
                        }
                        j3 = j9 + 1;
                        this.y5Wb1RRUB = j3;
                        int i10 = Ads_i8 + 1;
                        if (i10 >= 8) {
                            return;
                        }
                        int i11 = i4 + 1;
                        if (i11 >= 24) {
                            this.ezDzCv6.ul9uLJUM();
                            return;
                        } else {
                            Ads_i8 = i10;
                            i4 = i11;
                        }
                    }
                    j8 = j3;
                } else {
                    j8 = min + 1;
                }
            }
            ABtCvv();
        }
    }

    public final void Nz1TwXGk() {
        if (this.wG8XtF) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.efpUr < 2000) {
                return;
            }
            this.efpUr = elapsedRealtime;
            nccOKIk2y();
            LjzdkTaiR().K9OlLG.size();
            Collection values = LjzdkTaiR().K9OlLG.values();
            values.getClass();
            Iterator it = values.iterator();
            while (it.hasNext()) {
                ((Number) it.next()).longValue();
            }
            LjzdkTaiR();
            LjzdkTaiR();
            wG8XtF().rj2oTU.size();
            long j = wG8XtF().qLct9R1Ik.AAWjF6fH;
            long j2 = nccOKIk2y().BeCsUfuE.AAWjF6fH;
            ArrayList arrayList = nccOKIk2y().lfEweIeJ;
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((Number) obj).intValue() != 0 && (i = i + 1) < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
            nccOKIk2y().nxY6Wnl.size();
            nccOKIk2y().w1oFEcp8.size();
            nccOKIk2y().efpUr.f6rOkeW.size();
            nccOKIk2y().efpUr.whjgU.size();
            nccOKIk2y().wG8XtF.size();
            Collection values2 = nccOKIk2y().wG8XtF.values();
            values2.getClass();
            Iterator it2 = values2.iterator();
            while (it2.hasNext()) {
                int i3 = ((VPc94yT) it2.next()).pCMOplmOO;
            }
            if (this.pCMOplmOO == null) {
                EffectDef_kpF3wsvz.IlzY9q("text");
                throw null;
            }
            wDcZsq();
            ((GLRender_qcMlACWN) JDp16().AAWjF6fH).rDKpR1.size();
            oi1me3gJ(LjzdkTaiR().qLct9R1Ik);
            oi1me3gJ(LjzdkTaiR().kYyJL6z);
            this.whjgU.y5Wb1RRUB.ADIKda();
            this.whjgU.vMWSEP5G.ADIKda();
            this.whjgU.K54fJgGL.ADIKda();
            xuhRWx0Hg xuhrwx0hg = this.whjgU;
            xuhrwx0hg.nATouEU = 0;
            xuhrwx0hg.OR3ZV9Ue = 0;
            xuhrwx0hg.JYycKj = 0;
            LjzdkTaiR();
            LjzdkTaiR();
            LjzdkTaiR().qLct9R1Ik.clear();
            LjzdkTaiR().kYyJL6z.clear();
            this.nccOKIk2y = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int O6GpiiET(int i, wrznDVW wrzndvw, Map map, Map map2, Map map3, long j) {
        int i2;
        float f;
        float f2;
        FLGIkr fLGIkr;
        m9fuUr m9fuur;
        DSuqhX dSuqhX;
        int i3;
        List<Xke4AdRM> list;
        double d;
        int i4;
        int i5;
        ArrayList arrayList;
        long j2;
        DataModel_yluye yluyeVar;
        Object obj;
        int i6;
        int i7;
        Float f3;
        float rDKpR1;
        S3jQSesO rinpGNjq6;
        MfuBd mfuBd;
        wrzndvw.getClass();
        map.getClass();
        map2.getClass();
        int Ads_i8 = 31;
        int hashCode = this.whjgU.whjgU(wrzndvw, j).hashCode() + x81uH1X.UgSSdblux(wrzndvw.ADIKda, x81uH1X.UgSSdblux(wrzndvw.pCMOplmOO, cJndfciT.ETXmI(i * 31, 31, wrzndvw.f6rOkeW), 31), 31);
        if (wrzndvw.ETXmI) {
            hashCode = (hashCode * 31) + 61;
        }
        if (wrzndvw.rGxYDgGQl) {
            hashCode = (hashCode * 31) + 193;
        }
        if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw) && (rinpGNjq6 = ((GLRender_qcMlACWN) efpUr().ADIKda).rinpGNjq6(wrzndvw, j)) != null && (mfuBd = rinpGNjq6.l844Z) != null && mfuBd.f6rOkeW) {
            int UI_i9 = hashCode * 31;
            RBMrQ CaRhJh1 = ((GLRender_qcMlACWN) efpUr().ADIKda).CaRhJh1(j, false);
            hashCode = UI_i9 + (CaRhJh1 != null ? ((Number) CaRhJh1.ETXmI.getValue()).intValue() : 0);
        }
        if (wrzndvw.ul9uLJUM instanceof uPkbNEF) {
            if (this.whjgU.UwABhz != null) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                bR5hKZl9.getClass();
                if (((uPkbNEF) bR5hKZl9).f6rOkeW.ETXmI.pCMOplmOO) {
                    hashCode = (hashCode * 31) + nRQYckxJL(wrzndvw, j);
                }
            }
            lfMxK lfEweIeJ = ((GLRender_qcMlACWN) efpUr().ADIKda).lfEweIeJ(wrzndvw, j);
            if (lfEweIeJ != null) {
                int i10 = hashCode * 31;
                f = 2.0f;
                m9fuUr m9fuur2 = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                if (m9fuur2 == null) {
                    m9fuur2 = wrzndvw.l844Z;
                }
                f2 = TimelineKeyframeEngine.ezDzCv6;
                GLRender_qv0 efpUr = efpUr();
                PoseTrack_gUo9vfan guo9vfan = lfEweIeJ.f6rOkeW;
                guo9vfan.getClass();
                int whjgU = lfEweIeJ.whjgU(m9fuur2, ((GLRender_qcMlACWN) efpUr.ADIKda).rDKpR1().vnhhF08tq(guo9vfan), j) + i10;
                if (Timeline_vOY1MgJ.jFnKp(this.whjgU.K9OlLG, this.whjgU.VqSO4Lt).contains(wrzndvw.f6rOkeW) && this.whjgU.qLct9R1Ik > TimelineKeyframeEngine.ezDzCv6) {
                    float f4 = ((this.whjgU.qLct9R1Ik / 360.0f) * r8.v1apS) / 2.0f;
                    float f5 = j;
                    long j3 = 0;
                    long j4 = (long) (f5 - f4);
                    if (j4 < 0) {
                        j4 = 0;
                    }
                    long j5 = (long) (f5 + f4);
                    if (j5 < 0) {
                        j5 = 0;
                    }
                    ArrayList UwABhz = BVWVeKmIb.UwABhz(EffectDef_IbZHUkiv.IlzY9q(j4, j5, true), EffectDef_IbZHUkiv.IlzY9q(j4, j5, false));
                    int size = UwABhz.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = UwABhz.get(i11);
                        i11++;
                        s7imT48h s7imt48h = (s7imT48h) obj2;
                        if (lfEweIeJ.f6rOkeW.ETXmI.pCMOplmOO) {
                            whjgU = nRQYckxJL(wrzndvw, s7imt48h.f6rOkeW) + (whjgU * 31);
                        }
                        lfMxK lfEweIeJ2 = ((GLRender_qcMlACWN) efpUr().ADIKda).lfEweIeJ(wrzndvw, s7imt48h.f6rOkeW);
                        if (lfEweIeJ2 != null) {
                            int hashCode2 = (lfEweIeJ2.f6rOkeW.hashCode() + (whjgU * 31)) * Ads_i8;
                            GLRender_qv0 efpUr2 = efpUr();
                            PoseTrack_gUo9vfan guo9vfan2 = lfEweIeJ2.f6rOkeW;
                            guo9vfan2.getClass();
                            int vnhhF08tq = (((GLRender_qcMlACWN) efpUr2.ADIKda).rDKpR1().vnhhF08tq(guo9vfan2) + hashCode2) * Ads_i8;
                            PoseTrack_gUo9vfan guo9vfan3 = lfEweIeJ2.f6rOkeW;
                            int i12 = Ads_i8;
                            lfMxK lfmxk = lfEweIeJ;
                            long j6 = s7imt48h.f6rOkeW;
                            guo9vfan3.getClass();
                            long j7 = wrzndvw.pCMOplmOO;
                            R7ZJN QVd7WzeM = EffectDef_lr.QVd7WzeM(guo9vfan3);
                            if (QVd7WzeM != null) {
                                HsZSY hsZSY = guo9vfan3.qLct9R1Ik;
                                Float f6 = hsZSY.l844Z;
                                float UI_f7 = QVd7WzeM.ezDzCv6;
                                if (f6 != null) {
                                    rDKpR1 = EffectDef_lr.rDKpR1(hsZSY, f6.floatValue() / 1000.0f, UI_f7);
                                    i6 = vnhhF08tq;
                                    i7 = size;
                                } else {
                                    i6 = vnhhF08tq;
                                    i7 = size;
                                    rDKpR1 = EffectDef_lr.rDKpR1(hsZSY, ((Math.max(j3, j6 - j7) / 1000.0f) * hsZSY.whjgU) + hsZSY.ul9uLJUM, UI_f7);
                                }
                                f3 = Float.valueOf(rDKpR1);
                            } else {
                                i6 = vnhhF08tq;
                                i7 = size;
                                f3 = null;
                            }
                            int hashCode3 = (i6 + (f3 != null ? f3.hashCode() : 0)) * 31;
                            PoseTrack_gUo9vfan guo9vfan4 = lfEweIeJ2.f6rOkeW;
                            long j8 = s7imt48h.f6rOkeW;
                            GLRender_qv0 efpUr3 = efpUr();
                            guo9vfan4.getClass();
                            iBO9FsVB j8bBm6Bc = ((GLRender_qcMlACWN) efpUr3.ADIKda).j8bBm6Bc(wrzndvw, guo9vfan4, j8);
                            ArrayList arrayList2 = j8bBm6Bc != null ? j8bBm6Bc.ezDzCv6 : null;
                            whjgU = hashCode3 + (arrayList2 != null ? arrayList2.hashCode() : 0);
                            size = i7;
                            lfEweIeJ = lfmxk;
                            Ads_i8 = i12;
                        }
                        j3 = 0;
                    }
                }
                i2 = Ads_i8;
                hashCode = whjgU;
                BR5hKZl9 bR5hKZl92 = wrzndvw.ul9uLJUM;
                fLGIkr = !(bR5hKZl92 instanceof FLGIkr) ? (FLGIkr) bR5hKZl92 : null;
                if (fLGIkr != null) {
                    hashCode = (hashCode * 31) + Long.hashCode(this.whjgU.rGxYDgGQl(wrzndvw, fLGIkr, j));
                }
                int i13 = hashCode * 31;
                m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                if (m9fuur == null) {
                    m9fuur = wrzndvw.l844Z;
                }
                int hashCode4 = (m9fuur.hashCode() + i13) * 31;
                dSuqhX = (DSuqhX) map2.get(wrzndvw.f6rOkeW);
                if (dSuqhX != null) {
                    if (dSuqhX.ul9uLJUM()) {
                        dSuqhX = null;
                    }
                    if (dSuqhX != null) {
                        i3 = dSuqhX.hashCode();
                        int i14 = (hashCode4 + i3) * 31;
                        List list2 = (List) map3.get(wrzndvw.f6rOkeW);
                        int hashCode5 = i14 + (list2 != null ? list2.hashCode() : 0);
                        list = (List) map3.get(wrzndvw.f6rOkeW);
                        if (list != null) {
                            if (l2o9aG.ezDzCv6(list)) {
                                for (Xke4AdRM xke4AdRM : list) {
                                    JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                                    if (JmgJQgjg.HFMOOd6dn(xke4AdRM.f6rOkeW)) {
                                        List list3 = EffectDef_X5eGk7w.f6rOkeW;
                                        ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                                        if (whjgU2 != null) {
                                            for (kGSD9xLP kgsd9xlp : whjgU2.K9OlLG) {
                                                k2pIL3F2 k2pil3f2 = kgsd9xlp.ul9uLJUM;
                                                if (k2pil3f2 == k2pIL3F2.TRANSFORM || k2pil3f2 == k2pIL3F2.PATH) {
                                                    String str = (String) xke4AdRM.ul9uLJUM.get(kgsd9xlp.f6rOkeW);
                                                    if (str != null) {
                                                        Iterator it = this.whjgU.K9OlLG.iterator();
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                obj = null;
                                                                break;
                                                            }
                                                            obj = it.next();
                                                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                                                                break;
                                                            }
                                                        }
                                                        wrznDVW wrzndvw2 = (wrznDVW) obj;
                                                        int ETXmI = cJndfciT.ETXmI(hashCode5 * 31, i2, str);
                                                        m9fuUr m9fuur3 = (m9fuUr) map.get(str);
                                                        if (m9fuur3 == null) {
                                                            m9fuur3 = wrzndvw2 != null ? wrzndvw2.l844Z : null;
                                                        }
                                                        hashCode5 = ETXmI + (m9fuur3 != null ? m9fuur3.hashCode() : 0);
                                                        if (wrzndvw2 != null) {
                                                            hashCode5 = Boolean.hashCode(wrzndvw2.ETXmI) + ((wrzndvw2.f6rOkeW().hashCode() + (hashCode5 * 31)) * 31);
                                                            if (kgsd9xlp.ul9uLJUM == k2pIL3F2.PATH) {
                                                                hashCode5 = this.whjgU.whjgU(wrzndvw2, j).hashCode() + (hashCode5 * 31);
                                                            }
                                                            if (wrzndvw2.ul9uLJUM instanceof WqvhZ9) {
                                                                for (wrznDVW wrzndvw3 : this.whjgU.K9OlLG) {
                                                                    if (EffectDef_kpF3wsvz.efpUr(wrzndvw3.AAWjF6fH, str)) {
                                                                        int i15 = hashCode5 * 31;
                                                                        m9fuUr m9fuur4 = (m9fuUr) map.get(wrzndvw3.f6rOkeW);
                                                                        if (m9fuur4 == null) {
                                                                            m9fuur4 = wrzndvw3.l844Z;
                                                                        }
                                                                        hashCode5 = i15 + m9fuur4.hashCode();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i2 = 31;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i2 = 31;
                                }
                                d = 1000.0d;
                                List list4 = l2o9aG.f6rOkeW;
                                ArrayList arrayList3 = new ArrayList();
                                for (Xke4AdRM xke4AdRM2 : list) {
                                    JmgJQgjg jmgJQgjg2 = JmgJQgjg.f6rOkeW;
                                    String str2 = xke4AdRM2.f6rOkeW;
                                    Map map4 = xke4AdRM2.whjgU;
                                    if (JmgJQgjg.pCMOplmOO(str2)) {
                                        Float f8 = (Float) map4.get("layout");
                                        if (ModelVideoImportPipeline.JYycKj(f8 != null ? f8.floatValue() : f) == 7) {
                                            Float Ads_f9 = (Float) map4.get("count");
                                            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(Ads_f9 != null ? Ads_f9.floatValue() : 8.0f), 1, 1024);
                                            Float f10 = (Float) map4.get("trailDelay");
                                            int JYycKj = ModelVideoImportPipeline.JYycKj(f10 != null ? f10.floatValue() : 3.0f);
                                            if (JYycKj < 1) {
                                                JYycKj = 1;
                                            }
                                            yluyeVar = new DataModel_yluye(Integer.valueOf(Nz1TwXGk), Integer.valueOf(JYycKj));
                                            if (yluyeVar == null) {
                                                arrayList3.add(yluyeVar);
                                            }
                                        }
                                    }
                                    yluyeVar = null;
                                    if (yluyeVar == null) {
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    int i16 = this.whjgU.f6rOkeW.ezDzCv6;
                                    if (i16 < 1) {
                                        i16 = 1;
                                    }
                                    List list5 = l2o9aG.f6rOkeW;
                                    long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((j * i16) / 1000.0d);
                                    int size2 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size2) {
                                        Object obj3 = arrayList3.get(i17);
                                        i17++;
                                        DataModel_yluye yluyeVar2 = (DataModel_yluye) obj3;
                                        int intValue = ((Number) yluyeVar2.ADIKda).intValue();
                                        int intValue2 = ((Number) yluyeVar2.AAWjF6fH).intValue();
                                        int i18 = 1;
                                        while (true) {
                                            i5 = hashCode5;
                                            arrayList = arrayList3;
                                            if (i18 >= intValue) {
                                                j2 = RJNeFuOXC;
                                                break;
                                            }
                                            long j9 = RJNeFuOXC - (intValue2 * i18);
                                            j2 = RJNeFuOXC;
                                            if (l2o9aG.UgSSdblux(i16, j9) >= wrzndvw.pCMOplmOO) {
                                                int i19 = i5 * 31;
                                                m9fuUr EdgpIq = wG8XtF().EdgpIq(i16, j9, wrzndvw.f6rOkeW);
                                                hashCode5 = (EdgpIq != null ? EdgpIq.hashCode() : 0) + i19;
                                                i18++;
                                                arrayList3 = arrayList;
                                                RJNeFuOXC = j2;
                                            }
                                        }
                                        arrayList3 = arrayList;
                                        hashCode5 = i5;
                                        RJNeFuOXC = j2;
                                    }
                                }
                            } else {
                                d = 1000.0d;
                            }
                            i4 = 31;
                        } else {
                            d = 1000.0d;
                            i4 = i2;
                        }
                        int hashCode6 = Float.hashCode(this.whjgU.qLct9R1Ik) + ((Boolean.hashCode(this.whjgU.VqSO4Lt.contains(wrzndvw.f6rOkeW)) + (hashCode5 * i4)) * i4);
                        if (!wrzndvw.wZgCypW.isEmpty()) {
                            int hashCode7 = this.whjgU.LyrUgTu(wrzndvw, j).hashCode() + (hashCode6 * 31);
                            for (l7wYZH l7wyzh : wrzndvw.wZgCypW) {
                                if (l7wyzh.pCMOplmOO != null) {
                                    int i20 = hashCode7 * 31;
                                    gUgBW1mY gugbw1my = S2zNE.f6rOkeW;
                                    String whjgU3 = S2zNE.whjgU(wrzndvw.f6rOkeW, l7wyzh.f6rOkeW);
                                    gUgBW1mY gugbw1my2 = S2zNE.f6rOkeW;
                                    gugbw1my2.DeqBrqJkz();
                                    try {
                                        ePIJk3pl epijk3pl = (ePIJk3pl) S2zNE.ul9uLJUM.get(whjgU3);
                                        int identityHashCode = epijk3pl != null ? System.identityHashCode(epijk3pl) : 0;
                                        gugbw1my2.A05T2PMh();
                                        hashCode7 = i20 + identityHashCode;
                                    } catch (Throwable th) {
                                        gugbw1my2.A05T2PMh();
                                        throw th;
                                    }
                                }
                            }
                            hashCode6 = hashCode7;
                        }
                        if (wrzndvw.K9OlLG != null) {
                            int DataModel_i21 = hashCode6 * 31;
                            ib3rYY K9OlLG = this.whjgU.K9OlLG(wrzndvw, j);
                            hashCode6 = DataModel_i21 + (K9OlLG != null ? K9OlLG.hashCode() : 0);
                            if (this.whjgU.VqSO4Lt.contains(wrzndvw.f6rOkeW) && this.whjgU.qLct9R1Ik > f2) {
                                int i22 = this.whjgU.f6rOkeW.ezDzCv6;
                                float f11 = this.whjgU.qLct9R1Ik;
                                long j10 = this.whjgU.oi1me3gJ;
                                double d2 = ((d / (i22 < 1 ? 1 : i22)) * (f11 < f2 ? f2 : f11)) / 720.0d;
                                long j11 = j10 < 0 ? 0L : j10;
                                double d3 = j;
                                Long valueOf = Long.valueOf(EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(d3 - d2), 0L, j11));
                                Long valueOf2 = Long.valueOf(EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(d3 + d2), 0L, j11));
                                long longValue = valueOf.longValue();
                                long longValue2 = valueOf2.longValue();
                                int i23 = hashCode6 * 31;
                                ib3rYY K9OlLG2 = this.whjgU.K9OlLG(wrzndvw, longValue);
                                int hashCode8 = (i23 + (K9OlLG2 != null ? K9OlLG2.hashCode() : 0)) * 31;
                                ib3rYY K9OlLG3 = this.whjgU.K9OlLG(wrzndvw, longValue2);
                                hashCode6 = hashCode8 + (K9OlLG3 != null ? K9OlLG3.hashCode() : 0);
                            }
                        }
                        if (wrzndvw.rj2oTU != null) {
                            int i24 = hashCode6 * 31;
                            a1eFj kYyJL6z = this.whjgU.kYyJL6z(wrzndvw, j);
                            hashCode6 = i24 + (kYyJL6z != null ? Long.valueOf(kYyJL6z.f6rOkeW()).hashCode() : 0);
                        }
                        return (((hashCode6 * 31) + LayerStyleManager.getLayerStyleHash(wrzndvw, j)) * 31) + MotionBlurLayerManager.getLayerShutterConfigHash();
                    }
                }
                i3 = 0;
                int i142 = (hashCode4 + i3) * 31;
                List list22 = (List) map3.get(wrzndvw.f6rOkeW);
                int hashCode52 = i142 + (list22 != null ? list22.hashCode() : 0);
                list = (List) map3.get(wrzndvw.f6rOkeW);
                if (list != null) {
                }
                int hashCode62 = Float.hashCode(this.whjgU.qLct9R1Ik) + ((Boolean.hashCode(this.whjgU.VqSO4Lt.contains(wrzndvw.f6rOkeW)) + (hashCode52 * i4)) * i4);
                if (!wrzndvw.wZgCypW.isEmpty()) {
                }
                if (wrzndvw.K9OlLG != null) {
                }
                if (wrzndvw.rj2oTU != null) {
                }
                return (((hashCode62 * 31) + LayerStyleManager.getLayerStyleHash(wrzndvw, j)) * 31) + MotionBlurLayerManager.getLayerShutterConfigHash();
            }
        }
        i2 = 31;
        f = 2.0f;
        f2 = TimelineKeyframeEngine.ezDzCv6;
        BR5hKZl9 bR5hKZl922 = wrzndvw.ul9uLJUM;
        if (!(bR5hKZl922 instanceof FLGIkr)) {
        }
        if (fLGIkr != null) {
        }
        int i132 = hashCode * 31;
        m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
        }
        int hashCode42 = (m9fuur.hashCode() + i132) * 31;
        dSuqhX = (DSuqhX) map2.get(wrzndvw.f6rOkeW);
        if (dSuqhX != null) {
        }
        i3 = 0;
        int i1422 = (hashCode42 + i3) * 31;
        List list222 = (List) map3.get(wrzndvw.f6rOkeW);
        int hashCode522 = i1422 + (list222 != null ? list222.hashCode() : 0);
        list = (List) map3.get(wrzndvw.f6rOkeW);
        if (list != null) {
        }
        int hashCode622 = Float.hashCode(this.whjgU.qLct9R1Ik) + ((Boolean.hashCode(this.whjgU.VqSO4Lt.contains(wrzndvw.f6rOkeW)) + (hashCode522 * i4)) * i4);
        if (!wrzndvw.wZgCypW.isEmpty()) {
        }
        if (wrzndvw.K9OlLG != null) {
        }
        if (wrzndvw.rj2oTU != null) {
        }
        return (((hashCode622 * 31) + LayerStyleManager.getLayerStyleHash(wrzndvw, j)) * 31) + MotionBlurLayerManager.getLayerShutterConfigHash();
    }

    public final void QVd7WzeM(int[] iArr) {
        LjzdkTaiR().whjgU(1, iArr);
    }

    public final void QsFrG(int i) {
        this.whjgU.HFMOOd6dn = i;
    }

    public final int UgSSdblux() {
        int size = this.A05T2PMh.size();
        Iterator it = ((HashMap) this.VIhQS3.QVd7WzeM).values().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next().getClass();
            i += ((nbqLHb) r2).whjgU - 1;
        }
        return size - i;
    }

    public final void UhKhm3qDn() {
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) efpUr().ADIKda;
        GLRender_bc9lbTAx bc9lbtax = qcmlacwn.tGbU5au;
        if (bc9lbtax != null) {
            bc9lbtax.ezDzCv6();
        }
        qcmlacwn.tGbU5au = null;
        qcmlacwn.JDp16.LjzdkTaiR();
        qcmlacwn.ETXmI.getClass();
        GLRender_q04aYW q04ayw = qcmlacwn.v1apS;
        if (q04ayw != null) {
            q04ayw.close();
        }
        PquFic3D pquFic3D = qcmlacwn.w1oFEcp8;
        if (pquFic3D != null) {
            pquFic3D.ezDzCv6();
        }
        qcmlacwn.w1oFEcp8 = null;
        qcmlacwn.udFZ2CUi(false);
        GLRender_DoSOwRon doSOwRon = qcmlacwn.EdgpIq;
        if (doSOwRon != null) {
            GLRender_eiF65DCY eif65dcy = qcmlacwn.QVd7WzeM;
            int i = doSOwRon.f6rOkeW;
            eif65dcy.getClass();
            GLES20.glDeleteProgram(i);
        }
        qcmlacwn.w1oFEcp8(true);
        qcmlacwn.EdgpIq = null;
        qcmlacwn.v1apS = null;
        xuhRWx0Hg xuhrwx0hg = this.whjgU;
        int i2 = xuhrwx0hg.u7AVZt5;
        xuhrwx0hg.u7AVZt5 = 0;
        if (i2 != 0) {
            Iterator it = this.A05T2PMh.entrySet().iterator();
            while (it.hasNext()) {
                if (((Yq3eB) ((Map.Entry) it.next()).getValue()).f6rOkeW == i2) {
                    it.remove();
                }
            }
            EdgpIq(i2);
            this.tbvUv = 0L;
            this.y5Wb1RRUB = 0L;
            Je7HgT();
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDisable(3089);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glActiveTexture(33984);
        GLES20.glUseProgram(0);
        while (GLES20.glGetError() != 0) {
        }
    }

    public final void VIhQS3(int i, long j, long j2, List list, Map map, Map map2, Map map3, float[] fArr, List list2, Map map4) {
        MotionBlurLayerManager.updateFrameTiming(this, j, j2, map2);
        Map filterAndScaleVelocityMap = MotionBlurLayerManager.filterAndScaleVelocityMap(this, K9OlLG(list2, list, map2, j2), map, list);
        xuhRWx0Hg xuhrwx0hg = this.whjgU;
        xuhrwx0hg.rj2oTU = filterAndScaleVelocityMap;
        xuhrwx0hg.u7AVZt5 = i;
        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, xuhrwx0hg.hRCPsn);
        GLRender_iAknp.wZgCypW(this.f6rOkeW, i);
        GLRender_iAknp iaknp = this.f6rOkeW;
        int i2 = this.vm8bbaTX;
        int i3 = this.QsFrG;
        iaknp.getClass();
        GLES20.glViewport(0, 0, i2, i3);
        iaknp.getClass();
        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        iaknp.getClass();
        GLES20.glClear(16384);
        xuhrwx0hg.UgSSdblux = this.vm8bbaTX;
        xuhrwx0hg.HFMOOd6dn = this.QsFrG;
        ETXmI(this, fArr, j, j2, list, map, map2, map3, map4);
        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, 0);
        xuhrwx0hg.u7AVZt5 = 0;
    }

    public final void VqSO4Lt(xIoW1C xiow1c) {
        if (this.whjgU.hRCPsn == 0) {
            return;
        }
        int i = (int) (this.VqSO4Lt * 100.0f);
        int rj2oTU = nccOKIk2y().rj2oTU(xiow1c);
        int i2 = ((((((xiow1c.f6rOkeW * 73856093) ^ (xiow1c.whjgU * 19349663)) ^ xiow1c.ezDzCv6) * 31) + i) * 31) + rj2oTU;
        if (i2 == this.rinpGNjq6 && this.nRQYckxJL) {
            return;
        }
        if (this.UhKhm3qDn != null && !this.A05T2PMh.isEmpty()) {
            this.A05T2PMh.size();
        }
        this.rinpGNjq6 = i2;
        ADIKda();
        int min = Math.min(xiow1c.f6rOkeW, xiow1c.whjgU);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(this.VqSO4Lt, 0.1f, 1.0f) * (min > rj2oTU ? rj2oTU / min : 1.0f);
        int i3 = (int) (xiow1c.f6rOkeW * j8bBm6Bc);
        if (i3 < 2) {
            i3 = 2;
        }
        int i4 = i3 - (i3 % 2);
        this.vm8bbaTX = i4;
        int i5 = (int) (xiow1c.whjgU * j8bBm6Bc);
        int i6 = i5 >= 2 ? i5 : 2;
        int i7 = i6 - (i6 % 2);
        this.QsFrG = i7;
        int Ads_i8 = xiow1c.ezDzCv6;
        if (Ads_i8 < 1) {
            Ads_i8 = 1;
        }
        long j = 1000 / Ads_i8;
        if (j < 1) {
            j = 1;
        }
        this.whjgU.v1apS = j;
        long j2 = i4 * i7 * 4;
        long j3 = this.BeCsUfuE / j2;
        int UI_i9 = this.jFnKp;
        if (UI_i9 < 8) {
            UI_i9 = 8;
        }
        this.CaRhJh1 = (int) EffectDef_p54LN8d.BeCsUfuE(j3, 8L, UI_i9);
        this.nRQYckxJL = true;
        GLRender_Bf9bOH bf9bOH = this.HyZdy;
        int i10 = this.CaRhJh1;
        if (bf9bOH != null) {
            int UgSSdblux = this.tDwmhV29.QVd7WzeM + UgSSdblux();
            long longValue = ((Number) bf9bOH.f6rOkeW()).longValue();
            if (i10 > 0 && j2 > 0) {
                long j4 = UgSSdblux * j2;
                if (longValue < 0) {
                    longValue = 0;
                }
                i10 = (int) EffectDef_p54LN8d.BeCsUfuE(((longValue / 2) + j4) / j2, Math.min(8, i10), i10);
            }
        }
        if (i10 == this.EdgpIq) {
            return;
        }
        this.EdgpIq = i10;
        eLrpWci2 elrpwci2 = this.ABtCvv;
        if (elrpwci2 != null) {
            elrpwci2.invoke(Integer.valueOf(i10));
        }
    }

    public final gRCyGQy YjE2wtb2() {
        gRCyGQy grcygqy = this.ul9uLJUM;
        if (grcygqy != null) {
            return grcygqy;
        }
        EffectDef_kpF3wsvz.IlzY9q("programs");
        throw null;
    }

    public final GLRender_qv0 efpUr() {
        GLRender_qv0 qv0Var = this.QVd7WzeM;
        if (qv0Var != null) {
            return qv0Var;
        }
        EffectDef_kpF3wsvz.IlzY9q("modelLayers");
        throw null;
    }

    public final void ezDzCv6() {
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) JDp16().AAWjF6fH;
        GLRender_co48WC co48wc = qcmlacwn.rj2oTU;
        long j = co48wc.wZgCypW;
        HashMap hashMap = co48wc.AAWjF6fH;
        co48wc.wZgCypW = j + 1;
        Collection values = qcmlacwn.rDKpR1.values();
        values.getClass();
        Collection values2 = qcmlacwn.j8bBm6Bc.values();
        values2.getClass();
        ArrayList UwABhz = BVWVeKmIb.UwABhz(values2, values);
        int size = UwABhz.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = UwABhz.get(i2);
            i2++;
            obj.getClass();
            wd8jH wd8jh = (wd8jH) obj;
            GLRender_hcmnrU0q hcmnru0q = wd8jh.nccOKIk2y;
            if (hcmnru0q != null && co48wc.wZgCypW - wd8jh.efpUr > 120) {
                hcmnru0q.whjgU(qcmlacwn.QVd7WzeM, true);
                wd8jh.nccOKIk2y = null;
            }
        }
        if (!hashMap.isEmpty()) {
            Set entrySet = hashMap.entrySet();
            entrySet.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : entrySet) {
                if (co48wc.wZgCypW - ((dUQeM8MP) ((Map.Entry) obj2).getValue()).ul9uLJUM > 120) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                arrayList2.add((String) ((Map.Entry) obj3).getKey());
            }
            int size3 = arrayList2.size();
            while (i < size3) {
                Object obj4 = arrayList2.get(i);
                i++;
                String str = (String) obj4;
                str.getClass();
                co48wc.l844Z(str);
            }
        }
        if (co48wc.qLct9R1Ik.isEmpty() || co48wc.wZgCypW - co48wc.K9OlLG <= 120) {
            return;
        }
        co48wc.LyrUgTu();
    }

    public final void f6rOkeW(long j, int i, int i2, Yq3eB yq3eB, int i3) {
        if (yq3eB == null || yq3eB.f6rOkeW != i) {
            if (yq3eB != null) {
                EdgpIq(yq3eB.f6rOkeW);
            }
            nbqLHb nbqlhb = (nbqLHb) ((HashMap) this.VIhQS3.QVd7WzeM).get(Integer.valueOf(i));
            if (nbqlhb != null) {
                nbqlhb.whjgU++;
            }
        }
        this.Je7HgT.remove(Long.valueOf(j));
        this.A05T2PMh.put(Long.valueOf(j), new Yq3eB(i, i2, true, this.K9OlLG, i3, true));
    }

    public final void j8bBm6Bc(boolean Ads_z) {
        if (this.A05T2PMh.isEmpty()) {
            return;
        }
        int UgSSdblux = UgSSdblux() / 2;
        if (Ads_z) {
            while (UgSSdblux() > UgSSdblux && qLct9R1Ik()) {
            }
        } else {
            M2b6zB(UgSSdblux);
        }
        Iterator it = this.tDwmhV29.iterator();
        while (it.hasNext()) {
            QVd7WzeM(new int[]{((Number) it.next()).intValue()});
        }
        this.tDwmhV29.clear();
        this.tbvUv = 0L;
        this.y5Wb1RRUB = 0L;
        if (!Ads_z || this.UhKhm3qDn == null) {
            this.f8UnRI8 = true;
        }
        Je7HgT();
    }

    public final void jFnKp(wrznDVW wrzndvw, String str) {
        this.whjgU.LjzdkTaiR = true;
        if (wrzndvw != null) {
            str = cJndfciT.VqSO4Lt(str, " '", wrzndvw.whjgU, "'");
        }
        if (this.M2b6zB.add(str)) {
            ArrayList arrayList = this.tGbU5au;
            if (arrayList.size() < 4) {
                arrayList.add(str);
            }
        }
    }

    public final String kYyJL6z() {
        ArrayList arrayList = this.tGbU5au;
        String RB9Whqf = BVWVeKmIb.RB9Whqf(arrayList, "; ", null, null, null, 62);
        HashSet hashSet = this.M2b6zB;
        return RB9Whqf.concat(hashSet.size() > arrayList.size() ? lwH0w.ADIKda(hashSet.size() - arrayList.size(), " (+", " more)") : "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0447 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List l844Z(long j, Map map, Map map2) {
        dLG4I dlg4i;
        Set set;
        DataModel_yluye yluyeVar;
        boolean Ads_z;
        boolean z2;
        Set<String> set2;
        Map map3;
        Object obj;
        Map map4;
        List list;
        LRzXLP lRzXLP;
        wGMl1V wgml1v;
        long j2;
        long j3;
        Object obj2;
        List list2;
        iSrlW8ZYG isrlw8zyg;
        List list3;
        List list4;
        boolean z3;
        Set set3;
        Object obj3;
        ib3rYY ib3ryy;
        boolean Ads_z4;
        Map map5;
        Map map6;
        boolean z5;
        Map map7;
        long j4;
        long j5;
        boolean z6;
        Object obj4;
        float f;
        Object obj5;
        GLRender_JSgGb7 nccOKIk2y = nccOKIk2y();
        iSrlW8ZYG isrlw8zyg2 = iSrlW8ZYG.ADIKda;
        map.getClass();
        Set set4 = nccOKIk2y.ezDzCv6.VqSO4Lt;
        float f2 = nccOKIk2y.ezDzCv6.qLct9R1Ik;
        if (set4.isEmpty() || f2 <= TimelineKeyframeEngine.ezDzCv6 || (dlg4i = nccOKIk2y.ezDzCv6.LyrUgTu) == null) {
            return isrlw8zyg2;
        }
        List<wrznDVW> list5 = nccOKIk2y.ezDzCv6.K9OlLG;
        Set<String> set5 = set4;
        HashSet hashSet = new HashSet();
        for (Object obj6 : set5) {
            iSrlW8ZYG isrlw8zyg3 = isrlw8zyg2;
            String str = (String) obj6;
            Iterator it = list5.iterator();
            while (true) {
                if (!it.hasNext()) {
                    f = f2;
                    obj5 = null;
                    break;
                }
                obj5 = it.next();
                f = f2;
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj5).f6rOkeW, str)) {
                    break;
                }
                f2 = f;
            }
            wrznDVW wrzndvw = (wrznDVW) obj5;
            if (!((wrzndvw != null ? wrzndvw.ul9uLJUM : null) instanceof xnXlp)) {
                List list6 = (List) map2.get(str);
                if (list6 == null) {
                    list6 = isrlw8zyg3;
                }
                if (!list6.isEmpty()) {
                    Iterator it2 = list6.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it2.next()).f6rOkeW, "camera_shake")) {
                            hashSet.add(obj6);
                            break;
                        }
                    }
                }
            }
            f2 = f;
            isrlw8zyg2 = isrlw8zyg3;
        }
        iSrlW8ZYG isrlw8zyg4 = isrlw8zyg2;
        float f3 = f2;
        boolean isEmpty = hashSet.isEmpty();
        xuhRWx0Hg xuhrwx0hg = nccOKIk2y.ezDzCv6;
        if (isEmpty) {
            set = set4;
            float f4 = ((f3 / 360.0f) * xuhrwx0hg.v1apS) / 2.0f;
            float f5 = j;
            long j6 = (long) (f5 - f4);
            if (j6 < 0) {
                j6 = 0;
            }
            Long valueOf = Long.valueOf(j6);
            long j7 = (long) (f5 + f4);
            yluyeVar = new DataModel_yluye(valueOf, Long.valueOf(j7 < 0 ? 0L : j7));
        } else {
            int i = xuhrwx0hg.f6rOkeW.ezDzCv6;
            long j8 = nccOKIk2y.ezDzCv6.oi1me3gJ;
            if (i < 1) {
                i = 1;
            }
            set = set4;
            double d = ((1000.0d / i) * (f2 < TimelineKeyframeEngine.ezDzCv6 ? TimelineKeyframeEngine.ezDzCv6 : f3)) / 720.0d;
            long j9 = j8 < 0 ? 0L : j8;
            double d2 = j;
            yluyeVar = new DataModel_yluye(Long.valueOf(EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(d2 - d), 0L, j9)), Long.valueOf(EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(d2 + d), 0L, j9)));
        }
        long longValue = ((Number) yluyeVar.ADIKda).longValue();
        long longValue2 = ((Number) yluyeVar.AAWjF6fH).longValue();
        Map map8 = (Map) dlg4i.invoke(Long.valueOf(longValue));
        Map map9 = (Map) dlg4i.invoke(Long.valueOf(longValue2));
        boolean z7 = set5 instanceof Collection;
        if (!z7 || !set5.isEmpty()) {
            Iterator it3 = set5.iterator();
            while (it3.hasNext()) {
                if (nccOKIk2y.vw9q9qHLp((String) it3.next(), map2)) {
                    Ads_z = true;
                    break;
                }
            }
        }
        Ads_z = false;
        Map ezDzCv6 = Ads_z ? nccOKIk2y.ezDzCv6.ezDzCv6(longValue) : null;
        Map ezDzCv62 = Ads_z ? nccOKIk2y.ezDzCv6.ezDzCv6(longValue2) : null;
        if (!z7 || !set5.isEmpty()) {
            loop6: for (String str2 : set5) {
                z2 = z7;
                set2 = set5;
                m9fuUr m9fuur = (m9fuUr) map8.get(str2);
                map3 = map9;
                m9fuUr m9fuur2 = (m9fuUr) map9.get(str2);
                if (m9fuur == null || m9fuur2 == null || m9fuur.equals(m9fuur2)) {
                    Iterator it4 = nccOKIk2y.ezDzCv6.K9OlLG.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it4.next();
                        Iterator it5 = it4;
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str2)) {
                            break;
                        }
                        it4 = it5;
                    }
                    wrznDVW wrzndvw2 = (wrznDVW) obj;
                    if (wrzndvw2 == null) {
                        list = list5;
                        map4 = map8;
                    } else {
                        BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                        map4 = map8;
                        yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                        if (ynf4kkn != null) {
                            List list7 = ynf4kkn.LyrUgTu;
                            if (list7 == null || !list7.isEmpty()) {
                                Iterator it6 = list7.iterator();
                                while (it6.hasNext()) {
                                    if (((Timeline_xsf5Ve8AE) it6.next()).ul9uLJUM) {
                                        list = list5;
                                        break loop6;
                                    }
                                }
                            }
                            if (Graphics_k91.JDp16(wrzndvw2)) {
                                BR5hKZl9 whjgU = nccOKIk2y.ezDzCv6.whjgU(wrzndvw2, longValue);
                                yNf4kkN ynf4kkn2 = whjgU instanceof yNf4kkN ? (yNf4kkN) whjgU : null;
                                if (ynf4kkn2 != null && (lRzXLP = ynf4kkn2.K9OlLG) != null && (wgml1v = lRzXLP.HFMOOd6dn) != null && !wgml1v.isEmpty()) {
                                    list = list5;
                                    if (longValue2 >= wgml1v.ADIKda && longValue <= wgml1v.AAWjF6fH) {
                                        j2 = longValue2;
                                        j3 = longValue;
                                        list5 = list;
                                    }
                                }
                            }
                        }
                        list = list5;
                    }
                    Iterator it7 = nccOKIk2y.ezDzCv6.K9OlLG.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it7.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str2)) {
                            break;
                        }
                    }
                    wrznDVW wrzndvw3 = (wrznDVW) obj2;
                    if (wrzndvw3 == null || (ib3ryy = wrzndvw3.K9OlLG) == null || !ib3ryy.ezDzCv6() || EffectDef_kpF3wsvz.efpUr(nccOKIk2y.ezDzCv6.K9OlLG(wrzndvw3, longValue), nccOKIk2y.ezDzCv6.K9OlLG(wrzndvw3, longValue2))) {
                        if (nccOKIk2y.vw9q9qHLp(str2, map2)) {
                            List list8 = (List) map2.get(str2);
                            if (list8 == null) {
                                list8 = isrlw8zyg4;
                            }
                            if (!list8.isEmpty()) {
                                Iterator it8 = list8.iterator();
                                while (it8.hasNext()) {
                                    String str3 = ((Xke4AdRM) it8.next()).f6rOkeW;
                                    str3.getClass();
                                    j2 = longValue2;
                                    j3 = longValue;
                                    List list9 = list8;
                                    if (str3.equals("oscillate") || str3.equals("twitch") || str3.equals("swing") || str3.equals("spin") || str3.equals("pulse_size") || str3.equals("camera_shake")) {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it9 = list9.iterator();
                                        while (it9.hasNext()) {
                                            List list10 = list;
                                            Object next = it9.next();
                                            Iterator it10 = it9;
                                            String str4 = ((Xke4AdRM) next).f6rOkeW;
                                            str4.getClass();
                                            if (str4.equals("oscillate") || str4.equals("twitch") || str4.equals("swing") || str4.equals("spin") || str4.equals("pulse_size") || str4.equals("camera_shake")) {
                                                arrayList.add(next);
                                            }
                                            list = list10;
                                            it9 = it10;
                                        }
                                        list2 = list;
                                        isrlw8zyg = arrayList;
                                        if (isrlw8zyg.isEmpty()) {
                                            z3 = true;
                                        } else if (ezDzCv6 != null && (list3 = (List) ezDzCv6.get(str2)) != null) {
                                            List rj2oTU = Timeline_vOY1MgJ.rj2oTU(list3);
                                            if (ezDzCv62 != null && (list4 = (List) ezDzCv62.get(str2)) != null) {
                                                z3 = !rj2oTU.equals(Timeline_vOY1MgJ.rj2oTU(list4));
                                            }
                                        }
                                        if (z3 || hashSet.contains(str2)) {
                                            list5 = list2;
                                        } else {
                                            list5 = list2;
                                            set3 = set;
                                            Set<String> jFnKp = Timeline_vOY1MgJ.jFnKp(list5, set3);
                                            if (!(jFnKp instanceof Collection) || !jFnKp.isEmpty()) {
                                                for (String str5 : jFnKp) {
                                                    Iterator it11 = list5.iterator();
                                                    while (true) {
                                                        if (!it11.hasNext()) {
                                                            obj3 = null;
                                                            break;
                                                        }
                                                        obj3 = it11.next();
                                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str5)) {
                                                            break;
                                                        }
                                                    }
                                                    wrznDVW wrzndvw4 = (wrznDVW) obj3;
                                                    if ((wrzndvw4 != null ? wrzndvw4.ul9uLJUM : null) instanceof uPkbNEF) {
                                                        Ads_z4 = true;
                                                        break loop6;
                                                    }
                                                }
                                            }
                                            map9 = map3;
                                            map8 = map4;
                                            set = set3;
                                            longValue = j3;
                                            z7 = z2;
                                            set5 = set2;
                                            longValue2 = j2;
                                        }
                                    } else {
                                        longValue = j3;
                                        longValue2 = j2;
                                        list8 = list9;
                                    }
                                }
                            }
                            j2 = longValue2;
                            j3 = longValue;
                            list2 = list;
                            isrlw8zyg = isrlw8zyg4;
                            if (isrlw8zyg.isEmpty()) {
                            }
                            if (z3) {
                            }
                            list5 = list2;
                        } else {
                            j2 = longValue2;
                            j3 = longValue;
                            list2 = list;
                        }
                        z3 = false;
                        if (z3) {
                        }
                        list5 = list2;
                    } else {
                        j2 = longValue2;
                        j3 = longValue;
                        list5 = list;
                    }
                } else {
                    j2 = longValue2;
                    j3 = longValue;
                    map4 = map8;
                }
                set3 = set;
                Ads_z4 = true;
            }
        }
        j2 = longValue2;
        j3 = longValue;
        map3 = map9;
        z2 = z7;
        set2 = set5;
        map4 = map8;
        set3 = set;
        Ads_z4 = false;
        if (Ads_z4) {
            map5 = map3;
            map6 = map4;
            z5 = Ads_z4;
            map7 = ezDzCv6;
            j4 = j3;
            j5 = j2;
        } else {
            map7 = ezDzCv6;
            long j10 = j3;
            Map map10 = map4;
            ixiNe ul9uLJUM = nccOKIk2y.ezDzCv6.ul9uLJUM(list5, map10, j10, nccOKIk2y.ezDzCv6.oi1me3gJ, nccOKIk2y.ezDzCv6.QsFrG);
            map6 = map10;
            j4 = j10;
            long j11 = j2;
            map5 = map3;
            j5 = j11;
            if (!ul9uLJUM.equals(nccOKIk2y.ezDzCv6.ul9uLJUM(list5, map5, j11, nccOKIk2y.ezDzCv6.oi1me3gJ, nccOKIk2y.ezDzCv6.QsFrG)) && (!z2 || !set2.isEmpty())) {
                for (String str6 : set2) {
                    Iterator it12 = list5.iterator();
                    while (true) {
                        if (!it12.hasNext()) {
                            z5 = Ads_z4;
                            obj4 = null;
                            break;
                        }
                        obj4 = it12.next();
                        z5 = Ads_z4;
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj4).f6rOkeW, str6)) {
                            break;
                        }
                        Ads_z4 = z5;
                    }
                    wrznDVW wrzndvw5 = (wrznDVW) obj4;
                    if (wrzndvw5 != null) {
                        z6 = true;
                        if (wrzndvw5.ETXmI) {
                            break;
                        }
                    } else {
                        z6 = true;
                    }
                    if (xuhRWx0Hg.UgSSdblux((List) map2.get(str6))) {
                        break;
                    }
                    Ads_z4 = z5;
                }
            }
            z5 = Ads_z4;
        }
        z6 = false;
        if (!z5 && !z6) {
            return isrlw8zyg4;
        }
        list5.getClass();
        HashSet hashSet2 = new HashSet();
        for (wrznDVW wrzndvw6 : list5) {
            String str7 = wrzndvw6.ul9uLJUM instanceof Qcmk62 ? wrzndvw6.f6rOkeW : null;
            if (str7 != null) {
                hashSet2.add(str7);
            }
        }
        Set ETXmI = PoseTrack_Ws70Ncn.ETXmI(list5, set3);
        return oq9Xze3p.w1oFEcp8(new xJ46S0Zd(j4, EffectDef_p54LN8d.NypfFTf(map6, map, ETXmI, hashSet2), map7), new xJ46S0Zd(j5, EffectDef_p54LN8d.NypfFTf(map5, map, ETXmI, hashSet2), ezDzCv62));
    }

    public final int lfEweIeJ() {
        return LjzdkTaiR().QVd7WzeM;
    }

    public final int nRQYckxJL(wrznDVW wrzndvw, long j) {
        boolean Ads_z;
        GLRender_qv0 efpUr = efpUr();
        wrzndvw.getClass();
        RBMrQ CaRhJh1 = ((GLRender_qcMlACWN) efpUr.ADIKda).CaRhJh1(j, false);
        if (CaRhJh1 == null) {
            return 0;
        }
        wrznDVW ul9uLJUM = CaRhJh1.ul9uLJUM(wrzndvw.f6rOkeW);
        if (ul9uLJUM != null) {
            wrzndvw = ul9uLJUM;
        }
        Map map = CaRhJh1.whjgU;
        List<wrznDVW> list = (List) ((Map) CaRhJh1.AAWjF6fH.getValue()).get(CaRhJh1.l844Z(wrzndvw));
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        int i = 0;
        for (wrznDVW wrzndvw2 : list) {
            int hashCode = (wrzndvw2.hashCode() + (i * 31)) * 31;
            Object obj = map.get(wrzndvw2.f6rOkeW);
            int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
            HashSet hashSet = new HashSet();
            wrznDVW wrzndvw3 = wrzndvw2;
            do {
                String str = wrzndvw3.f6rOkeW;
                if (!hashSet.add(str) || EffectDef_kpF3wsvz.efpUr(CaRhJh1.l844Z.get(str), Boolean.FALSE) || !wrzndvw3.K9OlLG(CaRhJh1.ezDzCv6, CaRhJh1.ul9uLJUM)) {
                    break;
                }
                String str2 = wrzndvw3.AAWjF6fH;
                if (str2 == null) {
                    Ads_z = true;
                    break;
                }
                wrzndvw3 = CaRhJh1.ul9uLJUM(str2);
            } while (wrzndvw3 != null);
            Ads_z = false;
            i = Boolean.hashCode(Ads_z) + hashCode2;
            String str3 = wrzndvw2.AAWjF6fH;
            HashSet hashSet2 = new HashSet();
            while (str3 != null && hashSet2.add(str3)) {
                wrznDVW wrzndvw4 = (wrznDVW) CaRhJh1.HFMOOd6dn.get(str3);
                if (wrzndvw4 == null) {
                    break;
                }
                int hashCode3 = (wrzndvw4.hashCode() + (i * 31)) * 31;
                Object obj2 = map.get(str3);
                i = (obj2 != null ? obj2.hashCode() : 0) + hashCode3;
                str3 = wrzndvw4.AAWjF6fH;
            }
        }
        return i;
    }

    public final GLRender_JSgGb7 nccOKIk2y() {
        GLRender_JSgGb7 jSgGb7 = this.ADIKda;
        if (jSgGb7 != null) {
            return jSgGb7;
        }
        EffectDef_kpF3wsvz.IlzY9q("layer");
        throw null;
    }

    public final void nxY6Wnl(long j, long j2, List list, Map map, Set set) {
        Iterator it;
        UI_ld9AgrP2i JDp16 = JDp16();
        list.getClass();
        map.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        ArrayList arrayList = new ArrayList(2);
        Iterator it2 = list.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            wrznDVW wrzndvw = (wrznDVW) it2.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            String str = wrzndvw.f6rOkeW;
            FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
            if (fLGIkr != null && (!EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE) || set.contains(str))) {
                if (wrzndvw.K9OlLG(j, j2)) {
                    if (set.contains(str)) {
                        i++;
                    }
                    if (set.contains(str)) {
                        GLRender_qcMlACWN.jFnKp(qcmlacwn, wrzndvw, fLGIkr, j);
                    }
                } else {
                    it = it2;
                    long j3 = wrzndvw.pCMOplmOO - j;
                    if (0 <= j3 && j3 < 2501) {
                        arrayList.add(new DataModel_yluye(Long.valueOf(j3), wrzndvw));
                    }
                    it2 = it;
                }
            }
            it = it2;
            it2 = it;
        }
        int min = Math.min(qcmlacwn.IexGxNR, qcmlacwn.BeCsUfuE);
        if (min < 1) {
            min = 1;
        }
        int min2 = Math.min(2, min - Math.max(i, 1));
        int i2 = min2 >= 0 ? min2 : 0;
        if (arrayList.size() > 1) {
            ZX2rm3VDs.CaRhJh1(arrayList, new Z7Ehm3(14));
        }
        Iterator it3 = BVWVeKmIb.tDwmhV29(arrayList, i2).iterator();
        while (it3.hasNext()) {
            wrznDVW wrzndvw2 = (wrznDVW) ((DataModel_yluye) it3.next()).AAWjF6fH;
            BR5hKZl9 bR5hKZl92 = wrzndvw2.ul9uLJUM;
            FLGIkr fLGIkr2 = bR5hKZl92 instanceof FLGIkr ? (FLGIkr) bR5hKZl92 : null;
            if (fLGIkr2 != null) {
                GLRender_qcMlACWN.jFnKp(qcmlacwn, wrzndvw2, fLGIkr2, wrzndvw2.pCMOplmOO);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x068a A[LOOP:22: B:278:0x0688->B:279:0x068a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0741 A[LOOP:26: B:323:0x073f->B:324:0x0741, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0797 A[LOOP:28: B:338:0x0791->B:340:0x0797, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07d7 A[LOOP:30: B:354:0x07d5->B:355:0x07d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0824 A[LOOP:32: B:369:0x081e->B:371:0x0824, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0651 A[EDGE_INSN: B:375:0x0651->B:266:0x0651 BREAK  A[LOOP:19: B:247:0x05de->B:264:0x0644], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [u3kuG] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(long j, long j2, List list) {
        int i;
        long j3;
        ?? r0;
        int size;
        int min;
        int size2;
        int i2;
        int size3;
        int i3;
        int size4;
        int i4;
        Map.Entry entry;
        Object next;
        Object next2;
        int i5;
        PoseTrack_gUo9vfan guo9vfan;
        UI_ld9AgrP2i JDp16 = JDp16();
        list.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        qcmlacwn.ETXmI.getClass();
        GLRender_q04aYW q04ayw = qcmlacwn.v1apS;
        long j4 = Long.MIN_VALUE;
        if (q04ayw != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wrznDVW wrzndvw = (wrznDVW) it.next();
                if (wrzndvw.ul9uLJUM instanceof uPkbNEF) {
                    lfMxK lfEweIeJ = qcmlacwn.lfEweIeJ(wrzndvw, j == Long.MIN_VALUE ? qcmlacwn.ezDzCv6.rinpGNjq6 : j);
                    if (lfEweIeJ != null) {
                        guo9vfan = lfEweIeJ.f6rOkeW;
                        if (guo9vfan == null) {
                            arrayList.add(guo9vfan);
                        }
                    }
                }
                guo9vfan = null;
                if (guo9vfan == null) {
                }
            }
            q04ayw.j8bBm6Bc(BVWVeKmIb.veVFw0SX(arrayList));
        }
        int i6 = 0;
        if (!((HashMap) qcmlacwn.ezDzCv6.Wfzx5PyIL.AAWjF6fH).isEmpty() || qcmlacwn.tGbU5au != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (EffectDef_s4NUsDJA4.ETXmI((wrznDVW) obj)) {
                    arrayList2.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            int size5 = arrayList2.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                hashSet.add(((wrznDVW) obj2).f6rOkeW);
            }
            g6 g6Var = qcmlacwn.ezDzCv6.Wfzx5PyIL;
            g6Var.getClass();
            ((HashMap) g6Var.AAWjF6fH).keySet().retainAll(hashSet);
            if (hashSet.isEmpty()) {
                GLRender_bc9lbTAx bc9lbtax = qcmlacwn.tGbU5au;
                if (bc9lbtax != null) {
                    bc9lbtax.ezDzCv6();
                }
                qcmlacwn.tGbU5au = null;
            }
            GLRender_bc9lbTAx bc9lbtax2 = qcmlacwn.tGbU5au;
            if (bc9lbtax2 != null) {
                WorkMgr_w0 w0Var = bc9lbtax2.ADIKda;
                w0Var.ETXmI();
                XsqtT4 xsqtT4 = bc9lbtax2.AAWjF6fH;
                if (xsqtT4 == null || !w0Var.pCMOplmOO(xsqtT4)) {
                    bc9lbtax2.AAWjF6fH = null;
                }
            }
        }
        if (!qcmlacwn.JDp16.nxY6Wnl.isEmpty() || !qcmlacwn.JDp16.vnhhF08tq.isEmpty() || !qcmlacwn.JDp16.w1oFEcp8.isEmpty() || !qcmlacwn.JDp16.UhKhm3qDn.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (((wrznDVW) obj3).ul9uLJUM instanceof WqvhZ9) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
            int size6 = arrayList3.size();
            int Ads_i8 = 0;
            while (Ads_i8 < size6) {
                Object obj4 = arrayList3.get(Ads_i8);
                Ads_i8++;
                arrayList4.add(((wrznDVW) obj4).f6rOkeW);
            }
            Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList4);
            Set keySet = qcmlacwn.JDp16.nxY6Wnl.keySet();
            keySet.getClass();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : keySet) {
                if (!veVFw0SX.contains((String) obj5)) {
                    arrayList5.add(obj5);
                }
            }
            Iterator it2 = BVWVeKmIb.ChGta(arrayList5).iterator();
            while (it2.hasNext()) {
                KZP45 kzp45 = (KZP45) qcmlacwn.JDp16.nxY6Wnl.remove((String) it2.next());
                if (kzp45 != null) {
                    qcmlacwn.VqSO4Lt.whjgU(1, new int[]{kzp45.f6rOkeW});
                }
            }
            Set set = veVFw0SX;
            qcmlacwn.JDp16.vnhhF08tq.keySet().retainAll(set);
            qcmlacwn.JDp16.udFZ2CUi.keySet().retainAll(set);
            Set keySet2 = qcmlacwn.JDp16.w1oFEcp8.keySet();
            keySet2.getClass();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj6 : keySet2) {
                if (!veVFw0SX.contains((String) obj6)) {
                    arrayList6.add(obj6);
                }
            }
            Iterator it3 = BVWVeKmIb.ChGta(arrayList6).iterator();
            while (it3.hasNext()) {
                HXViayZ hXViayZ = (HXViayZ) qcmlacwn.JDp16.w1oFEcp8.remove((String) it3.next());
                if (hXViayZ != null) {
                    qcmlacwn.VqSO4Lt.whjgU(1, new int[]{hXViayZ.f6rOkeW});
                }
            }
            qcmlacwn.JDp16.UhKhm3qDn.keySet().retainAll(set);
            qcmlacwn.JDp16.EdgpIq.keySet().retainAll(set);
            qcmlacwn.JDp16.kYyJL6z.keySet().retainAll(set);
        }
        GLRender_OJUnVTXYQ oJUnVTXYQ = qcmlacwn.O6GpiiET;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list) {
            if (!((wrznDVW) obj7).wZgCypW.isEmpty()) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        int size7 = arrayList7.size();
        int UI_i9 = 0;
        while (UI_i9 < size7) {
            Object obj8 = arrayList7.get(UI_i9);
            UI_i9++;
            String str = ((wrznDVW) obj8).f6rOkeW;
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(str, v9PYFr2V.AAWjF6fH(str, "#pre")), arrayList8);
        }
        Set veVFw0SX2 = BVWVeKmIb.veVFw0SX(arrayList8);
        oJUnVTXYQ.getClass();
        HashMap hashMap = (HashMap) oJUnVTXYQ.yzolvGg;
        if (!hashMap.isEmpty()) {
            Set keySet3 = hashMap.keySet();
            keySet3.getClass();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj9 : keySet3) {
                if (!veVFw0SX2.contains((String) obj9)) {
                    arrayList9.add(obj9);
                }
            }
            Iterator it4 = BVWVeKmIb.ChGta(arrayList9).iterator();
            while (it4.hasNext()) {
                bCrQ6rI8 bcrq6ri8 = (bCrQ6rI8) hashMap.remove((String) it4.next());
                if (bcrq6ri8 != null && (i5 = bcrq6ri8.ul9uLJUM) != 0) {
                    GLES20.glDeleteTextures(1, new int[]{i5}, 0);
                }
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj10 : list) {
            if (((wrznDVW) obj10).ul9uLJUM instanceof FLGIkr) {
                arrayList10.add(obj10);
            }
        }
        ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(arrayList10, 10));
        int size8 = arrayList10.size();
        int i10 = 0;
        while (i10 < size8) {
            Object obj11 = arrayList10.get(i10);
            i10++;
            arrayList11.add(((wrznDVW) obj11).f6rOkeW);
        }
        Set veVFw0SX3 = BVWVeKmIb.veVFw0SX(arrayList11);
        Set keySet4 = qcmlacwn.rDKpR1.keySet();
        keySet4.getClass();
        ArrayList arrayList12 = new ArrayList();
        for (Object obj12 : keySet4) {
            if (!veVFw0SX3.contains((String) obj12)) {
                arrayList12.add(obj12);
            }
        }
        for (String str2 : BVWVeKmIb.ChGta(arrayList12)) {
            str2.getClass();
            qcmlacwn.UhKhm3qDn(str2);
        }
        if (!qcmlacwn.HyZdy.isEmpty()) {
            qcmlacwn.HyZdy.keySet().retainAll(veVFw0SX3);
        }
        Set keySet5 = qcmlacwn.j8bBm6Bc.keySet();
        keySet5.getClass();
        ArrayList arrayList13 = new ArrayList();
        for (Object obj13 : keySet5) {
            if (!veVFw0SX3.contains((String) obj13)) {
                arrayList13.add(obj13);
            }
        }
        for (String str3 : BVWVeKmIb.ChGta(arrayList13)) {
            HashMap hashMap2 = qcmlacwn.j8bBm6Bc;
            str3.getClass();
            qcmlacwn.EdgpIq(str3, hashMap2);
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            wrznDVW wrzndvw2 = (wrznDVW) it5.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
            FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
            if (fLGIkr != null) {
                DataModel_yluye IlzY9q = qcmlacwn.IlzY9q(fLGIkr);
                int intValue = ((Number) IlzY9q.ADIKda).intValue();
                int intValue2 = ((Number) IlzY9q.AAWjF6fH).intValue();
                wd8jH wd8jh = (wd8jH) qcmlacwn.rDKpR1.get(wrzndvw2.f6rOkeW);
                if (wd8jh != null && (wd8jh.l844Z != intValue || wd8jh.UgSSdblux != intValue2)) {
                    qcmlacwn.UhKhm3qDn(wrzndvw2.f6rOkeW);
                }
                wd8jH wd8jh2 = (wd8jH) qcmlacwn.j8bBm6Bc.get(wrzndvw2.f6rOkeW);
                if (wd8jh2 != null && (wd8jh2.l844Z != intValue || wd8jh2.UgSSdblux != intValue2)) {
                    qcmlacwn.EdgpIq(wrzndvw2.f6rOkeW, qcmlacwn.j8bBm6Bc);
                }
            }
        }
        while (true) {
            int size9 = qcmlacwn.j8bBm6Bc.size();
            if (qcmlacwn.wZgCypW.w1oFEcp8 != null) {
                int min2 = Math.min(qcmlacwn.IexGxNR, qcmlacwn.BeCsUfuE);
                if (min2 < 1) {
                    min2 = 1;
                }
                i = Math.max(2, min2);
            } else {
                i = 2;
            }
            if (size9 <= i) {
                j3 = j4;
                break;
            }
            Set entrySet = qcmlacwn.j8bBm6Bc.entrySet();
            entrySet.getClass();
            ArrayList arrayList14 = new ArrayList();
            for (Object obj14 : entrySet) {
                long j5 = j4;
                if (((wd8jH) ((Map.Entry) obj14).getValue()).wZgCypW < qcmlacwn.Nz1TwXGk) {
                    arrayList14.add(obj14);
                }
                j4 = j5;
            }
            j3 = j4;
            Iterator it6 = arrayList14.iterator();
            if (it6.hasNext()) {
                next2 = it6.next();
                if (it6.hasNext()) {
                    long j6 = ((wd8jH) ((Map.Entry) next2).getValue()).wZgCypW;
                    do {
                        Object next3 = it6.next();
                        long j7 = ((wd8jH) ((Map.Entry) next3).getValue()).wZgCypW;
                        if (j6 > j7) {
                            next2 = next3;
                            j6 = j7;
                        }
                    } while (it6.hasNext());
                }
            } else {
                next2 = null;
            }
            Map.Entry entry2 = (Map.Entry) next2;
            if (entry2 == null) {
                break;
            }
            HashMap hashMap3 = qcmlacwn.j8bBm6Bc;
            Object key = entry2.getKey();
            key.getClass();
            qcmlacwn.EdgpIq((String) key, hashMap3);
            j4 = j3;
        }
        if (!qcmlacwn.jFnKp.isEmpty()) {
            Iterator it7 = qcmlacwn.jFnKp.iterator();
            while (it7.hasNext()) {
                qcmlacwn.UhKhm3qDn((String) it7.next());
                Set entrySet2 = qcmlacwn.rDKpR1.entrySet();
                entrySet2.getClass();
                ArrayList arrayList15 = new ArrayList();
                for (Object obj15 : entrySet2) {
                    if (((wd8jH) ((Map.Entry) obj15).getValue()).wZgCypW < qcmlacwn.Nz1TwXGk) {
                        arrayList15.add(obj15);
                    }
                }
                Iterator it8 = arrayList15.iterator();
                if (it8.hasNext()) {
                    next = it8.next();
                    if (it8.hasNext()) {
                        long j8 = ((wd8jH) ((Map.Entry) next).getValue()).wZgCypW;
                        do {
                            Object next4 = it8.next();
                            long j9 = ((wd8jH) ((Map.Entry) next4).getValue()).wZgCypW;
                            if (j8 > j9) {
                                next = next4;
                                j8 = j9;
                            }
                        } while (it8.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry3 = (Map.Entry) next;
                if (entry3 != null) {
                    Object key2 = entry3.getKey();
                    key2.getClass();
                    qcmlacwn.UhKhm3qDn((String) key2);
                }
            }
            qcmlacwn.jFnKp.clear();
        }
        if (j != j3) {
            int size10 = qcmlacwn.rDKpR1.size();
            int min3 = Math.min(qcmlacwn.IexGxNR, qcmlacwn.BeCsUfuE);
            if (min3 < 1) {
                min3 = 1;
            }
            if (size10 > min3) {
                ArrayList arrayList16 = new ArrayList();
                for (Object obj16 : list) {
                    wrznDVW wrzndvw3 = (wrznDVW) obj16;
                    if ((wrzndvw3.ul9uLJUM instanceof FLGIkr) && wrzndvw3.K9OlLG(j, j2)) {
                        arrayList16.add(obj16);
                    }
                }
                r0 = new HashSet();
                int size11 = arrayList16.size();
                int i11 = 0;
                while (i11 < size11) {
                    Object obj17 = arrayList16.get(i11);
                    i11++;
                    r0.add(((wrznDVW) obj17).f6rOkeW);
                }
                while (true) {
                    size = qcmlacwn.rDKpR1.size();
                    min = Math.min(qcmlacwn.IexGxNR, qcmlacwn.BeCsUfuE);
                    if (min < 1) {
                        min = 1;
                    }
                    if (size > min) {
                        break;
                    }
                    Set entrySet3 = qcmlacwn.rDKpR1.entrySet();
                    entrySet3.getClass();
                    ArrayList arrayList17 = new ArrayList();
                    for (Object obj18 : entrySet3) {
                        if (((wd8jH) ((Map.Entry) obj18).getValue()).wZgCypW < qcmlacwn.Nz1TwXGk) {
                            arrayList17.add(obj18);
                        }
                    }
                    entry = (Map.Entry) BVWVeKmIb.s58UT5AXy(arrayList17, Timeline_vOY1MgJ.ETXmI(new qg4dZRcm(i6, r0), new PoseTrack_ySJ5HDW(17)));
                    if (entry == null) {
                        break;
                    }
                    Object key3 = entry.getKey();
                    key3.getClass();
                    qcmlacwn.UhKhm3qDn((String) key3);
                }
                qcmlacwn.Nz1TwXGk++;
                ArrayList arrayList18 = new ArrayList();
                for (Object obj19 : list) {
                    if (((wrznDVW) obj19).ul9uLJUM instanceof bDB2c) {
                        arrayList18.add(obj19);
                    }
                }
                ArrayList arrayList19 = new ArrayList(vughN.nRQYckxJL(arrayList18, 10));
                size2 = arrayList18.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj20 = arrayList18.get(i2);
                    i2++;
                    arrayList19.add(((wrznDVW) obj20).f6rOkeW);
                }
                Set veVFw0SX4 = BVWVeKmIb.veVFw0SX(arrayList19);
                Set keySet6 = qcmlacwn.JDp16.efpUr.f6rOkeW.keySet();
                keySet6.getClass();
                ArrayList arrayList20 = new ArrayList();
                for (Object obj21 : keySet6) {
                    if (!veVFw0SX4.contains((String) obj21)) {
                        arrayList20.add(obj21);
                    }
                }
                for (String str4 : BVWVeKmIb.ChGta(arrayList20)) {
                    GLRender_JSgGb7 jSgGb7 = qcmlacwn.JDp16;
                    jSgGb7.getClass();
                    str4.getClass();
                    v02Ru v02ru = (v02Ru) jSgGb7.efpUr.f6rOkeW(str4);
                    if (v02ru != null) {
                        v02ru.f6rOkeW.ezDzCv6();
                        if (v02ru.ezDzCv6 && (i4 = v02ru.whjgU) != 0) {
                            jSgGb7.l844Z.whjgU(1, new int[]{i4});
                        }
                    }
                }
                ArrayList arrayList21 = new ArrayList();
                for (Object obj22 : list) {
                    BR5hKZl9 bR5hKZl92 = ((wrznDVW) obj22).ul9uLJUM;
                    qcmlacwn.ezDzCv6.getClass();
                    if (xuhRWx0Hg.ADIKda(bR5hKZl92)) {
                        arrayList21.add(obj22);
                    }
                }
                ArrayList arrayList22 = new ArrayList(vughN.nRQYckxJL(arrayList21, 10));
                size3 = arrayList21.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj23 = arrayList21.get(i3);
                    i3++;
                    arrayList22.add(((wrznDVW) obj23).f6rOkeW);
                }
                Set veVFw0SX5 = BVWVeKmIb.veVFw0SX(arrayList22);
                Set keySet7 = qcmlacwn.JDp16.wG8XtF.keySet();
                keySet7.getClass();
                ArrayList arrayList23 = new ArrayList();
                for (Object obj24 : keySet7) {
                    String str5 = (String) obj24;
                    str5.getClass();
                    if (!veVFw0SX5.contains(FrFCZD.RB9Whqf(str5, '#', str5))) {
                        arrayList23.add(obj24);
                    }
                }
                for (String str6 : BVWVeKmIb.ChGta(arrayList23)) {
                    str6.getClass();
                    qcmlacwn.JDp16.x54gS(str6);
                }
                ArrayList arrayList24 = new ArrayList();
                for (Object obj25 : list) {
                    if (((wrznDVW) obj25).ul9uLJUM instanceof yNf4kkN) {
                        arrayList24.add(obj25);
                    }
                }
                ArrayList arrayList25 = new ArrayList(vughN.nRQYckxJL(arrayList24, 10));
                size4 = arrayList24.size();
                while (i6 < size4) {
                    Object obj26 = arrayList24.get(i6);
                    i6++;
                    arrayList25.add(((wrznDVW) obj26).f6rOkeW);
                }
                Set veVFw0SX6 = BVWVeKmIb.veVFw0SX(arrayList25);
                Set keySet8 = qcmlacwn.rGxYDgGQl.AAWjF6fH.keySet();
                keySet8.getClass();
                ArrayList arrayList26 = new ArrayList();
                for (Object obj27 : keySet8) {
                    if (!veVFw0SX6.contains((String) obj27)) {
                        arrayList26.add(obj27);
                    }
                }
                for (String str7 : BVWVeKmIb.ChGta(arrayList26)) {
                    str7.getClass();
                    qcmlacwn.vnhhF08tq(str7);
                }
            }
        }
        r0 = u3kuG.ADIKda;
        while (true) {
            size = qcmlacwn.rDKpR1.size();
            min = Math.min(qcmlacwn.IexGxNR, qcmlacwn.BeCsUfuE);
            if (min < 1) {
            }
            if (size > min) {
            }
            Object key32 = entry.getKey();
            key32.getClass();
            qcmlacwn.UhKhm3qDn((String) key32);
        }
        qcmlacwn.Nz1TwXGk++;
        ArrayList arrayList182 = new ArrayList();
        while (r1.hasNext()) {
        }
        ArrayList arrayList192 = new ArrayList(vughN.nRQYckxJL(arrayList182, 10));
        size2 = arrayList182.size();
        i2 = 0;
        while (i2 < size2) {
        }
        Set veVFw0SX42 = BVWVeKmIb.veVFw0SX(arrayList192);
        Set keySet62 = qcmlacwn.JDp16.efpUr.f6rOkeW.keySet();
        keySet62.getClass();
        ArrayList arrayList202 = new ArrayList();
        while (r1.hasNext()) {
        }
        while (r0.hasNext()) {
        }
        ArrayList arrayList212 = new ArrayList();
        while (r1.hasNext()) {
        }
        ArrayList arrayList222 = new ArrayList(vughN.nRQYckxJL(arrayList212, 10));
        size3 = arrayList212.size();
        i3 = 0;
        while (i3 < size3) {
        }
        Set veVFw0SX52 = BVWVeKmIb.veVFw0SX(arrayList222);
        Set keySet72 = qcmlacwn.JDp16.wG8XtF.keySet();
        keySet72.getClass();
        ArrayList arrayList232 = new ArrayList();
        while (r1.hasNext()) {
        }
        while (r0.hasNext()) {
        }
        ArrayList arrayList242 = new ArrayList();
        while (r1.hasNext()) {
        }
        ArrayList arrayList252 = new ArrayList(vughN.nRQYckxJL(arrayList242, 10));
        size4 = arrayList242.size();
        while (i6 < size4) {
        }
        Set veVFw0SX62 = BVWVeKmIb.veVFw0SX(arrayList252);
        Set keySet82 = qcmlacwn.rGxYDgGQl.AAWjF6fH.keySet();
        keySet82.getClass();
        ArrayList arrayList262 = new ArrayList();
        while (r1.hasNext()) {
        }
        while (r0.hasNext()) {
        }
    }

    public final boolean qLct9R1Ik() {
        wGMl1V wgml1v = this.UhKhm3qDn;
        Iterator it = this.A05T2PMh.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            long longValue = ((Number) entry.getKey()).longValue();
            if (wgml1v != null) {
                long j = wgml1v.ADIKda;
                long j2 = this.whjgU.v1apS;
                if (longValue >= j / j2 && longValue <= wgml1v.AAWjF6fH / j2) {
                }
            }
            EdgpIq(((Yq3eB) entry.getValue()).f6rOkeW);
            it.remove();
            return true;
        }
        return false;
    }

    public final int rDKpR1() {
        return LjzdkTaiR().ETXmI;
    }

    public final int rGxYDgGQl(int i, wrznDVW wrzndvw, List list, long j) {
        aqA7R rj2oTU;
        GLRender_lntaN wG8XtF = wG8XtF();
        if (list != null && xuhRWx0Hg.UgSSdblux(list)) {
            float f = (j - wrzndvw.pCMOplmOO) / 1000.0f;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
                List list2 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                if (whjgU != null && whjgU.qLct9R1Ik == rNQUL1DZ.PARTICLES && (rj2oTU = wG8XtF.rj2oTU(wrzndvw, whjgU, xke4AdRM.whjgU, f)) != null) {
                    i = (i * 31) + Arrays.hashCode((float[]) rj2oTU.f6rOkeW);
                }
            }
        }
        return i;
    }

    public final int rinpGNjq6(long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        boolean Ads_z;
        bGT0H10G vm8bbaTX;
        u3kuG u3kug;
        long j3;
        boolean K9OlLG;
        u3kuG u3kug2;
        int i;
        long j4;
        boolean K9OlLG2;
        u3kuG u3kug3 = u3kuG.ADIKda;
        int hashCode = Long.hashCode(j2) + 31;
        Collection values = map4.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator it = values.iterator();
            while (it.hasNext()) {
                if (!EffectDef_sZJ9jWcP.v1apS((List) it.next()).isEmpty()) {
                    Ads_z = true;
                    break;
                }
            }
        }
        Ads_z = false;
        Iterator it2 = list.iterator();
        int i2 = hashCode;
        while (it2.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it2.next();
            if (Ads_z) {
                int O6GpiiET = O6GpiiET(i2, wrzndvw, map, map3, map4, j) * 31;
                Boolean bool = (Boolean) map2.get(wrzndvw.f6rOkeW);
                int hashCode2 = (O6GpiiET + (bool != null ? bool.hashCode() : 0)) * 31;
                String str = wrzndvw.AAWjF6fH;
                int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = wrzndvw.QVd7WzeM;
                int hashCode4 = hashCode3 + (str2 != null ? str2.hashCode() : 0);
                if (xuhRWx0Hg.UgSSdblux((List) map4.get(wrzndvw.f6rOkeW))) {
                    if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                        String str3 = wrzndvw.f6rOkeW;
                        j4 = j;
                        u3kug2 = u3kug3;
                        K9OlLG2 = pE6DD.pCMOplmOO(list, str3, j4, j2, u3kug2);
                    } else {
                        j4 = j;
                        u3kug2 = u3kug3;
                        K9OlLG2 = wrzndvw.K9OlLG(j4, j2);
                    }
                    if (K9OlLG2) {
                        i = rGxYDgGQl(hashCode4, wrzndvw, (List) map4.get(wrzndvw.f6rOkeW), j4);
                        u3kug = u3kug2;
                        i2 = i;
                    }
                } else {
                    u3kug2 = u3kug3;
                }
                i = hashCode4;
                u3kug = u3kug2;
                i2 = i;
            } else {
                u3kuG u3kug4 = u3kug3;
                int i3 = i2;
                if (EffectDef_kpF3wsvz.efpUr(map2.get(wrzndvw.f6rOkeW), Boolean.FALSE)) {
                    u3kug = u3kug4;
                } else {
                    if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                        String str4 = wrzndvw.f6rOkeW;
                        j3 = j;
                        K9OlLG = pE6DD.pCMOplmOO(list, str4, j3, j2, u3kug4);
                        u3kug = u3kug4;
                    } else {
                        j3 = j;
                        u3kug = u3kug4;
                        K9OlLG = wrzndvw.K9OlLG(j3, j2);
                    }
                    if (K9OlLG) {
                        i2 = rGxYDgGQl(O6GpiiET(i3, wrzndvw, map, map3, map4, j3), wrzndvw, (List) map4.get(wrzndvw.f6rOkeW), j);
                    }
                }
                i2 = i3;
            }
            u3kug3 = u3kug;
        }
        int hashCode5 = (this.whjgU.ul9uLJUM(list, map, j, j2, map2).hashCode() + (i2 * 31)) * 31;
        GLRender_JSgGb7 nccOKIk2y = nccOKIk2y();
        if (nccOKIk2y.ezDzCv6.M2b6zB == null && (vm8bbaTX = EffectDef_p54LN8d.vm8bbaTX(list, j, j2, map2, nccOKIk2y.ezDzCv6.wZgCypW)) != null) {
            String str5 = vm8bbaTX.whjgU;
            m9fuUr m9fuur = str5 != null ? (m9fuUr) map.get(str5) : null;
            r10 = (m9fuur != null ? m9fuur.hashCode() : 0) + (vm8bbaTX.hashCode() * 31);
        }
        return ((((Float.hashCode(this.whjgU.qLct9R1Ik) + ((this.whjgU.VqSO4Lt.hashCode() + ((hashCode5 + r10) * 31)) * 31)) * 31) + MotionBlurLayerManager.getLayerShutterConfigHash()) * 31) + LayerStyleManager.getGlobalStyleVersion();
    }

    public final void rj2oTU() {
        int[] iArr = this.OOSfM96gc;
        iArr.getClass();
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        if (i > 0) {
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int i6 = iArr[3];
            int i7 = iArr[4];
            this.A05T2PMh.size();
        }
        vgE25n5N.OR3ZV9Ue(0, iArr);
        this.ofb4fG = -1L;
        this.Wfzx5PyIL = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tGbU5au() {
        long j;
        long uptimeMillis = SystemClock.uptimeMillis();
        xuhRWx0Hg xuhrwx0hg = this.whjgU;
        if (!xuhrwx0hg.s58UT5AXy) {
            if (xuhrwx0hg.ABtCvv) {
                j = 96;
            } else if (this.Kw4VCW3 == 0 && this.DVehOvVpO != 0 && uptimeMillis - this.DVehOvVpO < 4000) {
                j = 64;
            }
            if (j > 0) {
                long j2 = uptimeMillis - this.KGq6Kc274;
                if (j2 < j) {
                    if (this.whjgU.ABtCvv) {
                        return false;
                    }
                    vm8bbaTX(j - j2);
                    return false;
                }
            }
            this.KGq6Kc274 = uptimeMillis;
            return true;
        }
        j = 0;
        if (j > 0) {
        }
        this.KGq6Kc274 = uptimeMillis;
        return true;
    }

    public final boolean u7AVZt5() {
        return this.whjgU.LjzdkTaiR;
    }

    public final boolean udFZ2CUi(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j2 = this.vw9q9qHLp;
        if (uptimeMillis < j2) {
            vm8bbaTX(j2 - uptimeMillis);
            return false;
        }
        long j3 = this.Kw4VCW3;
        if (j3 == 0) {
            return false;
        }
        long j4 = uptimeMillis - j3;
        if (j4 < 700) {
            vm8bbaTX(700 - j4);
            return false;
        }
        if (!this.whjgU.tGbU5au) {
            long j5 = uptimeMillis - this.NrZbcH;
            if (j5 >= 32) {
                return true;
            }
            vm8bbaTX(32 - j5);
            return false;
        }
        long j6 = uptimeMillis - j;
        long j7 = this.RB9Whqf;
        if (j6 + j7 <= 12) {
            return true;
        }
        this.RB9Whqf = (j7 * 7) / 8;
        return false;
    }

    public final void ul9uLJUM(int i, int[] iArr) {
        int i2;
        GLRender_GX4rmNf LjzdkTaiR = LjzdkTaiR();
        GLRender_DoSOwRon doSOwRon = LjzdkTaiR.ul9uLJUM.UgSSdblux;
        if (doSOwRon != null && (i2 = LjzdkTaiR.QVd7WzeM) > 0 && LjzdkTaiR.ETXmI > 0) {
            float f = (iArr[2] / i2) * LjzdkTaiR.UgSSdblux;
            float f2 = (iArr[3] / LjzdkTaiR.ETXmI) * LjzdkTaiR.UgSSdblux;
            float[] fArr = {f * 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2 * 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, (((LjzdkTaiR.HFMOOd6dn + 0.5f) - (f / 2.0f)) * 2.0f) - 1.0f, 1.0f - ((((LjzdkTaiR.pCMOplmOO + 0.5f) - (f2 / 2.0f)) + f2) * 2.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f};
            GLRender_iAknp iaknp = LjzdkTaiR.whjgU;
            int i3 = LjzdkTaiR.QVd7WzeM;
            int i4 = LjzdkTaiR.ETXmI;
            iaknp.getClass();
            GLES20.glViewport(0, 0, i3, i4);
            LjzdkTaiR.HFMOOd6dn(fArr);
            if (i != 0) {
                LjzdkTaiR.ezDzCv6(doSOwRon, 3553, i, fArr, LjzdkTaiR.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 0);
            }
        }
    }

    public final boolean v1apS() {
        return this.whjgU.tGbU5au;
    }

    public final void vm8bbaTX(long j) {
        if (this.hRCPsn || this.whjgU.UhKhm3qDn) {
            return;
        }
        this.hRCPsn = true;
        this.ezDzCv6.ezDzCv6(EffectDef_p54LN8d.BeCsUfuE(j, 8L, 1000L), new Y0PHfW(this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean vnhhF08tq(long j, long j2, List list, Map map, Set set) {
        Iterator it;
        wrznDVW wrzndvw;
        boolean Ads_z;
        long j3 = j;
        UI_ld9AgrP2i JDp16 = JDp16();
        list.getClass();
        map.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        ArrayList arrayList = new ArrayList(4);
        qcmlacwn.wZgCypW.JYycKj = false;
        Iterator it2 = list.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            wrznDVW wrzndvw2 = (wrznDVW) it2.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
            FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
            if (fLGIkr != null && set.contains(wrzndvw2.f6rOkeW) && wrzndvw2.K9OlLG(j3, j2)) {
                wd8jH VqSO4Lt = qcmlacwn.VqSO4Lt(qcmlacwn.rDKpR1, wrzndvw2.f6rOkeW, fLGIkr);
                if (!VqSO4Lt.ul9uLJUM.nccOKIk2y) {
                    long rGxYDgGQl = qcmlacwn.ezDzCv6.rGxYDgGQl(wrzndvw2, fLGIkr, j3);
                    it = it2;
                    long UgSSdblux = qcmlacwn.UgSSdblux(VqSO4Lt, wrzndvw2, fLGIkr, j3, rGxYDgGQl);
                    VqSO4Lt.ul9uLJUM.ADIKda(UgSSdblux, new ADtrlR9(21));
                    qcmlacwn.wG8XtF(VqSO4Lt);
                    if (!VqSO4Lt.ul9uLJUM.HFMOOd6dn || VqSO4Lt.AAWjF6fH.get() == 0) {
                        qcmlacwn.wZgCypW.JYycKj = true;
                    }
                    if (!qcmlacwn.tbvUv(VqSO4Lt, wrzndvw2, fLGIkr, j, rGxYDgGQl)) {
                        GLRender_qcMlACWN qcmlacwn2 = qcmlacwn;
                        boolean z3 = VqSO4Lt.yzolvGg < VqSO4Lt.ul9uLJUM.UgSSdblux;
                        qcmlacwn = qcmlacwn2;
                        long UgSSdblux2 = qcmlacwn.UgSSdblux(VqSO4Lt, wrzndvw2, fLGIkr, j, rGxYDgGQl);
                        if (UgSSdblux2 != UgSSdblux) {
                            wrzndvw = wrzndvw2;
                            VqSO4Lt.ul9uLJUM.ADIKda(UgSSdblux2, new ADtrlR9(22));
                        } else {
                            wrzndvw = wrzndvw2;
                        }
                        if (!z3) {
                            MediaCodec_KRZW7r8 kRZW7r8 = VqSO4Lt.ul9uLJUM;
                            if (!kRZW7r8.u7AVZt5 && !kRZW7r8.nccOKIk2y) {
                                if (SystemClock.uptimeMillis() >= kRZW7r8.K9OlLG.f6rOkeW) {
                                    Ads_z = !kRZW7r8.AAWjF6fH(UgSSdblux2);
                                    if (!Ads_z) {
                                        z2 = true;
                                    }
                                }
                            }
                            Ads_z = false;
                            if (!Ads_z) {
                            }
                        }
                        arrayList.add(new sVVKkv(VqSO4Lt, wrzndvw, fLGIkr, rGxYDgGQl));
                    }
                    j3 = j;
                    it2 = it;
                }
            }
            it = it2;
            j3 = j;
            it2 = it;
        }
        if (arrayList.isEmpty()) {
            return !z2;
        }
        long uptimeMillis = SystemClock.uptimeMillis() + 25;
        while (!arrayList.isEmpty()) {
            long uptimeMillis2 = uptimeMillis - SystemClock.uptimeMillis();
            if (uptimeMillis2 <= 0) {
                break;
            }
            Trace.beginSection("kf:videoWait");
            try {
                synchronized (((sVVKkv) arrayList.get(0)).f6rOkeW.QVd7WzeM) {
                    try {
                        ((sVVKkv) arrayList.get(0)).f6rOkeW.QVd7WzeM.wait(Math.min(uptimeMillis2, 5L));
                    } catch (InterruptedException unused) {
                        Trace.endSection();
                        return false;
                    }
                }
                Trace.endSection();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    sVVKkv svvkkv = (sVVKkv) arrayList.get(i);
                    qcmlacwn.wG8XtF(svvkkv.f6rOkeW);
                    wd8jH wd8jh = svvkkv.f6rOkeW;
                    wd8jh.ul9uLJUM.ADIKda(qcmlacwn.UgSSdblux(wd8jh, svvkkv.whjgU, svvkkv.ezDzCv6, j, svvkkv.ul9uLJUM), new ADtrlR9(23));
                    i = i2;
                }
                kD6XDyk.M2b6zB(arrayList, new wBMUm(qcmlacwn, j, 3));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        return !z2 && arrayList.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03ae, code lost:
    
        if (r2.f6rOkeW(r1.LyrUgTu(r4)) != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03e8, code lost:
    
        if (r9.ezDzCv6.rGxYDgGQl(UI_r6, r12, (long) java.lang.Math.floor((r13 / r1) + 0.5d)) < r4) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c5, code lost:
    
        if (r0 > 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fb, code lost:
    
        if (r0 > r3) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final YAxeHcn2 w1oFEcp8(long j, int i, long j2, List list, Map map, Map map2, dLG4I dlg4i, float[] fArr) {
        i5GJ1UW i5gj1uw;
        int i2;
        YAxeHcn2 yAxeHcn2;
        int i3;
        Map map3;
        Map map4;
        Map map5;
        int i4;
        Integer num;
        long j3;
        long j4;
        Map map6;
        List list2;
        Map map7;
        int i5;
        i5GJ1UW i5gj1uw2;
        boolean Ads_z;
        long j5;
        ArrayList arrayList;
        Map map8;
        int i6;
        long j6;
        boolean z2;
        long j7;
        GLRender_qcMlACWN qcmlacwn;
        List list3;
        Map map9;
        i5GJ1UW i5gj1uw3;
        char c;
        long j8;
        int ordinal;
        sAkN1kFKd sakn1kfkd;
        Map map10;
        Yq3eB yq3eB;
        sAkN1kFKd sakn1kfkd2;
        int i7;
        long j9;
        Set set;
        int Ads_i8;
        long j10 = j2;
        YAxeHcn2 yAxeHcn22 = YAxeHcn2.ADIKda;
        i5GJ1UW i5gj1uw4 = i5GJ1UW.QVd7WzeM;
        i5GJ1UW i5gj1uw5 = i5GJ1UW.ADIKda;
        i5GJ1UW i5gj1uw6 = i5GJ1UW.AAWjF6fH;
        YAxeHcn2 yAxeHcn23 = YAxeHcn2.ETXmI;
        YAxeHcn2 yAxeHcn24 = YAxeHcn2.yzolvGg;
        YAxeHcn2 yAxeHcn25 = YAxeHcn2.QVd7WzeM;
        double d = j * 1000.0d;
        int UI_i9 = i;
        if (UI_i9 < 1) {
            UI_i9 = 1;
        }
        long floor = (long) Math.floor((d / UI_i9) + 0.5d);
        Set set2 = this.whjgU.VIhQS3;
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            YAxeHcn2 yAxeHcn26 = yAxeHcn25;
            String str = wrzndvw.f6rOkeW;
            if (bR5hKZl9 instanceof FLGIkr) {
                if (set2.contains(str) && wrzndvw.K9OlLG(floor, j10)) {
                    i10++;
                    yAxeHcn25 = yAxeHcn26;
                } else if (!EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE)) {
                    Ads_i8 = i10;
                    set = set2;
                    long j11 = j10;
                    j9 = floor;
                    if (pE6DD.wZgCypW(list, wrzndvw, j9, j11, null)) {
                        i10 = Ads_i8 + 1;
                        floor = j9;
                        yAxeHcn25 = yAxeHcn26;
                        set2 = set;
                        j10 = j2;
                    }
                    i10 = Ads_i8;
                    floor = j9;
                    yAxeHcn25 = yAxeHcn26;
                    set2 = set;
                    j10 = j2;
                }
            }
            j9 = floor;
            set = set2;
            Ads_i8 = i10;
            i10 = Ads_i8;
            floor = j9;
            yAxeHcn25 = yAxeHcn26;
            set2 = set;
            j10 = j2;
        }
        YAxeHcn2 yAxeHcn27 = yAxeHcn25;
        long j12 = floor;
        int i11 = i10;
        if (i11 > 0 && this.whjgU.s58UT5AXy && this.kpJ6UDC < 3) {
            long uptimeMillis = this.fOimT - SystemClock.uptimeMillis();
            if (uptimeMillis > 0) {
                vm8bbaTX(uptimeMillis);
                return yAxeHcn24;
            }
        }
        if (i11 > 0) {
            xuhRWx0Hg xuhrwx0hg = this.whjgU;
            if (xuhrwx0hg.s58UT5AXy) {
                if (!xuhrwx0hg.tGbU5au) {
                    i5gj1uw = i5gj1uw4;
                    if (SystemClock.uptimeMillis() >= this.fOimT) {
                        GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) JDp16().AAWjF6fH;
                        if (qcmlacwn2.wZgCypW.w1oFEcp8 != null) {
                            int min = Math.min(qcmlacwn2.IexGxNR, qcmlacwn2.BeCsUfuE);
                            i2 = 1;
                            if (min < 1) {
                                min = 1;
                            }
                            i7 = Math.max(2, min);
                        } else {
                            i2 = 1;
                            i7 = 2;
                        }
                    }
                }
            }
            return yAxeHcn23;
        }
        i5gj1uw = i5gj1uw4;
        i2 = 1;
        long j13 = j12 / this.whjgU.v1apS;
        int HyZdy = HyZdy(j12, list);
        if (this.A05T2PMh.get(Long.valueOf(j13)) == null && (sakn1kfkd2 = (sAkN1kFKd) this.Je7HgT.get(Long.valueOf(j13))) != null && sakn1kfkd2.whjgU == this.K9OlLG && sakn1kfkd2.ezDzCv6 == HyZdy) {
            return yAxeHcn27;
        }
        if (this.whjgU.s58UT5AXy && (yq3eB = (Yq3eB) this.A05T2PMh.get(Long.valueOf(j13))) != null && yq3eB.ezDzCv6 && yq3eB.ul9uLJUM == this.K9OlLG && yq3eB.l844Z == HyZdy && yq3eB.UgSSdblux) {
            return yAxeHcn27;
        }
        Map map11 = (Map) dlg4i.invoke(Long.valueOf(j12));
        Map ezDzCv6 = this.whjgU.ezDzCv6(j12);
        i5GJ1UW i5gj1uw7 = i5gj1uw5;
        List l844Z = l844Z(j12, map11, ezDzCv6);
        dLG4I dlg4i2 = this.whjgU.f8UnRI8;
        if (dlg4i2 == null || (map10 = (Map) dlg4i2.invoke(Long.valueOf(j12))) == null) {
            yAxeHcn2 = yAxeHcn22;
            i3 = i2;
            map3 = map11;
            map4 = map;
            map5 = map2;
        } else {
            yAxeHcn2 = yAxeHcn22;
            i3 = i2;
            map3 = map11;
            map4 = map;
            map5 = map10;
        }
        int rinpGNjq6 = rinpGNjq6(j12, j2, list, map3, map4, map5, ezDzCv6);
        Map map12 = map5;
        Map map13 = map3;
        if (l844Z.size() > i3) {
            rinpGNjq6 = l844Z.hashCode() + (rinpGNjq6 * 31);
        }
        int i12 = rinpGNjq6;
        Yq3eB yq3eB2 = (Yq3eB) this.A05T2PMh.get(Long.valueOf(j13));
        if (yq3eB2 != null && yq3eB2.whjgU == i12 && yq3eB2.ezDzCv6 && yq3eB2.UgSSdblux) {
            if (this.whjgU.s58UT5AXy) {
                yq3eB2.ul9uLJUM = this.K9OlLG;
            }
            return yAxeHcn27;
        }
        if (yq3eB2 == null && (sakn1kfkd = (sAkN1kFKd) this.Je7HgT.get(Long.valueOf(j13))) != null && sakn1kfkd.f6rOkeW == i12) {
            if (this.whjgU.s58UT5AXy) {
                sakn1kfkd.whjgU = this.K9OlLG;
            }
            return yAxeHcn27;
        }
        Long whjgU = whjgU(i12, list, map, ezDzCv6, j12, j2);
        Map map14 = map;
        long j14 = j12;
        Map map15 = ezDzCv6;
        long j15 = j2;
        if (whjgU != null) {
            i4 = i11;
            num = (Integer) ((HashMap) this.VIhQS3.AAWjF6fH).get(Long.valueOf(whjgU.longValue()));
        } else {
            i4 = i11;
            num = null;
        }
        if (num != null) {
            f6rOkeW(j13, num.intValue(), i12, yq3eB2, HyZdy(j14, list));
            Je7HgT();
            return yAxeHcn27;
        }
        int i13 = i12;
        if (i4 > 0) {
            long j16 = j13;
            GLRender_qcMlACWN qcmlacwn3 = (GLRender_qcMlACWN) JDp16().AAWjF6fH;
            long uptimeMillis2 = SystemClock.uptimeMillis();
            GLRender_Yh9SB1 yh9SB1 = qcmlacwn3.wZgCypW;
            long j17 = uptimeMillis2;
            if (j17 - yh9SB1.qKXwb9 < 250) {
                yh9SB1.vm8bbaTX(250L);
                i5gj1uw2 = i5gj1uw6;
                j3 = j16;
                j4 = j14;
                map6 = map13;
                list2 = l844Z;
            } else {
                char c2 = 2;
                ArrayList arrayList2 = new ArrayList(2);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    wrznDVW wrzndvw2 = (wrznDVW) it2.next();
                    if (wrzndvw2.ul9uLJUM instanceof FLGIkr) {
                        GLRender_qcMlACWN qcmlacwn4 = qcmlacwn3;
                        if (qcmlacwn3.ezDzCv6.VIhQS3.contains(wrzndvw2.f6rOkeW) && wrzndvw2.K9OlLG(j14, j15)) {
                            arrayList2.add(wrzndvw2);
                        } else if (!EffectDef_kpF3wsvz.efpUr(map14.get(wrzndvw2.f6rOkeW), Boolean.FALSE)) {
                            qcmlacwn = qcmlacwn4;
                            j7 = j16;
                            map9 = map13;
                            i5gj1uw3 = i5gj1uw7;
                            list3 = l844Z;
                            j8 = j17;
                            c = 2;
                            if (pE6DD.wZgCypW(list, wrzndvw2, j14, j15, null)) {
                                arrayList2.add(wrzndvw2);
                            }
                            j15 = j2;
                            qcmlacwn3 = qcmlacwn;
                            j17 = j8;
                            c2 = c;
                            i5gj1uw7 = i5gj1uw3;
                            map14 = map;
                            map13 = map9;
                            l844Z = list3;
                            j16 = j7;
                        }
                        qcmlacwn = qcmlacwn4;
                        j7 = j16;
                    } else {
                        j7 = j16;
                        qcmlacwn = qcmlacwn3;
                    }
                    map9 = map13;
                    i5gj1uw3 = i5gj1uw7;
                    list3 = l844Z;
                    j8 = j17;
                    c = 2;
                    j15 = j2;
                    qcmlacwn3 = qcmlacwn;
                    j17 = j8;
                    c2 = c;
                    i5gj1uw7 = i5gj1uw3;
                    map14 = map;
                    map13 = map9;
                    l844Z = list3;
                    j16 = j7;
                }
                j3 = j16;
                GLRender_qcMlACWN qcmlacwn5 = qcmlacwn3;
                map6 = map13;
                i5GJ1UW i5gj1uw8 = i5gj1uw7;
                list2 = l844Z;
                long j18 = j17;
                if (arrayList2.isEmpty()) {
                    i5gj1uw2 = i5gj1uw8;
                    j4 = j14;
                } else {
                    qcmlacwn5.wZgCypW.Jtx7w0m = j18;
                    int size = arrayList2.size();
                    int i14 = 0;
                    boolean z3 = false;
                    boolean Ads_z4 = true;
                    while (i14 < size) {
                        Object obj = arrayList2.get(i14);
                        int i15 = i14 + 1;
                        wrznDVW wrzndvw3 = (wrznDVW) obj;
                        BR5hKZl9 bR5hKZl92 = wrzndvw3.ul9uLJUM;
                        bR5hKZl92.getClass();
                        FLGIkr fLGIkr = (FLGIkr) bR5hKZl92;
                        int i16 = size;
                        wd8jH VqSO4Lt = qcmlacwn5.VqSO4Lt(qcmlacwn5.j8bBm6Bc, wrzndvw3.f6rOkeW, fLGIkr);
                        if (VqSO4Lt.ul9uLJUM.nccOKIk2y) {
                            arrayList = arrayList2;
                            i6 = i13;
                            Ads_z = true;
                            z2 = Ads_z4;
                            j6 = j14;
                            map8 = map15;
                        } else {
                            Ads_z = z3;
                            boolean z5 = Ads_z4;
                            long rGxYDgGQl = qcmlacwn5.ezDzCv6.rGxYDgGQl(wrzndvw3, fLGIkr, j14);
                            if (qcmlacwn5.ezDzCv6.s58UT5AXy && qcmlacwn5.NypfFTf && !VqSO4Lt.ul9uLJUM.nccOKIk2y) {
                                j5 = j14;
                                if (VqSO4Lt.u7AVZt5 != rGxYDgGQl && qcmlacwn5.lfEweIeJ != null) {
                                    MediaCodec_khwFzL khwfzl = VqSO4Lt.LjzdkTaiR;
                                    if (khwfzl == null) {
                                        if (!VqSO4Lt.kYyJL6z) {
                                            VqSO4Lt.kYyJL6z = true;
                                            khwfzl = PoseTrack_fr1.AAWjF6fH(VqSO4Lt.pCMOplmOO);
                                            if (khwfzl != null) {
                                                VqSO4Lt.LjzdkTaiR = khwfzl;
                                            }
                                        }
                                    }
                                    ohuv88Ti ohuv88ti = VqSO4Lt.v1apS;
                                    if (ohuv88ti != null) {
                                        arrayList = arrayList2;
                                        if (fLGIkr.AAWjF6fH == pbcfT.NONE) {
                                            map8 = map15;
                                            i6 = i13;
                                        }
                                    } else {
                                        arrayList = arrayList2;
                                    }
                                    map8 = map15;
                                    i6 = i13;
                                    int i17 = qcmlacwn5.ezDzCv6.f6rOkeW.ezDzCv6;
                                    if (i17 < 1) {
                                        i17 = 1;
                                    }
                                    double round = (Math.round((i17 * j5) / 1000.0d) + 1) * 1000.0d;
                                    if (i17 < 1) {
                                        i17 = 1;
                                    }
                                }
                            } else {
                                j5 = j14;
                            }
                            arrayList = arrayList2;
                            map8 = map15;
                            i6 = i13;
                            GLRender_qcMlACWN qcmlacwn6 = qcmlacwn5;
                            VqSO4Lt.ul9uLJUM.ADIKda(qcmlacwn6.UgSSdblux(VqSO4Lt, wrzndvw3, fLGIkr, j5, rGxYDgGQl), new ADtrlR9(27));
                            qcmlacwn5.wG8XtF(VqSO4Lt);
                            if (qcmlacwn6.tbvUv(VqSO4Lt, wrzndvw3, fLGIkr, j5, rGxYDgGQl)) {
                                qcmlacwn5 = qcmlacwn6;
                                j6 = j5;
                                z2 = z5;
                            } else {
                                MediaCodec_KRZW7r8 kRZW7r8 = VqSO4Lt.ul9uLJUM;
                                long UgSSdblux = qcmlacwn6.UgSSdblux(VqSO4Lt, wrzndvw3, fLGIkr, j5, rGxYDgGQl);
                                qcmlacwn5 = qcmlacwn6;
                                j6 = j5;
                                kRZW7r8.ADIKda(UgSSdblux, new ADtrlR9(28));
                                z2 = false;
                            }
                        }
                        map15 = map8;
                        j14 = j6;
                        Ads_z4 = z2;
                        size = i16;
                        i14 = i15;
                        z3 = Ads_z;
                        arrayList2 = arrayList;
                        i13 = i6;
                    }
                    boolean z6 = z3;
                    boolean z7 = Ads_z4;
                    i5 = i13;
                    j4 = j14;
                    map7 = map15;
                    if (z6) {
                        boolean z8 = qcmlacwn5.ezDzCv6.s58UT5AXy;
                        if (z8) {
                            qcmlacwn5.wZgCypW.kpJ6UDC++;
                        }
                        qcmlacwn5.wZgCypW.fOimT = j18 + (z8 ? 1000L : 30000L);
                        qcmlacwn5.NypfFTf();
                    } else {
                        if (z7) {
                            qcmlacwn5.wZgCypW.vMWSEP5G = Long.MIN_VALUE;
                            i5gj1uw2 = i5gj1uw8;
                        } else {
                            long j19 = qcmlacwn5.ezDzCv6.s58UT5AXy ? 6000L : 1500L;
                            GLRender_Yh9SB1 yh9SB12 = qcmlacwn5.wZgCypW;
                            if (yh9SB12.vMWSEP5G != j4) {
                                yh9SB12.vMWSEP5G = j4;
                                yh9SB12.K54fJgGL = j18;
                            } else if (j18 - yh9SB12.K54fJgGL > j19) {
                                yh9SB12.vMWSEP5G = Long.MIN_VALUE;
                            }
                            yh9SB12.vm8bbaTX(24L);
                            i5gj1uw2 = i5gj1uw6;
                        }
                        ordinal = i5gj1uw2.ordinal();
                        if (ordinal != 0) {
                            if (ordinal == 1) {
                                return yAxeHcn24;
                            }
                            if (ordinal == 2) {
                                return yAxeHcn23;
                            }
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                    }
                    i5gj1uw2 = i5gj1uw;
                    ordinal = i5gj1uw2.ordinal();
                    if (ordinal != 0) {
                    }
                }
            }
            map7 = map15;
            i5 = i13;
            ordinal = i5gj1uw2.ordinal();
            if (ordinal != 0) {
            }
        } else {
            j3 = j13;
            j4 = j14;
            map6 = map13;
            list2 = l844Z;
            map7 = map15;
            i5 = i13;
        }
        int AAWjF6fH = AAWjF6fH(yq3eB2);
        this.whjgU.LjzdkTaiR = false;
        this.tGbU5au.clear();
        this.M2b6zB.clear();
        this.whjgU.ABtCvv = true;
        Map map16 = map7;
        long j20 = j4;
        try {
            VIhQS3(AAWjF6fH, j20, j2, list, map6, map, map12, fArr, list2, map16);
            this.whjgU.ABtCvv = false;
            xuhRWx0Hg xuhrwx0hg2 = this.whjgU;
            if (xuhrwx0hg2.EdgpIq && !xuhrwx0hg2.LjzdkTaiR) {
                A05T2PMh(j3, i5, HyZdy(j20, list));
                EdgpIq(AAWjF6fH);
                Je7HgT();
                return yAxeHcn2;
            }
            long DataModel_j21 = j3;
            int i18 = i5;
            this.Je7HgT.remove(Long.valueOf(DataModel_j21));
            boolean z9 = (Timeline_vOY1MgJ.LyrUgTu(list) && this.whjgU.LjzdkTaiR) ? false : true;
            LinkedHashMap linkedHashMap = this.A05T2PMh;
            if (!z9) {
                linkedHashMap.remove(Long.valueOf(DataModel_j21));
                EdgpIq(AAWjF6fH);
                return YAxeHcn2.AAWjF6fH;
            }
            linkedHashMap.put(Long.valueOf(DataModel_j21), new Yq3eB(AAWjF6fH, i18, !this.whjgU.LjzdkTaiR, this.K9OlLG, HyZdy(j20, list), true));
            if (!this.whjgU.LjzdkTaiR && whjgU != null) {
                this.VIhQS3.yzolvGg(AAWjF6fH, whjgU.longValue());
            }
            if (!this.whjgU.LjzdkTaiR) {
                Je7HgT();
            }
            return yAxeHcn2;
        } catch (Throwable th) {
            this.whjgU.ABtCvv = false;
            throw th;
        }
    }

    public final GLRender_co48WC wDcZsq() {
        GLRender_co48WC co48wc = this.HFMOOd6dn;
        if (co48wc != null) {
            return co48wc;
        }
        EffectDef_kpF3wsvz.IlzY9q("temporal");
        throw null;
    }

    public final GLRender_lntaN wG8XtF() {
        GLRender_lntaN lntan = this.UgSSdblux;
        if (lntan != null) {
            return lntan;
        }
        EffectDef_kpF3wsvz.IlzY9q("pipeline");
        throw null;
    }

    public final Set wZgCypW(long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        String str;
        wrznDVW wrzndvw;
        List list2 = list;
        UI_ld9AgrP2i JDp16 = JDp16();
        list2.getClass();
        map2.getClass();
        map3.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((wrznDVW) obj).ul9uLJUM instanceof FLGIkr) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return u3kuG.ADIKda;
        }
        List u7AVZt5 = PoseTrack_hIZMnwM.u7AVZt5(list2, j, qcmlacwn.ezDzCv6.wZgCypW);
        ixiNe ul9uLJUM = qcmlacwn.ezDzCv6.ul9uLJUM(u7AVZt5, map, j, j2, map2);
        xuhRWx0Hg xuhrwx0hg = qcmlacwn.ezDzCv6;
        xuhrwx0hg.getClass();
        xuhrwx0hg.whjgU = ul9uLJUM;
        long j3 = j;
        List sUIDbO = qcmlacwn.JDp16.sUIDbO(j3, j2, u7AVZt5, map, map2, map3, map4);
        HashSet hashSet = new HashSet();
        Iterator it = sUIDbO.iterator();
        while (it.hasNext()) {
            hashSet.add(((NNs2qiH1) it.next()).f6rOkeW.f6rOkeW);
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj2 : list2) {
            linkedHashMap.put(((wrznDVW) obj2).f6rOkeW, obj2);
        }
        HashSet hashSet2 = new HashSet(arrayList.size());
        Set set = EffectDef_sZJ9jWcP.pCMOplmOO(list2, map4).whjgU;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            wrznDVW wrzndvw2 = (wrznDVW) arrayList.get(i);
            if (set.contains(wrzndvw2.f6rOkeW) && wrzndvw2.K9OlLG(j3, j2)) {
                hashSet2.add(wrzndvw2.f6rOkeW);
            }
            wrznDVW wrzndvw3 = wrzndvw2;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 > qcmlacwn.JDp16.JDp16 + 1 || (str = wrzndvw3.AAWjF6fH) == null || (wrzndvw = (wrznDVW) linkedHashMap.get(str)) == null) {
                    break;
                }
                wrzndvw3 = wrzndvw;
                i3 = i4;
            }
            if (hashSet.contains(wrzndvw3.f6rOkeW)) {
                if (pE6DD.wZgCypW(list2, wrzndvw2, j3, j2, null)) {
                    hashSet2.add(wrzndvw2.f6rOkeW);
                }
            }
            j3 = j;
            list2 = list;
            i = i2;
        }
        return hashSet2;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ef A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Long whjgU(int i, List list, Map map, Map map2, long j, long j2) {
        boolean Ads_z = false;
        if (!this.wG8XtF) {
            Collection values = map2.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    if (!EffectDef_sZJ9jWcP.v1apS((List) it.next()).isEmpty()) {
                        break;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                wrznDVW wrzndvw = (wrznDVW) it2.next();
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                if (!(bR5hKZl9 instanceof uPkbNEF) && !EffectDef_s4NUsDJA4.ETXmI(wrzndvw) && wrzndvw.K9OlLG == null && wrzndvw.rj2oTU == null && (!this.whjgU.VqSO4Lt.contains(wrzndvw.f6rOkeW) || this.whjgU.qLct9R1Ik <= TimelineKeyframeEngine.ezDzCv6)) {
                    if (wrzndvw.AAWjF6fH == null && !EffectDef_kpF3wsvz.efpUr(map.get(wrzndvw.f6rOkeW), Boolean.FALSE)) {
                        if (bR5hKZl9 instanceof WqvhZ9 ? pE6DD.pCMOplmOO(list, wrzndvw.f6rOkeW, j, j2, u3kuG.ADIKda) : wrzndvw.K9OlLG(j, j2)) {
                            arrayList.add(wrzndvw);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Ads_z = !nccOKIk2y().NrZbcH(arrayList, list, map2, j);
            }
            if (Ads_z) {
                return null;
            }
            return Long.valueOf((i << 32) | (EffectDef_kg2B870dM.IexGxNR(list, map) & 4294967295L));
        }
        if (Ads_z) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b5, code lost:
    
        if (r5.K9OlLG(r1.whjgU.rinpGNjq6, r1.whjgU.oi1me3gJ) != false) goto L26;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0c46  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0c76  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0cc5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0d71  */
    /* JADX WARN: Removed duplicated region for block: B:382:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x08be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x06dc  */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [GLRender_Yh9SB1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r8v73, types: [GLRender_lv1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void yzolvGg() {
        V52WZf v52WZf;
        long j;
        xIoW1C xiow1c;
        long j2;
        long j3;
        long j4;
        List list;
        int i;
        Map map;
        Map map2;
        long j5;
        List list2;
        long j6;
        Map ezDzCv6;
        Map map3;
        Map map4;
        long j7;
        ObpsH whjgU;
        long j8;
        Map map5;
        Map map6;
        int[] udFZ2CUi;
        float[] y5Wb1RRUB;
        long j9;
        GLRender_Yh9SB1 yh9SB1;
        Map map7;
        long j10;
        List list3;
        Map map8;
        Map map9;
        long j11;
        sAkN1kFKd sakn1kfkd;
        List list4;
        xIoW1C xiow1c2;
        long j12;
        Set set;
        int i2;
        Map map10;
        Map map11;
        Map map12;
        long j13;
        float[] fArr;
        Map map13;
        int i3;
        boolean Ads_z;
        long j14;
        int[] iArr;
        Map map14;
        long j15;
        long j16;
        long j17;
        Graphics_HFC7p hFC7p;
        Object qTFpCLH;
        sAkN1kFKd sakn1kfkd2;
        sAkN1kFKd sakn1kfkd3;
        ?? r10;
        int[] iArr2;
        long j18;
        long j19;
        List list5;
        boolean wZgCypW;
        HashSet hashSet;
        HashSet hashSet2;
        int i4;
        int i5;
        int[] iArr3;
        int i6;
        int i7;
        ?? hashSet3;
        int Ads_i8;
        V52WZf v52WZf2;
        PoseTrack_gUo9vfan guo9vfan;
        ?? r1 = this;
        u3kuG u3kug = u3kuG.ADIKda;
        V52WZf v52WZf3 = V52WZf.AAWjF6fH;
        r1.whjgU.IexGxNR = r1.K9OlLG;
        r1.ezDzCv6();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) r1.efpUr().ADIKda;
        qcmlacwn.pCMOplmOO.clear();
        qcmlacwn.ADIKda.clear();
        qcmlacwn.l844Z.clear();
        qcmlacwn.UgSSdblux.clear();
        boolean z2 = false;
        if (r1.nxY6Wnl) {
            r1.nxY6Wnl = false;
            GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) r1.efpUr().ADIKda;
            qcmlacwn2.ETXmI.getClass();
            GLRender_q04aYW q04ayw = qcmlacwn2.v1apS;
            if (q04ayw != null) {
                q04ayw.Nz1TwXGk();
            }
            r1.ADIKda();
            r1.nccOKIk2y().O6GpiiET();
        }
        GLRender_qcMlACWN qcmlacwn3 = (GLRender_qcMlACWN) r1.JDp16().AAWjF6fH;
        while (true) {
            wd8jH wd8jh = (wd8jH) qcmlacwn3.rhcemTaC.poll();
            if (wd8jh == null) {
                break;
            }
            V52WZf v52WZf4 = v52WZf3;
            boolean z3 = z2;
            qcmlacwn3.rj2oTU(wd8jh, wd8jh.ADIKda == qcmlacwn3.qKXwb9 ? true : z3);
            v52WZf3 = v52WZf4;
            z2 = z3;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        rji1AGQ3U rji1agq3u = r1.DeqBrqJkz;
        rji1AGQ3U rji1agq3u2 = rji1AGQ3U.ADIKda;
        if (rji1agq3u != rji1agq3u2) {
            rji1AGQ3U rji1agq3u3 = r1.DeqBrqJkz;
            r1.DeqBrqJkz = rji1agq3u2;
            List<wrznDVW> list6 = r1.whjgU.K9OlLG;
            ArrayList arrayList = new ArrayList();
            for (wrznDVW wrzndvw : list6) {
                if (!(wrzndvw.ul9uLJUM instanceof uPkbNEF) || EffectDef_kpF3wsvz.efpUr(r1.whjgU.QsFrG.get(wrzndvw.f6rOkeW), Boolean.FALSE)) {
                    v52WZf2 = v52WZf3;
                } else {
                    if (wrzndvw.AAWjF6fH == null) {
                        v52WZf2 = v52WZf3;
                    } else {
                        v52WZf2 = v52WZf3;
                    }
                    lfMxK lfEweIeJ = ((GLRender_qcMlACWN) r1.efpUr().ADIKda).lfEweIeJ(wrzndvw, r1.whjgU.rinpGNjq6);
                    if (lfEweIeJ != null) {
                        guo9vfan = lfEweIeJ.f6rOkeW;
                        if (guo9vfan == null) {
                            arrayList.add(guo9vfan);
                        }
                        v52WZf3 = v52WZf2;
                    }
                }
                guo9vfan = null;
                if (guo9vfan == null) {
                }
                v52WZf3 = v52WZf2;
            }
            v52WZf = v52WZf3;
            Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
            GLRender_qv0 efpUr = r1.efpUr();
            boolean Ads_z4 = rji1agq3u3 == rji1AGQ3U.ETXmI ? true : z2;
            GLRender_qcMlACWN qcmlacwn4 = (GLRender_qcMlACWN) efpUr.ADIKda;
            qcmlacwn4.ETXmI.getClass();
            GLRender_q04aYW q04ayw2 = qcmlacwn4.v1apS;
            if (q04ayw2 != null) {
                NUDm3ByB nUDm3ByB = q04ayw2.VqSO4Lt;
                q04ayw2.qLct9R1Ik = u3kug;
                PoseTrack_enhMgvW.f6rOkeW();
                Set set2 = veVFw0SX;
                HashSet hashSet4 = new HashSet();
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    hashSet4.add(q04ayw2.rDKpR1((PoseTrack_gUo9vfan) it.next()));
                }
                Collection whjgU2 = nUDm3ByB.whjgU();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : whjgU2) {
                    uIPuN uipun = (uIPuN) obj;
                    if (Ads_z4 || !hashSet4.contains(uipun.f6rOkeW)) {
                        arrayList2.add(obj);
                    }
                }
                List ChGta = BVWVeKmIb.ChGta(arrayList2);
                Iterator it2 = ChGta.iterator();
                while (it2.hasNext()) {
                    uIPuN uipun2 = (uIPuN) nUDm3ByB.f6rOkeW.remove(((uIPuN) it2.next()).f6rOkeW);
                    if (uipun2 != null) {
                        q04ayw2.O6GpiiET(uipun2);
                    }
                }
                ?? r8 = q04ayw2.K9OlLG;
                if (Ads_z4) {
                    hashSet3 = u3kug;
                } else {
                    hashSet3 = new HashSet();
                    Iterator it3 = set2.iterator();
                    while (it3.hasNext()) {
                        moqyAYg moqyayg = ((PoseTrack_gUo9vfan) it3.next()).ETXmI.l844Z;
                        String str = moqyayg != null ? moqyayg.f6rOkeW : null;
                        if (str != null) {
                            hashSet3.add(str);
                        }
                    }
                }
                r8.lfEweIeJ(hashSet3);
                q04ayw2.BeCsUfuE.ezDzCv6();
                q04ayw2.nccOKIk2y = null;
                q04ayw2.jFnKp.whjgU();
                q04ayw2.nxY6Wnl.f6rOkeW();
                WorkMgr_w0 w0Var = q04ayw2.vnhhF08tq;
                edw6U7 edw6u7 = (edw6U7) w0Var.ETXmI;
                if (edw6u7 != null) {
                    GLES20.glDeleteProgram(edw6u7.f6rOkeW);
                }
                int UI_i9 = w0Var.AAWjF6fH;
                if (UI_i9 != 0) {
                    Ads_i8 = 0;
                    GLES20.glDeleteBuffers(1, new int[]{UI_i9}, 0);
                } else {
                    Ads_i8 = 0;
                }
                w0Var.ETXmI = null;
                w0Var.AAWjF6fH = Ads_i8;
                q04ayw2.NypfFTf.whjgU();
                GLRender_lg0 lg0Var = q04ayw2.IexGxNR;
                int i10 = lg0Var.AAWjF6fH;
                if (i10 != 0) {
                    GLES20.glDeleteProgram(i10);
                }
                lg0Var.AAWjF6fH = Ads_i8;
                ((HashMap) lg0Var.ETXmI).clear();
                UI_un0 un0Var = q04ayw2.DeqBrqJkz;
                un0Var.ETXmI = null;
                ((WorkMgr_w0) un0Var.QVd7WzeM).HFMOOd6dn();
                GLRender_y6W7x y6w7x = q04ayw2.HyZdy;
                int i11 = y6w7x.QVd7WzeM;
                if (i11 != 0) {
                    GLES20.glDeleteProgram(i11);
                }
                y6w7x.QVd7WzeM = 0;
                ((HashMap) y6w7x.yzolvGg).clear();
                GLRender_HBgMvx hBgMvx = q04ayw2.nRQYckxJL;
                hBgMvx.ADIKda = null;
                hBgMvx.AAWjF6fH = null;
                hBgMvx.HFMOOd6dn.HFMOOd6dn();
                hBgMvx.pCMOplmOO.HFMOOd6dn();
                q04ayw2.QsFrG = null;
                q04ayw2.u7AVZt5 = null;
                ChGta.size();
                Iterator it4 = nUDm3ByB.whjgU().iterator();
                while (it4.hasNext()) {
                    long j20 = ((uIPuN) it4.next()).AAWjF6fH;
                }
            }
            if (rji1agq3u3 != rji1AGQ3U.AAWjF6fH || r1.w1oFEcp8 == null) {
                r1.ABtCvv();
            }
            r1.wG8XtF().DeqBrqJkz();
            r1.nccOKIk2y().PnSrZ3uQZ();
            GLRender_bc9lbTAx bc9lbtax = ((GLRender_qcMlACWN) r1.efpUr().ADIKda).tGbU5au;
            if (bc9lbtax != null) {
                bc9lbtax.AAWjF6fH = null;
                bc9lbtax.ADIKda.HFMOOd6dn();
                int i12 = bc9lbtax.QVd7WzeM;
                if (i12 != 0) {
                    bc9lbtax.ul9uLJUM.invoke(Integer.valueOf(i12));
                    bc9lbtax.QVd7WzeM = 0;
                }
            }
            r1.wG8XtF().qLct9R1Ik.ezDzCv6();
            GLRender_J9W19SVh j9W19SVh = r1.nccOKIk2y().rj2oTU;
            if (j9W19SVh != null) {
                j9W19SVh.UgSSdblux();
            }
            igY21M igy21m = r1.yzolvGg;
            if (igy21m == null) {
                EffectDef_kpF3wsvz.IlzY9q("puppetMemo");
                throw null;
            }
            igy21m.whjgU.clear();
            igy21m.HFMOOd6dn.clear();
            r1.wDcZsq().ETXmI();
            r1.wDcZsq().yzolvGg();
            r1.wDcZsq().LyrUgTu();
            GLRender_qcMlACWN qcmlacwn5 = (GLRender_qcMlACWN) r1.JDp16().AAWjF6fH;
            Collection values = qcmlacwn5.rDKpR1.values();
            values.getClass();
            Collection values2 = qcmlacwn5.j8bBm6Bc.values();
            values2.getClass();
            ArrayList UwABhz = BVWVeKmIb.UwABhz(values2, values);
            int size = UwABhz.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj2 = UwABhz.get(i13);
                i13++;
                obj2.getClass();
                wd8jH wd8jh2 = (wd8jH) obj2;
                GLRender_hcmnrU0q hcmnru0q = wd8jh2.nccOKIk2y;
                if (hcmnru0q != null) {
                    hcmnru0q.whjgU(qcmlacwn5.QVd7WzeM, true);
                }
                wd8jh2.nccOKIk2y = null;
            }
            GLRender_QLRQuka qLRQuka = r1.pCMOplmOO;
            if (qLRQuka == null) {
                EffectDef_kpF3wsvz.IlzY9q("text");
                throw null;
            }
            for (Object obj3 : qLRQuka.AAWjF6fH.values()) {
                obj3.getClass();
                opqP8Z opqp8z = (opqP8Z) obj3;
                Collection values3 = opqp8z.ul9uLJUM.values();
                values3.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : values3) {
                    if (((guLrxr) obj4) != opqp8z.l844Z) {
                        arrayList3.add(obj4);
                    }
                }
                int size2 = arrayList3.size();
                int i14 = 0;
                while (i14 < size2) {
                    Object obj5 = arrayList3.get(i14);
                    i14++;
                    guLrxr gulrxr = (guLrxr) obj5;
                    gulrxr.getClass();
                    qLRQuka.pCMOplmOO(opqp8z, gulrxr);
                }
            }
            r1.A05T2PMh.size();
            int ordinal = rji1agq3u3.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    r1.j8bBm6Bc(true);
                } else if (ordinal == 2) {
                    r1.j8bBm6Bc(false);
                } else if (ordinal != 3) {
                    Analytics_hLre3N.ADIKda();
                    return;
                } else {
                    r1.ADIKda();
                    r1.nccOKIk2y().O6GpiiET();
                }
            }
            if (r1.UhKhm3qDn != null) {
                r1.A05T2PMh.size();
                rji1agq3u3.toString();
            }
        } else {
            v52WZf = v52WZf3;
        }
        if (r1.wDcZsq && r1.vnhhF08tq == null) {
            r1.ABtCvv();
            r1.JDp16().ETXmI();
            r1.f6rOkeW.getClass();
            GLES20.glClearColor(0.059f, 0.059f, 0.059f, 1.0f);
            r1.f6rOkeW.getClass();
            GLES20.glClear(16384);
            int i15 = r1.RJNeFuOXC;
            int i16 = r1.LjzdkTaiR().QVd7WzeM;
            int i17 = r1.LjzdkTaiR().ETXmI;
            float f6rOkeW = r1.whjgU.f6rOkeW.f6rOkeW();
            if (i16 <= 0 || i17 <= 0) {
                iArr3 = new int[]{0, 0, i16, i17};
            } else {
                float f = i16;
                float f2 = i17;
                if (f / f2 > f6rOkeW) {
                    i7 = (int) (f2 * f6rOkeW);
                    i6 = i17;
                } else {
                    i6 = (int) (f / f6rOkeW);
                    i7 = i16;
                }
                iArr3 = new int[]{(i16 - i7) / 2, (i17 - i6) / 2, i7, i6};
            }
            r1.ul9uLJUM(i15, iArr3);
            return;
        }
        Rpx5juwcg rpx5juwcg = r1.w1oFEcp8;
        if (rpx5juwcg != null && !r1.whjgU.tGbU5au && r1.vnhhF08tq == null) {
            r1.LyrUgTu(rpx5juwcg, uptimeMillis);
            return;
        }
        if (rpx5juwcg == null && r1.jaf6vzc1U != null) {
            r1.jaf6vzc1U = null;
            r1.ABtCvv();
        }
        if (r1.DVehOvVpO == 0) {
            r1.DVehOvVpO = uptimeMillis;
        }
        xIoW1C xiow1c3 = r1.whjgU.f6rOkeW;
        boolean z5 = r1.whjgU.tGbU5au;
        if (z5) {
            r1.ABtCvv();
            r1.y5Wb1RRUB = 0L;
            j = 0;
        } else {
            j = 0;
            if (!((GLRender_qcMlACWN) r1.JDp16().AAWjF6fH).j8bBm6Bc.isEmpty() && uptimeMillis - r1.Jtx7w0m > 8000) {
                r1.ABtCvv();
            }
        }
        if (!z5 && r1.Wfzx5PyIL >= j) {
            r1.rj2oTU();
        }
        if (z5) {
            int i18 = r1.O6GpiiET;
            xiow1c = xiow1c3;
            long uptimeMillis2 = (((SystemClock.uptimeMillis() - r1.qLct9R1Ik) * i18) / 1000) + r1.rj2oTU;
            long DataModel_j21 = r1.v1apS;
            long j22 = r1.LjzdkTaiR;
            if (DataModel_j21 >= j && j22 > DataModel_j21 && uptimeMillis2 >= j22) {
                uptimeMillis2 = ((uptimeMillis2 - j22) % (j22 - DataModel_j21)) + DataModel_j21;
            }
            j2 = EffectDef_AzTh91e.HyZdy(EffectDef_p54LN8d.BeCsUfuE((long) Math.floor(((uptimeMillis2 * 1000.0d) / (i18 < 1 ? 1 : i18)) + 0.5d), 0L, r1.rGxYDgGQl), r1.whjgU.oi1me3gJ, i18);
        } else {
            xiow1c = xiow1c3;
            j2 = r1.whjgU.rinpGNjq6;
        }
        long j23 = r1.whjgU.oi1me3gJ;
        List<wrznDVW> list7 = r1.whjgU.K9OlLG;
        UI_ld9AgrP2i JDp16 = r1.JDp16();
        list7.getClass();
        GLRender_qcMlACWN qcmlacwn6 = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        if (!qcmlacwn6.wZgCypW.wG8XtF) {
            GLRender_GX4rmNf gX4rmNf = qcmlacwn6.VqSO4Lt;
            if (gX4rmNf.QVd7WzeM > 0 && gX4rmNf.ETXmI > 0) {
                int bZnQgG = qcmlacwn6.bZnQgG();
                if (list7 != qcmlacwn6.vMWSEP5G || bZnQgG != qcmlacwn6.K54fJgGL) {
                    qcmlacwn6.vMWSEP5G = list7;
                    qcmlacwn6.K54fJgGL = bZnQgG;
                    Iterator it5 = list7.iterator();
                    while (it5.hasNext()) {
                        BR5hKZl9 bR5hKZl9 = ((wrznDVW) it5.next()).ul9uLJUM;
                        FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
                        if (fLGIkr != null) {
                            File file = VideoFileProbe.f6rOkeW;
                            VideoFileProbe.UgSSdblux(bZnQgG, fLGIkr.whjgU);
                        }
                    }
                }
            }
        }
        if (z5 && r1.nRQYckxJL && r1.CaRhJh1 > 0) {
            int HyZdy = r1.HyZdy(j2, list7);
            long j24 = j2 / r1.whjgU.v1apS;
            i = 16384;
            Yq3eB yq3eB = (Yq3eB) r1.A05T2PMh.get(Long.valueOf(j24));
            if (yq3eB != null || (sakn1kfkd3 = (sAkN1kFKd) r1.Je7HgT.get(Long.valueOf(j24))) == null || sakn1kfkd3.whjgU != r1.K9OlLG || sakn1kfkd3.ezDzCv6 != HyZdy) {
                sakn1kfkd3 = null;
            }
            if (sakn1kfkd3 != null || (yq3eB != null && yq3eB.ezDzCv6 && yq3eB.ul9uLJUM == r1.K9OlLG && yq3eB.l844Z == HyZdy)) {
                r1.f6rOkeW.getClass();
                GLES20.glClearColor(0.059f, 0.059f, 0.059f, 1.0f);
                r1.f6rOkeW.getClass();
                GLES20.glClear(16384);
                int i19 = yq3eB != null ? yq3eB.f6rOkeW : 0;
                int i20 = r1.LjzdkTaiR().QVd7WzeM;
                int DataModel_i21 = r1.LjzdkTaiR().ETXmI;
                float f6rOkeW2 = xiow1c.f6rOkeW();
                if (i20 <= 0 || DataModel_i21 <= 0) {
                    r10 = 0;
                    iArr2 = new int[]{0, 0, i20, DataModel_i21};
                } else {
                    float f3 = i20;
                    float f4 = DataModel_i21;
                    if (f3 / f4 > f6rOkeW2) {
                        i5 = (int) (f4 * f6rOkeW2);
                        i4 = DataModel_i21;
                    } else {
                        i4 = (int) (f3 / f6rOkeW2);
                        i5 = i20;
                    }
                    iArr2 = new int[]{(i20 - i5) / 2, (DataModel_i21 - i4) / 2, i5, i4};
                    r10 = 0;
                }
                r1.ul9uLJUM(i19, iArr2);
                r1.RJNeFuOXC = yq3eB != null ? yq3eB.f6rOkeW : r10;
                r1.OR3ZV9Ue = r10;
                r1.whjgU.rhcemTaC = j2;
                r1.rhcemTaC = j2;
                r1.qKXwb9 = uptimeMillis;
                r1.DeqBrqJkz(j2, V52WZf.ADIKda, r10);
                if (r1.BeCsUfuE(j2)) {
                    if (!r1.whjgU.tGbU5au || j2 >= r1.rGxYDgGQl) {
                        return;
                    }
                    r1.ezDzCv6.ul9uLJUM();
                    return;
                }
                ?? r18 = null;
                for (wrznDVW wrzndvw2 : list7) {
                    if (wrzndvw2.ul9uLJUM instanceof FLGIkr) {
                        if (r1.whjgU.VIhQS3.contains(wrzndvw2.f6rOkeW) && wrzndvw2.K9OlLG(j2, j23)) {
                            if (r18 == null) {
                                hashSet2 = new HashSet(4);
                                r18 = hashSet2;
                            } else {
                                hashSet2 = r18;
                            }
                            hashSet2.add(wrzndvw2.f6rOkeW);
                        } else if (!EffectDef_kpF3wsvz.efpUr(r1.whjgU.QsFrG.get(wrzndvw2.f6rOkeW), Boolean.FALSE)) {
                            long j25 = j23;
                            List list8 = list7;
                            long j26 = j2;
                            wZgCypW = pE6DD.wZgCypW(list8, wrzndvw2, j26, j25, null);
                            list5 = list8;
                            j19 = j25;
                            j18 = j26;
                            if (wZgCypW) {
                                if (r18 == null) {
                                    hashSet = new HashSet(4);
                                    r18 = hashSet;
                                } else {
                                    hashSet = r18;
                                }
                                hashSet.add(wrzndvw2.f6rOkeW);
                                list7 = list5;
                                j23 = j19;
                                j2 = j18;
                            }
                            list7 = list5;
                            j23 = j19;
                            j2 = j18;
                        }
                    }
                    j18 = j2;
                    j19 = j23;
                    list5 = list7;
                    list7 = list5;
                    j23 = j19;
                    j2 = j18;
                }
                long j27 = j2;
                long j28 = j23;
                List list9 = list7;
                xuhRWx0Hg xuhrwx0hg = r1.whjgU;
                r1.nxY6Wnl(xuhrwx0hg.v1apS + j27, j28, list9, xuhrwx0hg.QsFrG, r18 == null ? u3kug : r18);
                if (!r1.whjgU.tGbU5au || j27 >= r1.rGxYDgGQl) {
                    return;
                }
                r1.ezDzCv6.ul9uLJUM();
                return;
            }
            j3 = j2;
            j4 = j23;
            list = list7;
        } else {
            j3 = j2;
            j4 = j23;
            list = list7;
            i = 16384;
        }
        xuhRWx0Hg xuhrwx0hg2 = r1.whjgU;
        if (z5) {
            dLG4I dlg4i = xuhrwx0hg2.LyrUgTu;
            if (dlg4i == null || (r0 = (Map) dlg4i.invoke(Long.valueOf(j3))) == null) {
                xuhrwx0hg2 = r1.whjgU;
            }
            map = r0;
            Map map15 = r1.whjgU.QsFrG;
            xuhRWx0Hg xuhrwx0hg3 = r1.whjgU;
            if (z5) {
                map2 = xuhrwx0hg3.CaRhJh1;
            } else {
                dLG4I dlg4i2 = xuhrwx0hg3.f8UnRI8;
                if (dlg4i2 == null || (map2 = (Map) dlg4i2.invoke(Long.valueOf(j3))) == null) {
                    map2 = xuhrwx0hg3.CaRhJh1;
                }
            }
            j5 = j3;
            Map map16 = map2;
            r1.pCMOplmOO(j5, j4, list);
            list2 = list;
            long j29 = j4;
            xIoW1C xiow1c4 = xiow1c;
            r1.VqSO4Lt(xiow1c4);
            long j30 = r1.whjgU.rhcemTaC;
            boolean z6 = j30 == Long.MIN_VALUE && Math.abs(j5 - j30) > 300;
            xuhRWx0Hg xuhrwx0hg4 = r1.whjgU;
            xuhrwx0hg4.qKXwb9 = z6;
            Map map17 = map15;
            long j31 = xuhrwx0hg4.rhcemTaC;
            boolean z7 = j31 == Long.MIN_VALUE && j5 > j31 && j5 - j31 <= 300;
            xuhrwx0hg4.rhcemTaC = j5;
            if (j5 == r1.rhcemTaC) {
                r1.rhcemTaC = j5;
                j6 = uptimeMillis;
                r1.qKXwb9 = j6;
            } else {
                j6 = uptimeMillis;
            }
            ezDzCv6 = xuhrwx0hg4.ezDzCv6(j5);
            if (!r1.wG8XtF) {
                gRCyGQy YjE2wtb2 = r1.YjE2wtb2();
                JAvXTOIr7 jAvXTOIr7 = YjE2wtb2.ETXmI;
                HashSet hashSet5 = YjE2wtb2.yzolvGg;
                for (List list10 : ezDzCv6.values()) {
                    xIoW1C xiow1c5 = xiow1c4;
                    int i22 = 0;
                    for (Object obj6 : list10) {
                        long j32 = j29;
                        int i23 = i22 + 1;
                        if (i22 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        String str2 = ((Xke4AdRM) obj6).f6rOkeW;
                        if (hashSet5.add(str2)) {
                            map3 = map17;
                            ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU(str2);
                            map4 = map16;
                            if (whjgU3 != null) {
                                j7 = j6;
                                if (whjgU3.qLct9R1Ik != rNQUL1DZ.PARTICLES) {
                                    int size3 = whjgU3.l844Z.size();
                                    int i24 = 0;
                                    while (i24 < size3) {
                                        jAvXTOIr7.addLast(new rsBWdx(whjgU3.f6rOkeW, i24, "", null));
                                        i24++;
                                        size3 = size3;
                                        whjgU3 = whjgU3;
                                        z7 = z7;
                                    }
                                }
                                boolean z8 = z7;
                                if (!EffectDef_kpF3wsvz.efpUr(str2, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
                                    List subList = list10.subList(i23, list10.size());
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj7 : subList) {
                                        Xke4AdRM xke4AdRM = (Xke4AdRM) obj7;
                                        String str3 = xke4AdRM.f6rOkeW;
                                        str3.getClass();
                                        if (((str3.equals("camera_shake") || !Timeline_an1.jFnKp(str3)) && !str3.equals("stretch_axis") && ((whjgU = EffectDef_X5eGk7w.whjgU(str3)) == null || (whjgU.O6GpiiET == null && whjgU.v1apS == null))) || YjE2wtb2.ezDzCv6.whjgU(xke4AdRM.f6rOkeW)) {
                                            break;
                                        } else {
                                            arrayList4.add(obj7);
                                        }
                                    }
                                    if (!arrayList4.isEmpty()) {
                                        int size4 = arrayList4.size();
                                        int i25 = 0;
                                        while (i25 < size4) {
                                            Object obj8 = arrayList4.get(i25);
                                            i25++;
                                            String str4 = ((Xke4AdRM) obj8).f6rOkeW;
                                            str4.getClass();
                                            ObpsH whjgU4 = EffectDef_X5eGk7w.whjgU(str4);
                                            if (whjgU4 == null || (whjgU4.O6GpiiET == null && whjgU4.v1apS == null)) {
                                                YjE2wtb2 = YjE2wtb2;
                                            } else {
                                                ArrayList whjgU5 = YjE2wtb2.whjgU(Graphics_lc1.QVd7WzeM(arrayList4, new PoseTrack_ySJ5HDW(18)));
                                                if (whjgU5 != null) {
                                                    ObpsH obpsH = EffectDef_X5eGk7w.HFMOOd6dn;
                                                    String RB9Whqf = BVWVeKmIb.RB9Whqf(whjgU5, ",", null, null, new jIrlR(6), 30);
                                                    if (hashSet5.add(obpsH.f6rOkeW + "#" + RB9Whqf)) {
                                                        int size5 = obpsH.l844Z.size();
                                                        int i26 = 0;
                                                        while (i26 < size5) {
                                                            jAvXTOIr7.addLast(new rsBWdx(obpsH.f6rOkeW, i26, RB9Whqf, whjgU5));
                                                            i26++;
                                                            YjE2wtb2 = YjE2wtb2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                map17 = map3;
                                map16 = map4;
                                j6 = j7;
                                YjE2wtb2 = YjE2wtb2;
                                z7 = z8;
                                i22 = i23;
                                j29 = j32;
                            }
                        } else {
                            map3 = map17;
                            map4 = map16;
                        }
                        j7 = j6;
                        boolean z82 = z7;
                        if (!EffectDef_kpF3wsvz.efpUr(str2, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
                        }
                        map17 = map3;
                        map16 = map4;
                        j6 = j7;
                        YjE2wtb2 = YjE2wtb2;
                        z7 = z82;
                        i22 = i23;
                        j29 = j32;
                    }
                    xiow1c4 = xiow1c5;
                }
            }
            xIoW1C xiow1c6 = xiow1c4;
            j8 = j29;
            map5 = map17;
            map6 = map16;
            long j33 = j6;
            boolean z9 = z7;
            List l844Z = r1.l844Z(j5, map, ezDzCv6);
            MotionBlurLayerManager.updateFrameCenterMs(r1, j5);
            r1.whjgU.rj2oTU(MotionBlurLayerManager.filterAndScaleVelocityMap(r1, r1.K9OlLG(l844Z, list2, map5, j8), map, list2));
            Set wZgCypW2 = r1.wZgCypW(j5, j8, list2, map, map5, map6, ezDzCv6);
            r1.f6rOkeW.UgSSdblux(0.059f, 0.059f, 0.059f, 1.0f);
            r1.f6rOkeW.l844Z(i);
            udFZ2CUi = Graphics_yhKfRoIU.udFZ2CUi(xiow1c6.f6rOkeW(), r1.LjzdkTaiR().QVd7WzeM, r1.LjzdkTaiR().ETXmI);
            y5Wb1RRUB = Graphics_yhKfRoIU.y5Wb1RRUB(xiow1c6.f6rOkeW, xiow1c6.whjgU);
            if (r1.nRQYckxJL || r1.CaRhJh1 <= 0) {
                r1.f6rOkeW.AAWjF6fH(3089);
                GLRender_iAknp iaknp = r1.f6rOkeW;
                int i27 = udFZ2CUi[0];
                int i28 = udFZ2CUi[1];
                int i29 = udFZ2CUi[2];
                int i30 = udFZ2CUi[3];
                iaknp.getClass();
                GLES20.glScissor(i27, i28, i29, i30);
                long j34 = r1.LjzdkTaiR().ADIKda;
                r1.f6rOkeW.UgSSdblux(((j34 >> 16) & 255) / 255.0f, ((j34 >> 8) & 255) / 255.0f, (j34 & 255) / 255.0f, ((j34 >> 24) & 255) / 255.0f);
                r1.f6rOkeW.l844Z(16384);
                r1.f6rOkeW.qLct9R1Ik(udFZ2CUi[0], udFZ2CUi[1], udFZ2CUi[2], udFZ2CUi[3]);
                r1.CaRhJh1(r1.lfEweIeJ());
                r1.QsFrG(r1.rDKpR1());
                ETXmI(r1, y5Wb1RRUB, j5, j8, list2, map, map5, map6, ezDzCv6);
                j9 = j5;
                r1.f6rOkeW.pCMOplmOO(3089);
                yh9SB1 = r1;
            } else {
                long j35 = j5 / r1.whjgU.v1apS;
                GLRender_Yh9SB1 yh9SB12 = this;
                int rinpGNjq6 = yh9SB12.rinpGNjq6(j5, j8, list2, map, map5, map6, ezDzCv6);
                if (l844Z.size() > 1) {
                    rinpGNjq6 = (rinpGNjq6 * 31) + l844Z.hashCode();
                }
                int i31 = rinpGNjq6;
                Yq3eB yq3eB2 = (Yq3eB) yh9SB12.A05T2PMh.get(Long.valueOf(j35));
                if (yq3eB2 == null && (sakn1kfkd2 = (sAkN1kFKd) yh9SB12.Je7HgT.get(Long.valueOf(j35))) != null && sakn1kfkd2.f6rOkeW == i31) {
                    map7 = map5;
                    j10 = j8;
                    map8 = ezDzCv6;
                    map9 = map;
                    sakn1kfkd = sakn1kfkd2;
                    list3 = list2;
                    j11 = j5;
                } else {
                    map7 = map5;
                    j10 = j8;
                    list3 = list2;
                    map8 = ezDzCv6;
                    map9 = map;
                    j11 = j5;
                    sakn1kfkd = null;
                }
                Long whjgU6 = yh9SB12.whjgU(i31, list3, map7, map8, j11, j10);
                Map map18 = map8;
                long j36 = j10;
                List list11 = list3;
                Map map19 = map7;
                long j37 = j11;
                Integer num = ((yq3eB2 != null && yq3eB2.whjgU == i31 && yq3eB2.ezDzCv6) || whjgU6 == null) ? null : (Integer) ((HashMap) yh9SB12.VIhQS3.AAWjF6fH).get(Long.valueOf(whjgU6.longValue()));
                boolean z10 = yh9SB12.UhKhm3qDn != null;
                if (sakn1kfkd != null) {
                    yh9SB12.OR3ZV9Ue = 0;
                    yh9SB12.RJNeFuOXC = 0;
                    yh9SB12.krCyMP = EffectDef_kg2B870dM.IexGxNR(list11, map19);
                    if (z5) {
                        yh9SB12.DeqBrqJkz(j37, v52WZf, sakn1kfkd.whjgU != yh9SB12.K9OlLG);
                    }
                    if (z10) {
                        sakn1kfkd.whjgU = yh9SB12.K9OlLG;
                    }
                    iArr = udFZ2CUi;
                    list4 = list11;
                    set = wZgCypW2;
                    fArr = y5Wb1RRUB;
                    xiow1c2 = xiow1c6;
                    map13 = map18;
                    map12 = map6;
                    j13 = j33;
                    i3 = 0;
                    i2 = 0;
                } else {
                    V52WZf v52WZf5 = v52WZf;
                    if (yq3eB2 != null && yq3eB2.whjgU == i31 && yq3eB2.ezDzCv6) {
                        int i32 = yq3eB2.f6rOkeW;
                        yh9SB12.OR3ZV9Ue = 0;
                        yh9SB12.RJNeFuOXC = i32;
                        yh9SB12.krCyMP = EffectDef_kg2B870dM.IexGxNR(list11, map19);
                        if (z5) {
                            yh9SB12.DeqBrqJkz(j37, v52WZf5, yq3eB2.ul9uLJUM != yh9SB12.K9OlLG);
                        }
                        if (z10) {
                            yq3eB2.ul9uLJUM = yh9SB12.K9OlLG;
                        }
                        iArr = udFZ2CUi;
                        list4 = list11;
                        i2 = i32;
                        set = wZgCypW2;
                        fArr = y5Wb1RRUB;
                        xiow1c2 = xiow1c6;
                        map13 = map18;
                        map12 = map6;
                        j13 = j33;
                        i3 = 0;
                    } else {
                        if (num != null) {
                            yh9SB12.f6rOkeW(j35, num.intValue(), i31, yq3eB2, yh9SB12.HyZdy(j37, list11));
                            int intValue = num.intValue();
                            yh9SB12.OR3ZV9Ue = 0;
                            yh9SB12.RJNeFuOXC = intValue;
                            yh9SB12.krCyMP = EffectDef_kg2B870dM.IexGxNR(list11, map19);
                            if (z5) {
                                yh9SB12.DeqBrqJkz(j37, v52WZf5, false);
                            }
                            yh9SB12.Je7HgT();
                            iArr = udFZ2CUi;
                            i2 = intValue;
                            j12 = j37;
                            set = wZgCypW2;
                            map10 = map19;
                            list4 = list11;
                            fArr = y5Wb1RRUB;
                            xiow1c2 = xiow1c6;
                            map11 = map9;
                            map13 = map18;
                            map12 = map6;
                            j13 = j33;
                            i3 = 0;
                            j14 = 0;
                            Ads_z = true;
                        } else {
                            if (z5) {
                                yh9SB12.DeqBrqJkz(j37, yq3eB2 == null ? V52WZf.QVd7WzeM : !yq3eB2.ezDzCv6 ? V52WZf.ETXmI : V52WZf.yzolvGg, false);
                            }
                            Trace.beginSection("kf:prepareVideos");
                            list4 = list11;
                            xiow1c2 = xiow1c6;
                            j12 = j37;
                            try {
                                boolean vnhhF08tq = yh9SB12.vnhhF08tq(j12, j36, list4, map19, wZgCypW2);
                                set = wZgCypW2;
                                Trace.endSection();
                                int i33 = (!yh9SB12.JYycKj || yh9SB12.whjgU.qKXwb9) ? 4 : 24;
                                int IexGxNR = EffectDef_kg2B870dM.IexGxNR(list4, map19);
                                i2 = ((!z5 || yh9SB12.JYycKj) && !vnhhF08tq && yh9SB12.OR3ZV9Ue < i33 && IexGxNR == yh9SB12.krCyMP) ? yh9SB12.RJNeFuOXC : 0;
                                if (i2 != 0) {
                                    yh9SB12.OR3ZV9Ue++;
                                    yh9SB12.vm8bbaTX(32L);
                                    j36 = j36;
                                    map10 = map19;
                                    map11 = map9;
                                    fArr = y5Wb1RRUB;
                                    map13 = map18;
                                    map12 = map6;
                                    j13 = j33;
                                    j14 = 0;
                                    Ads_z = false;
                                    iArr = udFZ2CUi;
                                    i3 = 0;
                                } else {
                                    yh9SB12.OR3ZV9Ue = 0;
                                    int AAWjF6fH = yh9SB12.AAWjF6fH(yq3eB2);
                                    yh9SB12.whjgU.LjzdkTaiR = false;
                                    yh9SB12.tGbU5au.clear();
                                    yh9SB12.M2b6zB.clear();
                                    yh9SB12.WfEYtijf = false;
                                    yh9SB12.whjgU.kYyJL6z = false;
                                    yh9SB12.nATouEU = false;
                                    Trace.beginSection("kf:composite");
                                    map10 = map19;
                                    map11 = map9;
                                    map12 = map6;
                                    j13 = j33;
                                    try {
                                        yh9SB12.VIhQS3(AAWjF6fH, j12, j36, list4, map11, map10, map12, y5Wb1RRUB, l844Z, map18);
                                        i2 = AAWjF6fH;
                                        j12 = j12;
                                        list4 = list4;
                                        fArr = y5Wb1RRUB;
                                        map13 = map18;
                                        Trace.endSection();
                                        if (!yh9SB12.whjgU.EdgpIq || yh9SB12.u7AVZt5()) {
                                            yh9SB12.Je7HgT.remove(Long.valueOf(j35));
                                            boolean z11 = (Timeline_vOY1MgJ.LyrUgTu(list4) && yh9SB12.u7AVZt5()) ? false : true;
                                            LinkedHashMap linkedHashMap = yh9SB12.A05T2PMh;
                                            if (z11) {
                                                j36 = j36;
                                                linkedHashMap.put(Long.valueOf(j35), new Yq3eB(i2, i31, !yh9SB12.u7AVZt5(), yh9SB12.K9OlLG, yh9SB12.HyZdy(j12, list4), false));
                                                if (!yh9SB12.u7AVZt5() && whjgU6 != null) {
                                                    yh9SB12.VIhQS3.yzolvGg(i2, whjgU6.longValue());
                                                }
                                                i3 = 0;
                                            } else {
                                                j36 = j36;
                                                linkedHashMap.remove(Long.valueOf(j35));
                                                i3 = i2;
                                            }
                                            yh9SB12.M2b6zB(yh9SB12.CaRhJh1);
                                            boolean z12 = !yh9SB12.u7AVZt5();
                                            yh9SB12.RJNeFuOXC = yh9SB12.A05T2PMh.containsKey(Long.valueOf(j35)) ? i2 : 0;
                                            Ads_z = z12;
                                        } else {
                                            yh9SB12.A05T2PMh(j35, i31, yh9SB12.HyZdy(j12, list4));
                                            yh9SB12.EdgpIq(i2);
                                            yh9SB12.RJNeFuOXC = 0;
                                            j36 = j36;
                                            i3 = 0;
                                            i2 = 0;
                                            Ads_z = true;
                                        }
                                        yh9SB12.krCyMP = IexGxNR;
                                        if (yh9SB12.u7AVZt5() && !yh9SB12.WfEYtijf && !yh9SB12.whjgU.kYyJL6z && !yh9SB12.nATouEU) {
                                            yh9SB12.ezDzCv6.ul9uLJUM();
                                        } else if (!yh9SB12.u7AVZt5()) {
                                            yh9SB12.Je7HgT();
                                        }
                                        j14 = 0;
                                        yh9SB12.tbvUv = 0L;
                                        yh9SB12.y5Wb1RRUB = 0L;
                                        iArr = udFZ2CUi;
                                    } catch (Throwable th) {
                                        Trace.endSection();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        }
                        yh9SB12.ul9uLJUM(i2, iArr);
                        if (i3 != 0) {
                            yh9SB12.EdgpIq(i3);
                        }
                        if (Ads_z && yh9SB12.Kw4VCW3 == j14) {
                            yh9SB12.Kw4VCW3 = SystemClock.uptimeMillis();
                        }
                        if (Ads_z && i2 != 0 && (hFC7p = yh9SB12.vnhhF08tq) != null) {
                            yh9SB12.vnhhF08tq = null;
                            try {
                                qTFpCLH = yh9SB12.HFMOOd6dn(i2, yh9SB12.udFZ2CUi);
                            } catch (Throwable th3) {
                                qTFpCLH = new DataModel_QTFpCLH(th3);
                            }
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = null;
                            }
                            hFC7p.invoke((Bitmap) qTFpCLH);
                        }
                        if (Ads_z || !yh9SB12.udFZ2CUi(j13)) {
                            map14 = map10;
                            j15 = j36;
                            j16 = j12;
                        } else {
                            long uptimeMillis3 = SystemClock.uptimeMillis();
                            yh9SB12.NrZbcH = uptimeMillis3;
                            List list12 = list4;
                            long j38 = j36;
                            long j39 = j12;
                            try {
                                yh9SB12.NypfFTf(xiow1c2, j39, j38, list12, map11, map10, map12, map13, fArr);
                                map14 = map10;
                                j16 = j39;
                                j15 = j38;
                                list4 = list12;
                                try {
                                    yh9SB12.ZcicS = 0;
                                } catch (RuntimeException e) {
                                    e = e;
                                    yh9SB12.IexGxNR(e);
                                    long uptimeMillis4 = SystemClock.uptimeMillis() - uptimeMillis3;
                                    j17 = yh9SB12.RB9Whqf;
                                    if (j17 != j14) {
                                    }
                                    yh9SB12.RB9Whqf = uptimeMillis4;
                                    if (z9) {
                                    }
                                    j9 = j16;
                                    yh9SB1 = yh9SB12;
                                    if (z5) {
                                    }
                                }
                            } catch (RuntimeException e2) {
                                e = e2;
                                map14 = map10;
                                j16 = j39;
                                j15 = j38;
                                list4 = list12;
                            }
                            long uptimeMillis42 = SystemClock.uptimeMillis() - uptimeMillis3;
                            j17 = yh9SB12.RB9Whqf;
                            if (j17 != j14) {
                                uptimeMillis42 = ((j17 * 3) + uptimeMillis42) / 4;
                            }
                            yh9SB12.RB9Whqf = uptimeMillis42;
                        }
                        if (z9 && !yh9SB12.BeCsUfuE(j16)) {
                            yh9SB12.nxY6Wnl(yh9SB12.whjgU.v1apS + j16, j15, list4, map14, set);
                        }
                        j9 = j16;
                        yh9SB1 = yh9SB12;
                    }
                }
                j14 = 0;
                Ads_z = true;
                map10 = map19;
                j12 = j37;
                map11 = map9;
                yh9SB12.ul9uLJUM(i2, iArr);
                if (i3 != 0) {
                }
                if (Ads_z) {
                    yh9SB12.Kw4VCW3 = SystemClock.uptimeMillis();
                }
                if (Ads_z) {
                    yh9SB12.vnhhF08tq = null;
                    qTFpCLH = yh9SB12.HFMOOd6dn(i2, yh9SB12.udFZ2CUi);
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    }
                    hFC7p.invoke((Bitmap) qTFpCLH);
                }
                if (Ads_z) {
                }
                map14 = map10;
                j15 = j36;
                j16 = j12;
                if (z9) {
                    yh9SB12.nxY6Wnl(yh9SB12.whjgU.v1apS + j16, j15, list4, map14, set);
                }
                j9 = j16;
                yh9SB1 = yh9SB12;
            }
            if (z5 && yh9SB1.v1apS() && j9 < yh9SB1.rGxYDgGQl) {
                yh9SB1.ezDzCv6.ul9uLJUM();
                return;
            }
            return;
        }
        Map map20 = xuhrwx0hg2.vm8bbaTX;
        map = map20;
        Map map152 = r1.whjgU.QsFrG;
        xuhRWx0Hg xuhrwx0hg32 = r1.whjgU;
        if (z5) {
        }
        j5 = j3;
        Map map162 = map2;
        r1.pCMOplmOO(j5, j4, list);
        list2 = list;
        long j292 = j4;
        xIoW1C xiow1c42 = xiow1c;
        r1.VqSO4Lt(xiow1c42);
        long j302 = r1.whjgU.rhcemTaC;
        if (j302 == Long.MIN_VALUE) {
        }
        xuhRWx0Hg xuhrwx0hg42 = r1.whjgU;
        xuhrwx0hg42.qKXwb9 = z6;
        Map map172 = map152;
        long j312 = xuhrwx0hg42.rhcemTaC;
        if (j312 == Long.MIN_VALUE) {
        }
        xuhrwx0hg42.rhcemTaC = j5;
        if (j5 == r1.rhcemTaC) {
        }
        ezDzCv6 = xuhrwx0hg42.ezDzCv6(j5);
        if (!r1.wG8XtF) {
        }
        xIoW1C xiow1c62 = xiow1c42;
        j8 = j292;
        map5 = map172;
        map6 = map162;
        long j332 = j6;
        boolean z92 = z7;
        List l844Z2 = r1.l844Z(j5, map, ezDzCv6);
        MotionBlurLayerManager.updateFrameCenterMs(r1, j5);
        r1.whjgU.rj2oTU(MotionBlurLayerManager.filterAndScaleVelocityMap(r1, r1.K9OlLG(l844Z2, list2, map5, j8), map, list2));
        Set wZgCypW22 = r1.wZgCypW(j5, j8, list2, map, map5, map6, ezDzCv6);
        r1.f6rOkeW.UgSSdblux(0.059f, 0.059f, 0.059f, 1.0f);
        r1.f6rOkeW.l844Z(i);
        udFZ2CUi = Graphics_yhKfRoIU.udFZ2CUi(xiow1c62.f6rOkeW(), r1.LjzdkTaiR().QVd7WzeM, r1.LjzdkTaiR().ETXmI);
        y5Wb1RRUB = Graphics_yhKfRoIU.y5Wb1RRUB(xiow1c62.f6rOkeW, xiow1c62.whjgU);
        if (r1.nRQYckxJL) {
        }
        r1.f6rOkeW.AAWjF6fH(3089);
        GLRender_iAknp iaknp2 = r1.f6rOkeW;
        int i272 = udFZ2CUi[0];
        int i282 = udFZ2CUi[1];
        int i292 = udFZ2CUi[2];
        int i302 = udFZ2CUi[3];
        iaknp2.getClass();
        GLES20.glScissor(i272, i282, i292, i302);
        long j342 = r1.LjzdkTaiR().ADIKda;
        r1.f6rOkeW.UgSSdblux(((j342 >> 16) & 255) / 255.0f, ((j342 >> 8) & 255) / 255.0f, (j342 & 255) / 255.0f, ((j342 >> 24) & 255) / 255.0f);
        r1.f6rOkeW.l844Z(16384);
        r1.f6rOkeW.qLct9R1Ik(udFZ2CUi[0], udFZ2CUi[1], udFZ2CUi[2], udFZ2CUi[3]);
        r1.CaRhJh1(r1.lfEweIeJ());
        r1.QsFrG(r1.rDKpR1());
        ETXmI(r1, y5Wb1RRUB, j5, j8, list2, map, map5, map6, ezDzCv6);
        j9 = j5;
        r1.f6rOkeW.pCMOplmOO(3089);
        yh9SB1 = r1;
        if (z5) {
        }
    }
}
