package defpackage;

import android.opengl.GLES20;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_jjUPB9 implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ GLRender_jjUPB9(qkDvyY qkdvyy, bcOBOeMNL bcoboemnl, umLoksz umloksz, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7) {
        this.ADIKda = 0;
        this.AAWjF6fH = qkdvyy;
        this.QVd7WzeM = bcoboemnl;
        this.qLct9R1Ik = umloksz;
        this.ETXmI = bcoboemnl2;
        this.yzolvGg = bcoboemnl3;
        this.LyrUgTu = bcoboemnl4;
        this.wZgCypW = bcoboemnl5;
        this.K9OlLG = bcoboemnl6;
        this.VqSO4Lt = bcoboemnl7;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        RHta768t rHta768t;
        iBO9FsVB ibo9fsvb;
        uIPuN uipun;
        PoseTrack_gUo9vfan guo9vfan;
        ArrayList arrayList;
        boolean Ads_z;
        w3fDSVV w3fdsvv;
        float[] fArr;
        x2H0KUDb1 x2h0kudb1;
        int i = this.ADIKda;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Object obj = this.qLct9R1Ik;
        Object obj2 = this.VqSO4Lt;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.ETXmI;
        Object obj8 = this.QVd7WzeM;
        Object obj9 = this.AAWjF6fH;
        switch (i) {
            case 0:
                qkDvyY qkdvyy = (qkDvyY) obj9;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj8;
                umLoksz umloksz = (umLoksz) obj;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj2;
                if (((Number) bcoboemnl.getValue()).floatValue() != qkdvyy.ezDzCv6) {
                    EffectDef_mkhcLAB.UgSSdblux(umloksz, bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl5, bcoboemnl6, bcoboemnl7, qkDvyY.f6rOkeW(qkdvyy, null, ((Number) bcoboemnl.getValue()).floatValue(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, 59));
                }
                return rHta768t2;
            case 1:
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) obj9;
                ArrayList arrayList2 = (ArrayList) obj8;
                ArrayList arrayList3 = (ArrayList) obj7;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj6;
                gBIdZl gbidzl = (gBIdZl) obj4;
                float[] fArr2 = (float[]) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                Graphics_k91.RJNeFuOXC(q04ayw.rj2oTU, arrayList2, 1, new NEo5Cd(q04ayw, (gSV5U) obj5, 0));
                int size = arrayList3.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj10 = arrayList3.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    bRV89UL brv89ul = (bRV89UL) obj10;
                    eyVXRY.ADIKda = brv89ul;
                    GLRender_SrdR2Jx6 srdR2Jx6 = q04ayw.NypfFTf;
                    gSV5U gsv5u = srdR2Jx6.ezDzCv6;
                    if (gsv5u == null) {
                        Analytics_hLre3N.wZgCypW("Required value was null.");
                        return null;
                    }
                    int i5 = size;
                    eCWVYlLI ecwvylli = new eCWVYlLI(srdR2Jx6.UgSSdblux, srdR2Jx6.ul9uLJUM, srdR2Jx6.l844Z, gsv5u.f6rOkeW, gsv5u.whjgU);
                    TeyuR teyuR = brv89ul.f6rOkeW;
                    q04ayw.HyZdy(brv89ul, ecwvylli, teyuR.whjgU.whjgU, i2 == 0, GLRender_q04aYW.bZnQgG, gbidzl.ADIKda, new fhVIOSq(q04ayw, brv89ul, 0), null, teyuR.ezDzCv6);
                    i2 = i4;
                    size = i5;
                }
                eyVXRY.ADIKda = null;
                Graphics_k91.RJNeFuOXC(q04ayw.rj2oTU, arrayList2, 1, new GLRender_S7kOENk(q04ayw, fArr2, arrayList4, gbidzl, arrayList5, 10));
                return rHta768t2;
            default:
                JPznM1 jPznM1 = (JPznM1) obj9;
                PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) obj8;
                DataModel_yluye yluyeVar = (DataModel_yluye) obj7;
                GLRender_q04aYW q04ayw2 = (GLRender_q04aYW) obj6;
                uIPuN uipun2 = (uIPuN) obj5;
                iBO9FsVB ibo9fsvb2 = (iBO9FsVB) obj4;
                float[] fArr3 = (float[]) obj3;
                A9fVfH659 a9fVfH659 = (A9fVfH659) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                cGMDuv8 cgmduv8 = jPznM1.ezDzCv6;
                float[] fArr4 = jPznM1.f6rOkeW;
                w3fDSVV w3fdsvv2 = cgmduv8.ul9uLJUM;
                if (w3fdsvv2 == null) {
                    w3fdsvv2 = guo9vfan2.ETXmI.HFMOOd6dn;
                }
                if (yluyeVar != null && w3fdsvv2.f6rOkeW && w3fdsvv2.ul9uLJUM) {
                    WorkMgr_w0 w0Var = q04ayw2.vnhhF08tq;
                    x2H0KUDb1 x2h0kudb12 = uipun2.u7AVZt5;
                    if (x2h0kudb12 == null) {
                        x2h0kudb12 = ibo9fsvb2 != null ? ibo9fsvb2.whjgU : null;
                        if (x2h0kudb12 == null) {
                            x2h0kudb12 = guo9vfan2.ul9uLJUM;
                        }
                    }
                    float f = w3fdsvv2.l844Z;
                    List list = (List) yluyeVar.ADIKda;
                    float[] fArr5 = (float[]) yluyeVar.AAWjF6fH;
                    w0Var.getClass();
                    x2h0kudb12.getClass();
                    list.getClass();
                    fArr5.getClass();
                    edw6U7 edw6u7 = (edw6U7) w0Var.ETXmI;
                    rHta768t = rHta768t2;
                    if (edw6u7 == null) {
                        int glCreateShader = GLES20.glCreateShader(35633);
                        int glCreateShader2 = GLES20.glCreateShader(35632);
                        int glCreateProgram = GLES20.glCreateProgram();
                        arrayList = arrayList6;
                        try {
                            Integer valueOf = Integer.valueOf(glCreateShader);
                            ArrayList arrayList7 = CpocdM.f6rOkeW;
                            guo9vfan = guo9vfan2;
                            ibo9fsvb = ibo9fsvb2;
                            uipun = uipun2;
                            Iterator it = oq9Xze3p.w1oFEcp8(new DataModel_yluye(valueOf, Gz2WjOltY.ezDzCv6), new DataModel_yluye(Integer.valueOf(glCreateShader2), CpocdM.ezDzCv6)).iterator();
                            while (it.hasNext()) {
                                DataModel_yluye yluyeVar2 = (DataModel_yluye) it.next();
                                int intValue = ((Number) yluyeVar2.ADIKda).intValue();
                                GLES20.glShaderSource(intValue, (String) yluyeVar2.AAWjF6fH);
                                GLES20.glCompileShader(intValue);
                                int[] iArr = new int[1];
                                Iterator it2 = it;
                                GLES20.glGetShaderiv(intValue, 35713, iArr, 0);
                                if (iArr[0] == 0) {
                                    String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(intValue);
                                    glGetShaderInfoLog.getClass();
                                    throw new IllegalStateException(glGetShaderInfoLog.toString());
                                }
                                GLES20.glAttachShader(glCreateProgram, intValue);
                                it = it2;
                            }
                            GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
                            GLES20.glLinkProgram(glCreateProgram);
                            int[] iArr2 = new int[1];
                            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
                            if (iArr2[0] == 0) {
                                String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
                                glGetProgramInfoLog.getClass();
                                throw new IllegalStateException(glGetProgramInfoLog.toString());
                            }
                            ArrayList UwABhz = BVWVeKmIb.UwABhz(CpocdM.f6rOkeW, oq9Xze3p.w1oFEcp8("uMvp", "uModelView", "uFacing"));
                            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(UwABhz, 10));
                            if (ABtCvv < 16) {
                                ABtCvv = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                            int size2 = UwABhz.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                int i7 = size2;
                                Object obj11 = UwABhz.get(i6);
                                i6++;
                                linkedHashMap.put(obj11, Integer.valueOf(GLES20.glGetUniformLocation(glCreateProgram, (String) obj11)));
                                size2 = i7;
                                UwABhz = UwABhz;
                            }
                            edw6U7 edw6u72 = new edw6U7(glCreateProgram, linkedHashMap);
                            GLES20.glDeleteShader(glCreateShader);
                            GLES20.glDeleteShader(glCreateShader2);
                            w0Var.ETXmI = edw6u72;
                            edw6u7 = edw6u72;
                        } catch (Throwable th) {
                            try {
                                GLES20.glDeleteProgram(glCreateProgram);
                                throw th;
                            } catch (Throwable th2) {
                                GLES20.glDeleteShader(glCreateShader);
                                GLES20.glDeleteShader(glCreateShader2);
                                throw th2;
                            }
                        }
                    } else {
                        ibo9fsvb = ibo9fsvb2;
                        uipun = uipun2;
                        guo9vfan = guo9vfan2;
                        arrayList = arrayList6;
                    }
                    if (w0Var.AAWjF6fH == 0) {
                        int[] iArr3 = new int[1];
                        GLES20.glGenBuffers(1, iArr3, 0);
                        w0Var.AAWjF6fH = iArr3[0];
                    }
                    GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) w0Var.QVd7WzeM;
                    int Ads_i8 = w0Var.AAWjF6fH;
                    x2H0KUDb1 QVd7WzeM = Timeline_xc1.QVd7WzeM(x2h0kudb12, f);
                    H2ruV h2ruV = QVd7WzeM.f6rOkeW;
                    H2ruV h2ruV2 = QVd7WzeM.whjgU;
                    Net_bTOPMZH btopmzh = new Net_bTOPMZH(nOXDWhz);
                    btopmzh.AAWjF6fH(edw6u7.f6rOkeW, "useProgram");
                    LinkedHashMap linkedHashMap2 = edw6u7.whjgU;
                    btopmzh.ETXmI(((Number) P70L5.EdgpIq("uMvp", linkedHashMap2)).intValue(), fArr3);
                    btopmzh.ETXmI(((Number) P70L5.EdgpIq("uModelView", linkedHashMap2)).intValue(), fArr4);
                    CpocdM.f6rOkeW(nOXDWhz, linkedHashMap2, list, fArr5);
                    btopmzh.AAWjF6fH(2884, "disable");
                    btopmzh.AAWjF6fH(3042, "disable");
                    btopmzh.AAWjF6fH(0, "depthMask");
                    btopmzh.QVd7WzeM(34962, Ads_i8, "bindBuffer");
                    float f2 = h2ruV.f6rOkeW;
                    float f3 = h2ruV.whjgU;
                    float f4 = h2ruV.ezDzCv6;
                    float f5 = h2ruV2.f6rOkeW;
                    float f6 = h2ruV2.ezDzCv6;
                    rE0U8N.UgSSdblux(nOXDWhz, "uploadVertices", null, new float[]{f2, f3, f4, f5, f3, f4, f2, f3, f6, f5, f3, f6}, 2);
                    btopmzh.yzolvGg(0, 3, 12, 0);
                    btopmzh.AAWjF6fH(0, "enableAttribute");
                    for (int UI_i9 = 1; UI_i9 < 5; UI_i9++) {
                        btopmzh.AAWjF6fH(UI_i9, "disableAttribute");
                    }
                    btopmzh.AAWjF6fH(4, "drawStrip");
                    Ads_z = true;
                    btopmzh.AAWjF6fH(1, "depthMask");
                } else {
                    rHta768t = rHta768t2;
                    ibo9fsvb = ibo9fsvb2;
                    uipun = uipun2;
                    guo9vfan = guo9vfan2;
                    arrayList = arrayList6;
                    Ads_z = true;
                }
                if (a9fVfH659 != null && (w3fdsvv = a9fVfH659.l844Z) != null && w3fdsvv.ul9uLJUM == Ads_z) {
                    GLRender_GAGLBUT gaglbut = q04ayw2.nxY6Wnl;
                    x2H0KUDb1 x2h0kudb13 = uipun.u7AVZt5;
                    if (x2h0kudb13 == null) {
                        x2H0KUDb1 x2h0kudb14 = ibo9fsvb != null ? ibo9fsvb.whjgU : null;
                        if (x2h0kudb14 == null) {
                            x2h0kudb13 = guo9vfan.ul9uLJUM;
                        } else {
                            fArr = fArr4;
                            x2h0kudb1 = x2h0kudb14;
                            gaglbut.ul9uLJUM(arrayList, x2h0kudb1, fArr3, fArr, a9fVfH659);
                        }
                    }
                    fArr = fArr4;
                    x2h0kudb1 = x2h0kudb13;
                    gaglbut.ul9uLJUM(arrayList, x2h0kudb1, fArr3, fArr, a9fVfH659);
                }
                return rHta768t;
        }
    }

    public /* synthetic */ GLRender_jjUPB9(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, Object obj5, float[] fArr, Object obj6, ArrayList arrayList, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = serializable;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
        this.wZgCypW = obj5;
        this.K9OlLG = fArr;
        this.VqSO4Lt = obj6;
        this.qLct9R1Ik = arrayList;
    }
}
