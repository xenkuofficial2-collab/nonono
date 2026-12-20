package com.alluka.keyflawx.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.X5PRUel;
import defpackage.A9wpCYS;
import defpackage.Ag92vGOx1;
import defpackage.DtCPkAhvHS;
import defpackage.FLGa5;
import defpackage.K0ByhRNIW;
import defpackage.MPkTA3x;
import defpackage.MxOrvpb7;
import defpackage.OeH2scV0n;
import defpackage.PKZt48;
import defpackage.PXZr6bp;
import defpackage.RG1xsfDXV;
import defpackage.SpeIa36AK;
import defpackage.T6lqm57d;
import defpackage.V5wTnZ;
import defpackage.XcKdE5p6S;
import defpackage.ZVGjb;
import defpackage.ahYTF0COw;
import defpackage.bCGxr6C;
import defpackage.bW2OMIiKt;
import defpackage.bcOBOeMNL;
import defpackage.d5fsFvv1S;
import defpackage.dw;
import defpackage.gq7GagNCLz;
import defpackage.iBxA65F0Pq;
import defpackage.jmuqr;
import defpackage.kpF3wsvz;
import defpackage.ku1nCC8J;
import defpackage.kw71SC;
import defpackage.lpDEzQ097;
import defpackage.myUIEhJBoN;
import defpackage.oL8HshFc;
import defpackage.rMiNPd;
import defpackage.satMbpofb;
import defpackage.tjvwl;
import defpackage.tlLCyjz;
import defpackage.tmdp93GpN2;
import defpackage.ts0;
import defpackage.varqfz4;
import defpackage.wrznDVW;
import defpackage.xCKivj;
import defpackage.xxxBs8;
import defpackage.zoc2E;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class LandscapeIdlePanel {
    public static volatile boolean CGCJaHsiIM;
    public static volatile Bitmap GNJJJSAf;
    public static volatile String IIZXRTC;
    public static volatile V5wTnZ PQeTSVc;
    public static volatile K0ByhRNIW TmbWSdE;
    public static volatile boolean be1UVu8;
    public static volatile PKZt48 gF9zmS4;
    public static volatile satMbpofb w0KhwPmH4;
    public static final LandscapeIdlePanel VjuiSz15 = new LandscapeIdlePanel();
    public static volatile WeakReference UHRdfFZU = new WeakReference(null);
    public static volatile WeakReference GKq38MfC = new WeakReference(null);
    public static volatile WeakReference c3kDDFvK3 = new WeakReference(null);
    public static volatile WeakReference sJLpDVHI = new WeakReference(null);
    public static volatile WeakReference hwGIq43 = new WeakReference(null);
    public static final tmdp93GpN2 rebHBOT7M = new tmdp93GpN2();

    public static final void CGCJaHsiIM() {
        OeH2scV0n oeH2scV0n = (OeH2scV0n) hwGIq43.get();
        if (oeH2scV0n == null) {
            return;
        }
        hwGIq43 = new WeakReference(null);
        try {
            oeH2scV0n.f6rOkeW();
        } catch (Throwable unused) {
        }
    }

    public static final void GKq38MfC(boolean z) {
        if (be1UVu8 != z) {
            be1UVu8 = z;
            try {
                V5wTnZ v5wTnZ = PQeTSVc;
                if (v5wTnZ != null) {
                    v5wTnZ.setValue(Boolean.valueOf(z));
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            CGCJaHsiIM();
            try {
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) UHRdfFZU.get();
                if (bcoboemnl != null && bcoboemnl.getValue() != null) {
                    bcoboemnl.setValue(null);
                }
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) c3kDDFvK3.get();
                if (bcoboemnl2 == null || !SpeIa36AK.GNJJJSAf(bcoboemnl2.getValue(), Boolean.TRUE)) {
                    return;
                }
                bcoboemnl2.setValue(Boolean.FALSE);
            } catch (Throwable unused2) {
            }
        }
    }

    public static oL8HshFc GNJJJSAf(float f) {
        oL8HshFc ol8hshfc = new oL8HshFc();
        for (int i = 0; i < 16; i++) {
            double d = (i / 16) * 3.141592653589793d * 2.0d;
            float cos = (((float) Math.cos(d)) * 2.0f) + 12.0f;
            float sin = (((float) Math.sin(d)) * 2.0f) + f;
            if (i == 0) {
                ol8hshfc.AAWjF6fH(cos, sin);
            } else {
                ol8hshfc.pCMOplmOO(cos, sin);
            }
        }
        ol8hshfc.ezDzCv6();
        return ol8hshfc;
    }

    public static boolean UHRdfFZU(K0ByhRNIW k0ByhRNIW, rMiNPd rminpd) {
        if (rminpd == null) {
            return false;
        }
        if (k0ByhRNIW == K0ByhRNIW.LyrUgTu || k0ByhRNIW == K0ByhRNIW.wZgCypW) {
            return rminpd == rMiNPd.TEXT;
        }
        if (k0ByhRNIW == K0ByhRNIW.VqSO4Lt) {
            return rminpd == rMiNPd.SHAPE;
        }
        if (k0ByhRNIW == K0ByhRNIW.K9OlLG) {
            return rminpd == rMiNPd.SOLID;
        }
        if (k0ByhRNIW == K0ByhRNIW.qLct9R1Ik || k0ByhRNIW == K0ByhRNIW.v1apS) {
            return rminpd == rMiNPd.CAMERA;
        }
        if (k0ByhRNIW == K0ByhRNIW.rj2oTU) {
            return rminpd == rMiNPd.LIGHT;
        }
        if (k0ByhRNIW == K0ByhRNIW.yzolvGg) {
            return rminpd == rMiNPd.AUDIO || rminpd == rMiNPd.VIDEO;
        }
        if (k0ByhRNIW == K0ByhRNIW.rGxYDgGQl) {
            return rminpd == rMiNPd.VECTOR || rminpd == rMiNPd.SHAPE;
        }
        if (k0ByhRNIW == K0ByhRNIW.AAWjF6fH) {
            return rminpd != rMiNPd.AUDIO;
        }
        if (k0ByhRNIW == K0ByhRNIW.ADIKda || k0ByhRNIW == K0ByhRNIW.QVd7WzeM || k0ByhRNIW == K0ByhRNIW.ETXmI || k0ByhRNIW == K0ByhRNIW.O6GpiiET || k0ByhRNIW == K0ByhRNIW.LjzdkTaiR || k0ByhRNIW == K0ByhRNIW.kYyJL6z || k0ByhRNIW == K0ByhRNIW.u7AVZt5 || k0ByhRNIW == K0ByhRNIW.nccOKIk2y || k0ByhRNIW == K0ByhRNIW.efpUr || k0ByhRNIW == K0ByhRNIW.wG8XtF) {
            return true;
        }
        throw new bCGxr6C();
    }

    public static final Bitmap VjuiSz15(Context context) {
        LandscapeIdlePanel landscapeIdlePanel = VjuiSz15;
        Bitmap bitmap = GNJJJSAf;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        if (!CGCJaHsiIM) {
            synchronized (landscapeIdlePanel) {
                Bitmap bitmap2 = GNJJJSAf;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    return bitmap2;
                }
                if (CGCJaHsiIM) {
                    return null;
                }
                CGCJaHsiIM = true;
                try {
                    InputStream open = context.getAssets().open("keyflaw_idle_mascot.png");
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        Bitmap decodeStream = BitmapFactory.decodeStream(open, null, options);
                        if (decodeStream != null) {
                            GNJJJSAf = decodeStream;
                        }
                        SpeIa36AK.c3kDDFvK3(open, null);
                        return decodeStream;
                    } finally {
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static final xxxBs8 applyPanelContentHeight(xxxBs8 xxxbs8, float f) {
        try {
            return gF9zmS4() ? K1RHrz.ADIKda(xxxbs8, Float.NaN, f) : K1RHrz.pCMOplmOO(xxxbs8, f);
        } catch (Throwable unused) {
            return K1RHrz.pCMOplmOO(xxxbs8, f);
        }
    }

    public static final xxxBs8 buildLockedLandscapeOverlayModifier(Object obj) {
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        SpeIa36AK.gF9zmS4(obj, "null cannot be cast to non-null type defpackage.ZVGjb");
        xxxBs8 VqSO4Lt = X5PRUel.VqSO4Lt(((ZVGjb) obj).f6rOkeW(ag92vGOx1, MxOrvpb7.rj2oTU), MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6, 77.0f, MPkTA3x.ezDzCv6);
        float f = 360.0f;
        try {
            Object value = varqfz4.whjgU.getValue();
            zoc2E zoc2e = value instanceof zoc2E ? (zoc2E) value : null;
            if (zoc2e != null) {
                f = zoc2e.ADIKda;
            }
        } catch (Throwable unused) {
        }
        float f2 = f - 77.0f;
        if (f2 < 180.0f) {
            f2 = 180.0f;
        }
        return K1RHrz.rj2oTU(VqSO4Lt, f2);
    }

    public static final void captureActivePanelState(Object obj) {
        if (obj instanceof bcOBOeMNL) {
            UHRdfFZU = new WeakReference(obj);
        }
    }

    public static final void captureLayersList(Object obj) {
        if (obj instanceof ku1nCC8J) {
            sJLpDVHI = new WeakReference(obj);
        }
    }

    public static final void captureSelectedLayerState(Object obj) {
        if (obj instanceof bcOBOeMNL) {
            GKq38MfC = new WeakReference(obj);
        }
    }

    public static final void captureShowAddShapeState(Object obj) {
        if (obj instanceof bcOBOeMNL) {
            c3kDDFvK3 = new WeakReference(obj);
        }
    }

    public static final xxxBs8 decorateRightPanelColumnModifier(xxxBs8 xxxbs8) {
        if (!gF9zmS4()) {
            return xxxbs8;
        }
        try {
            return K1RHrz.pCMOplmOO(xxxbs8, XcKdE5p6S.pCMOplmOO());
        } catch (Throwable unused) {
            return xxxbs8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x022d, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.rj2oTU) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0123, code lost:
    
        if (r6.equals("blend") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x020b, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.QVd7WzeM) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x012d, code lost:
    
        if (r6.equals("audio") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0137, code lost:
    
        if (r6.equals("warp") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0147, code lost:
    
        if (r6.equals("text") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x025a, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.LyrUgTu) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x025e, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.wZgCypW) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0262, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.VqSO4Lt) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0266, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.K9OlLG) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x026a, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.rGxYDgGQl) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x026e, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.nccOKIk2y) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0151, code lost:
    
        if (r6.equals("teks") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0161, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.kYyJL6z) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x016b, code lost:
    
        if (r6.equals("move") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0175, code lost:
    
        if (r6.equals("mask") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01c3, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.LjzdkTaiR) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x017f, code lost:
    
        if (r6.equals("efek") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x024b, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.ADIKda) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0189, code lost:
    
        if (r6.equals("edit") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0193, code lost:
    
        if (r6.equals("rig") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01a3, code lost:
    
        if (r6.equals("opasitas") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01ad, code lost:
    
        if (r6.equals("volume") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01bd, code lost:
    
        if (r6.equals("topeng") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01cd, code lost:
    
        if (r6.equals("puppet") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x023c, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.u7AVZt5) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01d7, code lost:
    
        if (r6.equals("pindah") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01e7, code lost:
    
        if (r6.equals("kamera") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x021a, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.qLct9R1Ik) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x021e, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.v1apS) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01f1, code lost:
    
        if (r6.equals("opacity") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01fb, code lost:
    
        if (r6.equals("effect") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0205, code lost:
    
        if (r6.equals("campur") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0215, code lost:
    
        if (r6.equals("camera") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0228, code lost:
    
        if (r6.equals("cahaya") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0237, code lost:
    
        if (r6.equals("boneka") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0246, code lost:
    
        if (r6.equals("effects") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0255, code lost:
    
        if (r6.equals("sunting") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.qLct9R1Ik) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0056, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.yzolvGg) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x005b, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.QVd7WzeM) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0060, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.AAWjF6fH) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0065, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.ADIKda) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006a, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.efpUr) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x006f, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.rj2oTU) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0074, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.nccOKIk2y) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0079, code lost:
    
        if (r1 == defpackage.K0ByhRNIW.kYyJL6z) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d7, code lost:
    
        if (r6.equals("parameter") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0199, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.efpUr) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00e1, code lost:
    
        if (r6.equals("lengkung") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x013d, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.wG8XtF) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00eb, code lost:
    
        if (r6.equals("transform") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01dd, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.AAWjF6fH) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00f5, code lost:
    
        if (r6.equals("kecepatan") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x010f, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.ETXmI) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00ff, code lost:
    
        if (r6.equals("suara") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b3, code lost:
    
        if (r1 != defpackage.K0ByhRNIW.yzolvGg) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0109, code lost:
    
        if (r6.equals("speed") == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0119, code lost:
    
        if (r6.equals("light") == false) goto L229;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final xxxBs8 decorateRightRailItemModifier(xxxBs8 xxxbs8, String str, OeH2scV0n oeH2scV0n) {
        boolean z;
        boolean z2;
        String obj;
        int hashCode;
        int i;
        int i2;
        bcOBOeMNL bcoboemnl;
        boolean z3 = false;
        try {
            z = varqfz4.f6rOkeW();
        } catch (Throwable unused) {
            z = false;
        }
        if (z) {
            K0ByhRNIW k0ByhRNIW = null;
            try {
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) UHRdfFZU.get();
                Object value = bcoboemnl2 != null ? bcoboemnl2.getValue() : null;
                if (value instanceof K0ByhRNIW) {
                    k0ByhRNIW = (K0ByhRNIW) value;
                }
            } catch (Throwable unused2) {
            }
            try {
                bcoboemnl = (bcOBOeMNL) c3kDDFvK3.get();
            } catch (Throwable unused3) {
            }
            if (bcoboemnl != null) {
                z2 = SpeIa36AK.GNJJJSAf(bcoboemnl.getValue(), Boolean.TRUE);
                if ((oeH2scV0n instanceof bW2OMIiKt) && k0ByhRNIW != null) {
                    i2 = ((bW2OMIiKt) oeH2scV0n).ADIKda;
                    if (i2 == 4) {
                        if (i2 != 12) {
                            switch (i2) {
                            }
                            if (z3) {
                                try {
                                    tjvwl whjgU = kw71SC.whjgU(8.0f);
                                    xxxBs8 kYyJL6z = dw.kYyJL6z(X5PRUel.QVd7WzeM(xxxbs8, 4.0f, 2.0f), whjgU);
                                    ThemeColorManager.VjuiSz15.hwGIq43();
                                    int i3 = ThemeColorManager.UHRdfFZU;
                                    boolean wMfnL4Ss = ThemeColorManager.wMfnL4Ss();
                                    boolean KFWzVXZUa = ThemeColorManager.KFWzVXZUa(i3);
                                    int i4 = -637534209;
                                    if (wMfnL4Ss) {
                                        i = -14803422;
                                    } else if (KFWzVXZUa) {
                                        i = 419430399;
                                    } else {
                                        int GKq38MfC2 = ThemeColorManager.GKq38MfC(-15461354, i3, 0.16f);
                                        i4 = ThemeColorManager.f7PKgqLlb0(i3, 230);
                                        i = GKq38MfC2;
                                    }
                                    return androidx.compose.foundation.X5PRUel.whjgU(kYyJL6z, ThemeColorManager.Pklcmu2(i), whjgU).l844Z(new BorderModifierNodeElement(1.0f, new T6lqm57d(ThemeColorManager.Pklcmu2(i4)), whjgU));
                                } catch (Throwable unused4) {
                                    return xxxbs8;
                                }
                            }
                        }
                    }
                }
                if (str != null && (obj = DtCPkAhvHS.YlnM712G(str).toString()) != null) {
                    String lowerCase = obj.toLowerCase(Locale.ROOT);
                    SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                    hashCode = lowerCase.hashCode();
                    if (hashCode != -1392642657 ? !lowerCase.equals("bentuk") : !(hashCode == -903568142 ? lowerCase.equals("shapes") : !(hashCode != 109399969 || !lowerCase.equals("shape")))) {
                        if (k0ByhRNIW != null) {
                            switch (lowerCase.hashCode()) {
                                case -1856500934:
                                    break;
                                case -1833928446:
                                    break;
                                case -1383422182:
                                    break;
                                case -1367904481:
                                    break;
                                case -1367751899:
                                    break;
                                case -1367741218:
                                    break;
                                case -1306084975:
                                    break;
                                case -1267206133:
                                    break;
                                case -1138718691:
                                    break;
                                case -988156458:
                                    break;
                                case -977002956:
                                    break;
                                case -868037783:
                                    break;
                                case -810883302:
                                    break;
                                case -613908752:
                                    break;
                                case 112912:
                                    break;
                                case 3108362:
                                    break;
                                case 3110151:
                                    break;
                                case 3344108:
                                    break;
                                case 3357649:
                                    break;
                                case 3446929:
                                    if (lowerCase.equals("pose")) {
                                        break;
                                    }
                                    break;
                                case 3556249:
                                    break;
                                case 3556653:
                                    break;
                                case 3641992:
                                    break;
                                case 93166550:
                                    break;
                                case 93823057:
                                    break;
                                case 102970646:
                                    break;
                                case 109641799:
                                    break;
                                case 109787310:
                                    break;
                                case 472619604:
                                    break;
                                case 1052666732:
                                    break;
                                case 1936146581:
                                    break;
                                case 1954460585:
                                    break;
                            }
                        }
                    }
                }
                if (z3) {
                }
            }
            z2 = false;
            if (oeH2scV0n instanceof bW2OMIiKt) {
                i2 = ((bW2OMIiKt) oeH2scV0n).ADIKda;
                if (i2 == 4) {
                }
            }
            if (str != null) {
                String lowerCase2 = obj.toLowerCase(Locale.ROOT);
                SpeIa36AK.UHRdfFZU(lowerCase2, "toLowerCase(...)");
                hashCode = lowerCase2.hashCode();
                z3 = hashCode != -1392642657 ? z2 : z2;
            }
            if (z3) {
            }
        }
        return xxxbs8;
    }

    public static boolean gF9zmS4() {
        try {
            return varqfz4.f6rOkeW();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final boolean observeShowLayerOptions() {
        try {
            V5wTnZ v5wTnZ = PQeTSVc;
            if (v5wTnZ == null) {
                v5wTnZ = lpDEzQ097.Nz1TwXGk(Boolean.valueOf(be1UVu8));
                PQeTSVc = v5wTnZ;
            }
            Object value = v5wTnZ.getValue();
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return be1UVu8;
    }

    public static final void registerCurveCloseCallback(OeH2scV0n oeH2scV0n) {
        hwGIq43 = oeH2scV0n != null ? new WeakReference(oeH2scV0n) : new WeakReference(null);
    }

    public static final void render(A9wpCYS a9wpCYS) {
        a9wpCYS.rinpGNjq6(1388412688);
        androidx.compose.ui.viewinterop.X5PRUel.f6rOkeW(new PXZr6bp(), Ag92vGOx1.f6rOkeW.l844Z(K1RHrz.ezDzCv6), new tlLCyjz(), a9wpCYS, 48, 0);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final void renderLandscapeCenterSpacer(Object obj, A9wpCYS a9wpCYS) {
        xxxBs8 f6rOkeW;
        if (gF9zmS4()) {
            try {
                jmuqr jmuqrVar = obj instanceof jmuqr ? (jmuqr) obj : null;
                if (jmuqrVar == null) {
                    jmuqrVar = jmuqr.f6rOkeW;
                }
                f6rOkeW = jmuqrVar.f6rOkeW(Ag92vGOx1.f6rOkeW, 1.0f, true);
                RG1xsfDXV.l844Z(a9wpCYS, f6rOkeW);
            } catch (Throwable unused) {
            }
        }
    }

    public static final void renderLeftRailLayerOptionsButton(A9wpCYS a9wpCYS) {
        a9wpCYS.rinpGNjq6(1388412720);
        boolean observeShowLayerOptions = observeShowLayerOptions();
        xxxBs8 IIZXRTC2 = ThemeColorManager.IIZXRTC(null, observeShowLayerOptions, 44.0f, 4.0f);
        long topBarToggleActiveIconComposeColor = observeShowLayerOptions ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : FLGa5.l844Z;
        LandscapeIdlePanel landscapeIdlePanel = VjuiSz15;
        PKZt48 pKZt48 = gF9zmS4;
        if (pKZt48 == null) {
            synchronized (landscapeIdlePanel) {
                pKZt48 = gF9zmS4;
                if (pKZt48 == null) {
                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Keyflaw.LayerOptionsMoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, GNJJJSAf(5.5f).f6rOkeW, 0, t6lqm57d, 1.0f, null, MPkTA3x.ezDzCv6, 1, 1, 4.0f);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, GNJJJSAf(12.0f).f6rOkeW, 0, t6lqm57d, 1.0f, null, MPkTA3x.ezDzCv6, 1, 1, 4.0f);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, GNJJJSAf(18.5f).f6rOkeW, 0, t6lqm57d, 1.0f, null, MPkTA3x.ezDzCv6, 1, 1, 4.0f);
                    pKZt48 = d5fsfvv1s.whjgU();
                    gF9zmS4 = pKZt48;
                }
            }
        }
        ts0.ADIKda(rebHBOT7M, IIZXRTC2, false, null, null, ahYTF0COw.ABtCvv(1322201461, new gq7GagNCLz(pKZt48, topBarToggleActiveIconComposeColor), a9wpCYS), a9wpCYS, 1572870, 60);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final satMbpofb resolveCurveColumnArrangement(satMbpofb satmbpofb) {
        return satmbpofb;
    }

    public static final xxxBs8 resolveCurveGraphModifier(xxxBs8 xxxbs8) {
        return xxxbs8;
    }

    public static final satMbpofb resolveCurvePresetsArrangement(satMbpofb satmbpofb) {
        if (gF9zmS4()) {
            satMbpofb satmbpofb2 = w0KhwPmH4;
            if (satmbpofb2 != null) {
                return satmbpofb2;
            }
            try {
                xCKivj xckivj = new xCKivj(4.0f, false, new iBxA65F0Pq());
                w0KhwPmH4 = xckivj;
                return xckivj;
            } catch (Throwable unused) {
            }
        }
        return satmbpofb;
    }

    public static final xxxBs8 resolveInnerCurveCanvasModifier(xxxBs8 xxxbs8) {
        if (!gF9zmS4()) {
            return xxxbs8;
        }
        float f = 360.0f;
        try {
            Object value = varqfz4.whjgU.getValue();
            zoc2E zoc2e = value instanceof zoc2E ? (zoc2E) value : null;
            if (zoc2e != null) {
                f = zoc2e.ADIKda;
            }
        } catch (Throwable unused) {
        }
        float f2 = (f - 77.0f) - 112.0f;
        if (f2 < 140.0f) {
            f2 = 140.0f;
        }
        try {
            return BJ6if9D7.f6rOkeW.f6rOkeW(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), f2 + 24.0f), MxOrvpb7.wZgCypW);
        } catch (Throwable unused2) {
            return xxxbs8;
        }
    }

    public static final satMbpofb resolvePanelContentArrangement(satMbpofb satmbpofb) {
        return satmbpofb;
    }

    public static final satMbpofb resolveRightPanelOuterArrangement(satMbpofb satmbpofb) {
        if (!gF9zmS4()) {
            return satmbpofb;
        }
        try {
            return kpF3wsvz.ul9uLJUM;
        } catch (Throwable unused) {
            return satmbpofb;
        }
    }

    public static final void syncPanelState() {
        bcOBOeMNL bcoboemnl;
        wrznDVW wrzndvw;
        boolean z;
        try {
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) GKq38MfC.get();
            if (bcoboemnl2 != null && (bcoboemnl = (bcOBOeMNL) UHRdfFZU.get()) != null) {
                ku1nCC8J ku1ncc8j = (ku1nCC8J) sJLpDVHI.get();
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) c3kDDFvK3.get();
                Object value = bcoboemnl2.getValue();
                String str = value instanceof String ? (String) value : null;
                boolean z2 = false;
                if (str != null && ku1ncc8j != null) {
                    int size = ku1ncc8j.size();
                    for (int i = 0; i < size; i++) {
                        Object obj = ku1ncc8j.get(i);
                        wrzndvw = obj instanceof wrznDVW ? (wrznDVW) obj : null;
                        if (wrzndvw != null && SpeIa36AK.GNJJJSAf(wrzndvw.f6rOkeW, str)) {
                            break;
                        }
                    }
                }
                wrzndvw = null;
                if (str != null && ku1ncc8j != null && wrzndvw == null) {
                    bcoboemnl2.setValue(null);
                    str = null;
                }
                Object value2 = bcoboemnl.getValue();
                K0ByhRNIW k0ByhRNIW = value2 instanceof K0ByhRNIW ? (K0ByhRNIW) value2 : null;
                if (str == null) {
                    IIZXRTC = null;
                    CGCJaHsiIM();
                    if (be1UVu8) {
                        GKq38MfC(false);
                    }
                    if (k0ByhRNIW != K0ByhRNIW.O6GpiiET) {
                        TmbWSdE = null;
                        if (k0ByhRNIW != null) {
                            bcoboemnl.setValue(null);
                            return;
                        }
                        return;
                    }
                    boolean z3 = TmbWSdE != K0ByhRNIW.O6GpiiET;
                    if (bcoboemnl3 != null && SpeIa36AK.GNJJJSAf(bcoboemnl3.getValue(), Boolean.TRUE)) {
                        z2 = true;
                    }
                    if (z3 && z2) {
                        if (bcoboemnl3 != null) {
                            bcoboemnl3.setValue(Boolean.FALSE);
                        }
                        TmbWSdE = k0ByhRNIW;
                        return;
                    } else if (z3 || !z2) {
                        TmbWSdE = k0ByhRNIW;
                        return;
                    } else {
                        bcoboemnl.setValue(null);
                        TmbWSdE = null;
                        return;
                    }
                }
                if (k0ByhRNIW != TmbWSdE) {
                    K0ByhRNIW k0ByhRNIW2 = TmbWSdE;
                    TmbWSdE = k0ByhRNIW;
                    if (k0ByhRNIW2 != null && k0ByhRNIW != null) {
                        CGCJaHsiIM();
                    }
                }
                if (k0ByhRNIW != null && be1UVu8) {
                    GKq38MfC(false);
                }
                if (bcoboemnl3 != null && SpeIa36AK.GNJJJSAf(bcoboemnl3.getValue(), Boolean.TRUE)) {
                    bcoboemnl3.setValue(Boolean.FALSE);
                }
                try {
                    z = varqfz4.f6rOkeW();
                } catch (Throwable unused) {
                    z = false;
                }
                if (!z || str.equals(IIZXRTC)) {
                    if (z) {
                        return;
                    }
                    IIZXRTC = str;
                    return;
                }
                IIZXRTC = str;
                CGCJaHsiIM();
                if (be1UVu8) {
                    GKq38MfC(false);
                }
                rMiNPd rminpd = wrzndvw != null ? wrzndvw.ezDzCv6 : null;
                if (k0ByhRNIW == null || !UHRdfFZU(k0ByhRNIW, rminpd)) {
                    K0ByhRNIW k0ByhRNIW3 = rminpd == rMiNPd.AUDIO ? K0ByhRNIW.yzolvGg : K0ByhRNIW.AAWjF6fH;
                    if (k0ByhRNIW != k0ByhRNIW3) {
                        bcoboemnl.setValue(k0ByhRNIW3);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static final OeH2scV0n wrapRightRailClick(OeH2scV0n oeH2scV0n) {
        if (oeH2scV0n == null) {
            return null;
        }
        return new myUIEhJBoN(oeH2scV0n);
    }
}
