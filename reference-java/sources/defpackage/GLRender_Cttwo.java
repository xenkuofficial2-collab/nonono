package defpackage;

import android.opengl.GLES20;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class GLRender_Cttwo implements a3nCR {
    public final Object AAWjF6fH;
    public int ADIKda;
    public final Object ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public Object O6GpiiET;
    public final Object QVd7WzeM;
    public Object VqSO4Lt;
    public Object qLct9R1Ik;
    public Object rGxYDgGQl;
    public Object rj2oTU;
    public Object wZgCypW;
    public Object yzolvGg;

    public GLRender_Cttwo(GLRender_eiF65DCY eif65dcy, tw5kSC8X tw5ksc8x, PoseTrack_YaAnWTbN yaAnWTbN, TgrhhHzO4 tgrhhHzO4, GLRender_c5QDGXyih c5qdgxyih) {
        this.AAWjF6fH = eif65dcy;
        this.QVd7WzeM = yaAnWTbN;
        this.ETXmI = tgrhhHzO4;
        this.yzolvGg = c5qdgxyih;
        this.LyrUgTu = eif65dcy.f6rOkeW;
        this.wZgCypW = new HashMap();
        this.K9OlLG = new HashSet();
        this.VqSO4Lt = new qaX8s2();
        qaX8s2[] qax8s2Arr = new qaX8s2[4];
        for (int i = 0; i < 4; i++) {
            qax8s2Arr[i] = new qaX8s2();
        }
        this.rj2oTU = qax8s2Arr;
        qaX8s2[] qax8s2Arr2 = new qaX8s2[2];
        for (int i2 = 0; i2 < 2; i2++) {
            qax8s2Arr2[i2] = new qaX8s2();
        }
        this.rGxYDgGQl = qax8s2Arr2;
        this.qLct9R1Ik = new qaX8s2();
    }

    public static final boolean qLct9R1Ik(GLRender_Cttwo cttwo, int i, int i2, int i3, NAQmzX nAQmzX, BC2Y2x bC2Y2x, int i4, int i5, GLRender_s9InD5 s9ind5, int i6, int i7) {
        int Ads_i8 = s9ind5.whjgU;
        GLRender_iAknp iaknp = (GLRender_iAknp) cttwo.LyrUgTu;
        GLRender_iAknp.wZgCypW(iaknp, i7);
        iaknp.getClass();
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            cttwo.l844Z(lwH0w.AAWjF6fH("fbo:", i, "x", i2), lwH0w.yzolvGg("depth Ads_of field target ", "x", i, " incomplete; layer drawn sharp", i2));
            return false;
        }
        iaknp.getClass();
        GLES20.glViewport(0, 0, i, i2);
        int UI_i9 = s9ind5.f6rOkeW;
        iaknp.getClass();
        GLES20.glUseProgram(UI_i9);
        cttwo.LjzdkTaiR(s9ind5, "uTexture", 0, i6);
        cttwo.LjzdkTaiR(s9ind5, "uCoc", 1, i3);
        iaknp.getClass();
        GLES20.glUniform2f(s9ind5.f6rOkeW("uCocSize"), i, i2);
        int f6rOkeW = s9ind5.f6rOkeW("uMaxR");
        float f = nAQmzX.UgSSdblux;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW, f);
        cttwo.AAWjF6fH(s9ind5, bC2Y2x, i4, i5);
        if (Ads_i8 < 0) {
            cttwo.l844Z("apos", "depth Ads_of field program has Ads_no aPos");
            return false;
        }
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(Ads_i8);
        GLRender_iAknp.whjgU(iaknp, Ads_i8, yd76zTXPk.f6rOkeW);
        iaknp.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(Ads_i8);
        for (int i10 = 4; -1 < i10; i10--) {
            iaknp.f6rOkeW(i10);
            iaknp.getClass();
            GLES20.glBindTexture(3553, 0);
        }
        return true;
    }

    public static int wZgCypW(int i) {
        return (i + 3) / 4;
    }

    public void AAWjF6fH(GLRender_s9InD5 s9ind5, BC2Y2x bC2Y2x, int i, int i2) {
        GLRender_iAknp iaknp = (GLRender_iAknp) this.LyrUgTu;
        int f6rOkeW = s9ind5.f6rOkeW("uIrisSides");
        float f = bC2Y2x.whjgU;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW, f);
        int f6rOkeW2 = s9ind5.f6rOkeW("uIrisRotation");
        float f2 = bC2Y2x.ezDzCv6;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW2, f2);
        int f6rOkeW3 = s9ind5.f6rOkeW("uBoost");
        float f3 = bC2Y2x.ul9uLJUM;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW3, f3);
        int f6rOkeW4 = s9ind5.f6rOkeW("uThreshold");
        float f4 = bC2Y2x.l844Z;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW4, f4);
        iaknp.getClass();
        GLES20.glUniform2f(s9ind5.f6rOkeW("uTargetSize"), i, i2);
        int f6rOkeW5 = s9ind5.f6rOkeW("uHeadroom");
        float floatValue = ((Number) ((GLRender_c5QDGXyih) this.yzolvGg).f6rOkeW()).floatValue();
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW5, floatValue);
    }

    public void ADIKda(Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        float[] fArr;
        Gd97N gd97N = (Gd97N) this.QVd7WzeM;
        qBgseOMd qbgseomd = (qBgseOMd) this.AAWjF6fH;
        boolean Ads_z = ((gUgBW1mY) this.O6GpiiET) != jltb8.ezDzCv6;
        if (((Dr4CJZP) this.wZgCypW) == null) {
            this.wZgCypW = dr4CJZP.ezDzCv6();
            this.K9OlLG = dr4CJZP3.ezDzCv6();
            int i = qbgseomd.whjgU;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = qbgseomd.ezDzCv6(i2) / 1000.0f;
            }
            this.LyrUgTu = fArr2;
            int i3 = qbgseomd.whjgU;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.yzolvGg = iArr;
        }
        if (Ads_z) {
            if (((gUgBW1mY) this.O6GpiiET) != jltb8.ezDzCv6 && EffectDef_kpF3wsvz.efpUr((Dr4CJZP) this.VqSO4Lt, dr4CJZP) && EffectDef_kpF3wsvz.efpUr((Dr4CJZP) this.qLct9R1Ik, dr4CJZP2)) {
                return;
            }
            this.VqSO4Lt = dr4CJZP;
            this.qLct9R1Ik = dr4CJZP2;
            int whjgU = dr4CJZP.whjgU() + (dr4CJZP.whjgU() % 2);
            this.rj2oTU = new float[whjgU];
            this.rGxYDgGQl = new float[whjgU];
            int i5 = qbgseomd.whjgU;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int ezDzCv6 = qbgseomd.ezDzCv6(i6);
                mhhsCNCpe mhhscncpe = (mhhsCNCpe) gd97N.whjgU(ezDzCv6);
                if (ezDzCv6 == 0 && mhhscncpe == null) {
                    fArr = new float[whjgU];
                    for (int i7 = 0; i7 < whjgU; i7++) {
                        fArr[i7] = dr4CJZP.f6rOkeW(i7);
                    }
                } else if (ezDzCv6 == this.ADIKda && mhhscncpe == null) {
                    fArr = new float[whjgU];
                    for (int Ads_i8 = 0; Ads_i8 < whjgU; Ads_i8++) {
                        fArr[Ads_i8] = dr4CJZP2.f6rOkeW(Ads_i8);
                    }
                } else {
                    mhhscncpe.getClass();
                    Dr4CJZP dr4CJZP4 = mhhscncpe.f6rOkeW;
                    float[] fArr4 = new float[whjgU];
                    for (int UI_i9 = 0; UI_i9 < whjgU; UI_i9++) {
                        fArr4[UI_i9] = dr4CJZP4.f6rOkeW(UI_i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.O6GpiiET = new gUgBW1mY((int[]) this.yzolvGg, (float[]) this.LyrUgTu, fArr3);
        }
    }

    public void ETXmI(GLRender_s9InD5 s9ind5, WDlSSn wDlSSn) {
        GLRender_iAknp iaknp = (GLRender_iAknp) this.LyrUgTu;
        int f6rOkeW = s9ind5.f6rOkeW("uPlane");
        float[] fArr = wDlSSn.f6rOkeW;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        iaknp.getClass();
        GLES20.glUniform3f(f6rOkeW, f, f2, f3);
        int f6rOkeW2 = s9ind5.f6rOkeW("uFocus");
        float f4 = wDlSSn.whjgU;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW2, f4);
        int f6rOkeW3 = s9ind5.f6rOkeW("uK");
        float f5 = wDlSSn.ezDzCv6;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW3, f5);
        int f6rOkeW4 = s9ind5.f6rOkeW("uMaxR");
        float f6 = wDlSSn.ul9uLJUM;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW4, f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v5, types: [GLRender_iAknp, java.lang.Object] */
    public int K9OlLG(int i, int i2, int i3, int i4, NAQmzX nAQmzX, BC2Y2x bC2Y2x, int i5) {
        ?? r2;
        Float f;
        int i6;
        int i7;
        ?? r22;
        Float f2;
        String str;
        int Ads_i8;
        ?? r14;
        qaX8s2 qax8s2 = (qaX8s2) this.qLct9R1Ik;
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        String str2 = "uTexelSize";
        qaX8s2[] qax8s2Arr = (qaX8s2[]) this.rGxYDgGQl;
        qaX8s2[] qax8s2Arr2 = (qaX8s2[]) this.rj2oTU;
        Float valueOf2 = Float.valueOf(1.0f);
        ?? r10 = (GLRender_iAknp) this.LyrUgTu;
        this.O6GpiiET = null;
        if (i3 <= 0 || i4 <= 0 || i == 0 || i2 == 0) {
            l844Z("input", "depth Ads_of field: scene picture has Ads_no depth");
            return 0;
        }
        if (!ul9uLJUM()) {
            l844Z("fbo", "depth Ads_of field: Ads_no framebuffer");
            return 0;
        }
        r10.getClass();
        GLES20.glDisable(3042);
        r10.getClass();
        GLES20.glDisable(3089);
        r10.getClass();
        GLES20.glDisable(2929);
        r10.getClass();
        GLES20.glDisable(2884);
        r10.getClass();
        GLES20.glBindBuffer(34962, 0);
        try {
            int wZgCypW = wZgCypW(i3);
            int wZgCypW2 = wZgCypW(i4);
            GLRender_s9InD5 LyrUgTu = LyrUgTu("cocDepth", hcXHY.l844Z);
            GLRender_s9InD5 LyrUgTu2 = LyrUgTu("dilate", hcXHY.UgSSdblux);
            GLRender_s9InD5 LyrUgTu3 = LyrUgTu("gatherDepth", hcXHY.pCMOplmOO);
            GLRender_s9InD5 LyrUgTu4 = LyrUgTu("fillDepth", hcXHY.ADIKda);
            GLRender_s9InD5 LyrUgTu5 = LyrUgTu("gatherNear", hcXHY.AAWjF6fH);
            GLRender_s9InD5 LyrUgTu6 = LyrUgTu("fillNear", hcXHY.QVd7WzeM);
            GLRender_s9InD5 LyrUgTu7 = LyrUgTu("compositeDepth", hcXHY.ETXmI);
            try {
                if (LyrUgTu != null) {
                    int UI_i9 = LyrUgTu.whjgU;
                    if (LyrUgTu2 != null) {
                        int i10 = LyrUgTu2.whjgU;
                        if (LyrUgTu3 != null && LyrUgTu4 != null && LyrUgTu5 != null && LyrUgTu6 != null && LyrUgTu7 != null) {
                            int i11 = i10;
                            try {
                                int i12 = LyrUgTu7.whjgU;
                                r10.f6rOkeW(0);
                                r10.getClass();
                                GLES20.glBindTexture(3553, i2);
                                GLRender_s9InD5 s9ind5 = LyrUgTu2;
                                GLES20.glTexParameteri(3553, 10241, 9728);
                                GLES20.glTexParameteri(3553, 10240, 9728);
                                GLRender_iAknp.ul9uLJUM(r10, this.ADIKda);
                                if (ezDzCv6(qax8s2Arr[0], wZgCypW, wZgCypW2, false) && ezDzCv6(qax8s2Arr[1], wZgCypW, wZgCypW2, false)) {
                                    int i13 = 3;
                                    Iterable yll1s = new yLL1s(1, 3, 1);
                                    if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
                                        Iterator it = yll1s.iterator();
                                        while (((vga4y9f) it).QVd7WzeM) {
                                            int i14 = i13;
                                            if (ezDzCv6(qax8s2Arr2[((vga4y9f) it).nextInt()], wZgCypW, wZgCypW2, true)) {
                                                i13 = i14;
                                            }
                                        }
                                    }
                                    int i15 = i13;
                                    GLRender_iAknp.wZgCypW(r10, qax8s2Arr[0].f6rOkeW);
                                    r10.getClass();
                                    String str3 = "fbo:";
                                    Float f3 = valueOf2;
                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                        l844Z("fbo:" + wZgCypW + "x" + wZgCypW2, "depth Ads_of field target " + wZgCypW + "x" + wZgCypW2 + " incomplete; layer drawn sharp");
                                    } else {
                                        r10.getClass();
                                        GLES20.glViewport(0, 0, wZgCypW, wZgCypW2);
                                        int i16 = LyrUgTu.f6rOkeW;
                                        r10.getClass();
                                        GLES20.glUseProgram(i16);
                                        LjzdkTaiR(LyrUgTu, "uDepth", 0, i2);
                                        int f6rOkeW = LyrUgTu.f6rOkeW("uTexelSize");
                                        float f4 = wZgCypW;
                                        float f5 = 1.0f / f4;
                                        float f6 = 1.0f / wZgCypW2;
                                        r10.getClass();
                                        GLES20.glUniform2f(f6rOkeW, f5, f6);
                                        f6rOkeW(LyrUgTu, nAQmzX);
                                        if (UI_i9 >= 0) {
                                            r10.getClass();
                                            GLES20.glEnableVertexAttribArray(UI_i9);
                                            GLRender_iAknp.whjgU(r10, UI_i9, yd76zTXPk.f6rOkeW);
                                            r10.getClass();
                                            String str4 = "apos";
                                            GLES20.glDrawArrays(5, 0, 4);
                                            r10.getClass();
                                            GLES20.glDisableVertexAttribArray(UI_i9);
                                            for (int i17 = 4; -1 < i17; i17--) {
                                                r10.f6rOkeW(i17);
                                                r10.getClass();
                                                GLES20.glBindTexture(3553, 0);
                                            }
                                            float UI_f7 = nAQmzX.UgSSdblux / (i3 / f4);
                                            String str5 = "depth Ads_of field program has Ads_no aPos";
                                            Iterator it2 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(f3, valueOf), new DataModel_yluye(valueOf, f3)).iterator();
                                            int i18 = 0;
                                            String str6 = str2;
                                            ?? r102 = r10;
                                            while (it2.hasNext()) {
                                                try {
                                                    int i19 = i18 + 1;
                                                    try {
                                                        Iterator it3 = it2;
                                                        DataModel_yluye yluyeVar = (DataModel_yluye) it2.next();
                                                        int i20 = qax8s2Arr[i18 % 2].f6rOkeW;
                                                        GLRender_iAknp.wZgCypW(r102, qax8s2Arr[i19 % 2].f6rOkeW);
                                                        r102.getClass();
                                                        f3 = r102;
                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                            l844Z(str3 + wZgCypW + "x" + wZgCypW2, "depth Ads_of field target " + wZgCypW + "x" + wZgCypW2 + " incomplete; layer drawn sharp");
                                                        } else {
                                                            try {
                                                                f3.getClass();
                                                                GLES20.glViewport(0, 0, wZgCypW, wZgCypW2);
                                                                GLRender_s9InD5 s9ind52 = s9ind5;
                                                                int DataModel_i21 = s9ind52.f6rOkeW;
                                                                f3.getClass();
                                                                GLES20.glUseProgram(DataModel_i21);
                                                                LjzdkTaiR(s9ind52, "uTexture", 0, i20);
                                                                int f6rOkeW2 = s9ind52.f6rOkeW(str6);
                                                                f3.getClass();
                                                                GLES20.glUniform2f(f6rOkeW2, f5, f6);
                                                                int f6rOkeW3 = s9ind52.f6rOkeW("uDir");
                                                                float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
                                                                float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                                                                f3.getClass();
                                                                GLES20.glUniform2f(f6rOkeW3, floatValue, floatValue2);
                                                                int f6rOkeW4 = s9ind52.f6rOkeW("uReach");
                                                                f3.getClass();
                                                                GLES20.glUniform1f(f6rOkeW4, UI_f7);
                                                                if (i11 < 0) {
                                                                    l844Z(str4, str5);
                                                                } else {
                                                                    String str7 = str5;
                                                                    String str8 = str4;
                                                                    f3.getClass();
                                                                    GLES20.glEnableVertexAttribArray(i11);
                                                                    int i22 = i11;
                                                                    String str9 = str3;
                                                                    r14 = f3;
                                                                    try {
                                                                        GLRender_iAknp.whjgU(r14, i22, yd76zTXPk.f6rOkeW);
                                                                        r14.getClass();
                                                                        String str10 = str6;
                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                        r14.getClass();
                                                                        GLES20.glDisableVertexAttribArray(i22);
                                                                        for (int i23 = 4; -1 < i23; i23--) {
                                                                            r14.f6rOkeW(i23);
                                                                            r14.getClass();
                                                                            GLES20.glBindTexture(3553, 0);
                                                                        }
                                                                        str4 = str8;
                                                                        str3 = str9;
                                                                        i11 = i22;
                                                                        str6 = str10;
                                                                        it2 = it3;
                                                                        i18 = i19;
                                                                        s9ind5 = s9ind52;
                                                                        str5 = str7;
                                                                        r102 = r14;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        r2 = r14;
                                                                        r2.f6rOkeW(0);
                                                                        r2.getClass();
                                                                        GLES20.glEnable(3042);
                                                                        r2.getClass();
                                                                        GLES20.glBlendFunc(1, 771);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                r14 = f3;
                                                            }
                                                        }
                                                        f = f3;
                                                        break;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        r14 = r102;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    r2 = f3;
                                                }
                                            }
                                            String str11 = str3;
                                            Float f8 = r102;
                                            String str12 = str5;
                                            String str13 = str4;
                                            int i24 = qax8s2Arr[0].f6rOkeW;
                                            if (!yzolvGg(i, i3, i4, bC2Y2x)) {
                                                i7 = 0;
                                                i6 = 0;
                                                r22 = f8;
                                                r22.f6rOkeW(i6);
                                                r22.getClass();
                                                GLES20.glEnable(3042);
                                                r22.getClass();
                                                GLES20.glBlendFunc(1, 771);
                                                return i7;
                                            }
                                            try {
                                                if (qLct9R1Ik(this, wZgCypW, wZgCypW2, i24, nAQmzX, bC2Y2x, i3, i4, LyrUgTu3, qax8s2Arr2[0].f6rOkeW, qax8s2Arr2[1].f6rOkeW) && qLct9R1Ik(this, wZgCypW, wZgCypW2, i24, nAQmzX, bC2Y2x, i3, i4, LyrUgTu4, qax8s2Arr2[1].f6rOkeW, qax8s2Arr2[2].f6rOkeW) && qLct9R1Ik(this, wZgCypW, wZgCypW2, i24, nAQmzX, bC2Y2x, i3, i4, LyrUgTu5, qax8s2Arr2[0].f6rOkeW, qax8s2Arr2[1].f6rOkeW) && qLct9R1Ik(this, wZgCypW, wZgCypW2, i24, nAQmzX, bC2Y2x, i3, i4, LyrUgTu6, qax8s2Arr2[1].f6rOkeW, qax8s2Arr2[i15].f6rOkeW)) {
                                                    if (i5 != 0) {
                                                        Ads_i8 = i5;
                                                        str = "x";
                                                    } else if (ezDzCv6(qax8s2, i3, i4, false)) {
                                                        str = "x";
                                                        Ads_i8 = qax8s2.f6rOkeW;
                                                    } else {
                                                        l844Z("alloc:out", "depth Ads_of field: Ads_no " + i3 + "x" + i4 + " output");
                                                    }
                                                    ?? r23 = f8;
                                                    GLRender_iAknp.wZgCypW(r23, Ads_i8);
                                                    r23.getClass();
                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                        l844Z(str11 + i3 + str + i4, "depth Ads_of field target " + i3 + str + i4 + " incomplete; layer drawn sharp");
                                                        f = r23;
                                                    } else {
                                                        r23.getClass();
                                                        GLES20.glViewport(0, 0, i3, i4);
                                                        int i25 = LyrUgTu7.f6rOkeW;
                                                        r23.getClass();
                                                        GLES20.glUseProgram(i25);
                                                        LjzdkTaiR(LyrUgTu7, "uTexture", 0, qax8s2Arr2[2].f6rOkeW);
                                                        LjzdkTaiR(LyrUgTu7, "uInput", 1, i);
                                                        LjzdkTaiR(LyrUgTu7, "uDepth", 2, i2);
                                                        LjzdkTaiR(LyrUgTu7, "uCoc", i15, i24);
                                                        LjzdkTaiR(LyrUgTu7, "uNear", 4, qax8s2Arr2[i15].f6rOkeW);
                                                        int f6rOkeW5 = LyrUgTu7.f6rOkeW("uSrcTexelSize");
                                                        r23.getClass();
                                                        GLES20.glUniform2f(f6rOkeW5, f5, f6);
                                                        int f6rOkeW6 = LyrUgTu7.f6rOkeW("uLargeOn");
                                                        r23.getClass();
                                                        GLES20.glUniform1f(f6rOkeW6, 1.0f);
                                                        f6rOkeW(LyrUgTu7, nAQmzX);
                                                        AAWjF6fH(LyrUgTu7, bC2Y2x, i3, i4);
                                                        if (i12 >= 0) {
                                                            r23.getClass();
                                                            GLES20.glEnableVertexAttribArray(i12);
                                                            GLRender_iAknp.whjgU(r23, i12, yd76zTXPk.f6rOkeW);
                                                            r23.getClass();
                                                            GLES20.glDrawArrays(5, 0, 4);
                                                            r23.getClass();
                                                            GLES20.glDisableVertexAttribArray(i12);
                                                            for (int i26 = 4; -1 < i26; i26--) {
                                                                r23.f6rOkeW(i26);
                                                                r23.getClass();
                                                                GLES20.glBindTexture(3553, 0);
                                                            }
                                                            i7 = Ads_i8;
                                                            f2 = r23;
                                                            i6 = 0;
                                                            r22 = f2;
                                                            r22.f6rOkeW(i6);
                                                            r22.getClass();
                                                            GLES20.glEnable(3042);
                                                            r22.getClass();
                                                            GLES20.glBlendFunc(1, 771);
                                                            return i7;
                                                        }
                                                        l844Z(str13, str12);
                                                        f = r23;
                                                    }
                                                    i7 = 0;
                                                    f2 = f;
                                                    i6 = 0;
                                                    r22 = f2;
                                                    r22.f6rOkeW(i6);
                                                    r22.getClass();
                                                    GLES20.glEnable(3042);
                                                    r22.getClass();
                                                    GLES20.glBlendFunc(1, 771);
                                                    return i7;
                                                }
                                                f = f8;
                                                i7 = 0;
                                                f2 = f;
                                                i6 = 0;
                                                r22 = f2;
                                                r22.f6rOkeW(i6);
                                                r22.getClass();
                                                GLES20.glEnable(3042);
                                                r22.getClass();
                                                GLES20.glBlendFunc(1, 771);
                                                return i7;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                r2 = f8;
                                                r2.f6rOkeW(0);
                                                r2.getClass();
                                                GLES20.glEnable(3042);
                                                r2.getClass();
                                                GLES20.glBlendFunc(1, 771);
                                                throw th;
                                            }
                                        }
                                        l844Z("apos", "depth Ads_of field program has Ads_no aPos");
                                    }
                                    f = r10;
                                    i7 = 0;
                                    f2 = f;
                                    i6 = 0;
                                    r22 = f2;
                                    r22.f6rOkeW(i6);
                                    r22.getClass();
                                    GLES20.glEnable(3042);
                                    r22.getClass();
                                    GLES20.glBlendFunc(1, 771);
                                    return i7;
                                }
                                f = r10;
                                l844Z("alloc:qd", "depth Ads_of field: Ads_no quarter targets");
                                i7 = 0;
                                f2 = f;
                                i6 = 0;
                                r22 = f2;
                                r22.f6rOkeW(i6);
                                r22.getClass();
                                GLES20.glEnable(3042);
                                r22.getClass();
                                GLES20.glBlendFunc(1, 771);
                                return i7;
                            } catch (Throwable th6) {
                                th = th6;
                                r2 = r10;
                                r2.f6rOkeW(0);
                                r2.getClass();
                                GLES20.glEnable(3042);
                                r2.getClass();
                                GLES20.glBlendFunc(1, 771);
                                throw th;
                            }
                        }
                    }
                }
                f = r10;
                l844Z("link:depth", "depth Ads_of field (scene) does not link on this GPU");
                i7 = 0;
                f2 = f;
                i6 = 0;
                r22 = f2;
                r22.f6rOkeW(i6);
                r22.getClass();
                GLES20.glEnable(3042);
                r22.getClass();
                GLES20.glBlendFunc(1, 771);
                return i7;
            } catch (Throwable th7) {
                th = th7;
                r2 = str2;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public void LjzdkTaiR(GLRender_s9InD5 s9ind5, String str, int i, int i2) {
        GLRender_iAknp iaknp = (GLRender_iAknp) this.LyrUgTu;
        iaknp.f6rOkeW(i);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i2);
        int f6rOkeW = s9ind5.f6rOkeW(str);
        iaknp.getClass();
        GLES20.glUniform1i(f6rOkeW, i);
    }

    public GLRender_s9InD5 LyrUgTu(String str, String str2) {
        GLRender_s9InD5 s9ind5;
        HashMap hashMap = (HashMap) this.wZgCypW;
        if (hashMap.containsKey(str)) {
            return (GLRender_s9InD5) hashMap.get(str);
        }
        try {
            GLRender_eiF65DCY eif65dcy = (GLRender_eiF65DCY) this.AAWjF6fH;
            String str3 = hcXHY.f6rOkeW;
            s9ind5 = new GLRender_s9InD5(this, eif65dcy.whjgU("attribute vec2 aPos;\nvarying vec2 vTex;\nvoid main() {\n    vTex = aPos;\n    gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n}", str2));
        } catch (RuntimeException e) {
            String concat = "link:".concat(str);
            e.getMessage();
            ((HashSet) this.K9OlLG).add(concat);
            s9ind5 = null;
        }
        hashMap.put(str, s9ind5);
        return s9ind5;
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP O6GpiiET(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        Dr4CJZP dr4CJZP4;
        Dr4CJZP dr4CJZP5;
        RPUIAl[][] rPUIAlArr;
        Dr4CJZP dr4CJZP6 = dr4CJZP;
        Dr4CJZP dr4CJZP7 = dr4CJZP2;
        qBgseOMd qbgseomd = (qBgseOMd) this.AAWjF6fH;
        long j2 = j / 1000000;
        int[] iArr = jltb8.f6rOkeW;
        int i = this.ADIKda;
        long j3 = i;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i2 = (int) j3;
        Gd97N gd97N = (Gd97N) this.QVd7WzeM;
        mhhsCNCpe mhhscncpe = (mhhsCNCpe) gd97N.whjgU(i2);
        if (mhhscncpe != null) {
            return mhhscncpe.f6rOkeW;
        }
        if (i2 >= i) {
            return dr4CJZP7;
        }
        if (i2 <= 0) {
            return dr4CJZP6;
        }
        ADIKda(dr4CJZP6, dr4CJZP7, dr4CJZP3);
        Dr4CJZP dr4CJZP8 = (Dr4CJZP) this.wZgCypW;
        dr4CJZP8.getClass();
        int i3 = 0;
        if (((gUgBW1mY) this.O6GpiiET) != jltb8.ezDzCv6) {
            float pCMOplmOO = pCMOplmOO(UgSSdblux(i2), i2, false);
            float[] fArr = (float[]) this.rj2oTU;
            RPUIAl[][] rPUIAlArr2 = (RPUIAl[][]) ((gUgBW1mY) this.O6GpiiET).AAWjF6fH;
            int length = rPUIAlArr2.length - 1;
            float f = rPUIAlArr2[0][0].f6rOkeW;
            float f2 = rPUIAlArr2[length][0].whjgU;
            int length2 = fArr.length;
            if (pCMOplmOO < f || pCMOplmOO > f2) {
                if (pCMOplmOO > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = pCMOplmOO - f;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2 - 1) {
                    RPUIAl rPUIAl = rPUIAlArr2[length][i5];
                    boolean Ads_z = rPUIAl.K9OlLG;
                    float f4 = rPUIAl.qLct9R1Ik;
                    float f5 = rPUIAl.VqSO4Lt;
                    if (Ads_z) {
                        float f6 = rPUIAl.f6rOkeW;
                        float UI_f7 = rPUIAl.QVd7WzeM;
                        float f8 = rPUIAl.ezDzCv6;
                        rPUIAlArr = rPUIAlArr2;
                        fArr[i4] = (f5 * f3) + v9PYFr2V.whjgU(rPUIAl.l844Z, f8, (f - f6) * UI_f7, f8);
                        float Ads_f9 = (f - f6) * UI_f7;
                        float f10 = rPUIAl.ul9uLJUM;
                        fArr[i4 + 1] = (f4 * f3) + v9PYFr2V.whjgU(rPUIAl.UgSSdblux, f10, Ads_f9, f10);
                    } else {
                        rPUIAlArr = rPUIAlArr2;
                        rPUIAl.ezDzCv6(f);
                        fArr[i4] = (rPUIAl.f6rOkeW() * f3) + (rPUIAl.LyrUgTu * rPUIAl.pCMOplmOO) + f5;
                        fArr[i4 + 1] = (rPUIAl.whjgU() * f3) + (rPUIAl.wZgCypW * rPUIAl.ADIKda) + f4;
                    }
                    i4 += 2;
                    i5++;
                    rPUIAlArr2 = rPUIAlArr;
                }
            } else {
                int length3 = rPUIAlArr2.length;
                int i6 = 0;
                boolean z2 = false;
                while (i6 < length3) {
                    int i7 = i3;
                    int Ads_i8 = i7;
                    while (i7 < length2 - 1) {
                        RPUIAl rPUIAl2 = rPUIAlArr2[i6][Ads_i8];
                        if (pCMOplmOO <= rPUIAl2.whjgU) {
                            if (rPUIAl2.K9OlLG) {
                                float f11 = rPUIAl2.f6rOkeW;
                                float f12 = rPUIAl2.QVd7WzeM;
                                float f13 = rPUIAl2.ezDzCv6;
                                fArr[i7] = v9PYFr2V.whjgU(rPUIAl2.l844Z, f13, (pCMOplmOO - f11) * f12, f13);
                                float f14 = rPUIAl2.ul9uLJUM;
                                fArr[i7 + 1] = v9PYFr2V.whjgU(rPUIAl2.UgSSdblux, f14, (pCMOplmOO - f11) * f12, f14);
                            } else {
                                rPUIAl2.ezDzCv6(pCMOplmOO);
                                fArr[i7] = (rPUIAl2.LyrUgTu * rPUIAl2.pCMOplmOO) + rPUIAl2.VqSO4Lt;
                                fArr[i7 + 1] = (rPUIAl2.wZgCypW * rPUIAl2.ADIKda) + rPUIAl2.qLct9R1Ik;
                            }
                            z2 = true;
                        }
                        i7 += 2;
                        Ads_i8++;
                    }
                    if (z2) {
                        break;
                    }
                    i6++;
                    i3 = 0;
                }
            }
            int length4 = fArr.length;
            for (int UI_i9 = 0; UI_i9 < length4; UI_i9++) {
                dr4CJZP8.l844Z(fArr[UI_i9], UI_i9);
            }
        } else {
            int UgSSdblux = UgSSdblux(i2);
            float pCMOplmOO2 = pCMOplmOO(UgSSdblux, i2, true);
            mhhsCNCpe mhhscncpe2 = (mhhsCNCpe) gd97N.whjgU(qbgseomd.ezDzCv6(UgSSdblux));
            if (mhhscncpe2 != null && (dr4CJZP5 = mhhscncpe2.f6rOkeW) != null) {
                dr4CJZP6 = dr4CJZP5;
            }
            mhhsCNCpe mhhscncpe3 = (mhhsCNCpe) gd97N.whjgU(qbgseomd.ezDzCv6(UgSSdblux + 1));
            if (mhhscncpe3 != null && (dr4CJZP4 = mhhscncpe3.f6rOkeW) != null) {
                dr4CJZP7 = dr4CJZP4;
            }
            int whjgU = dr4CJZP8.whjgU();
            for (int i10 = 0; i10 < whjgU; i10++) {
                dr4CJZP8.l844Z((dr4CJZP7.f6rOkeW(i10) * pCMOplmOO2) + ((1.0f - pCMOplmOO2) * dr4CJZP6.f6rOkeW(i10)), i10);
            }
        }
        return dr4CJZP8;
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP QVd7WzeM(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        long j2 = j / 1000000;
        int[] iArr = jltb8.f6rOkeW;
        long j3 = this.ADIKda;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return dr4CJZP3;
        }
        ADIKda(dr4CJZP, dr4CJZP2, dr4CJZP3);
        Dr4CJZP dr4CJZP4 = (Dr4CJZP) this.K9OlLG;
        dr4CJZP4.getClass();
        int i = 0;
        if (((gUgBW1mY) this.O6GpiiET) != jltb8.ezDzCv6) {
            int i2 = (int) j4;
            float pCMOplmOO = pCMOplmOO(UgSSdblux(i2), i2, false);
            float[] fArr = (float[]) this.rGxYDgGQl;
            RPUIAl[][] rPUIAlArr = (RPUIAl[][]) ((gUgBW1mY) this.O6GpiiET).AAWjF6fH;
            float f = rPUIAlArr[0][0].f6rOkeW;
            float f2 = rPUIAlArr[rPUIAlArr.length - 1][0].whjgU;
            if (pCMOplmOO < f) {
                pCMOplmOO = f;
            }
            if (pCMOplmOO <= f2) {
                f2 = pCMOplmOO;
            }
            int length = fArr.length;
            boolean Ads_z = false;
            for (RPUIAl[] rPUIAlArr2 : rPUIAlArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    RPUIAl rPUIAl = rPUIAlArr2[i4];
                    if (f2 <= rPUIAl.whjgU) {
                        if (rPUIAl.K9OlLG) {
                            fArr[i3] = rPUIAl.VqSO4Lt;
                            fArr[i3 + 1] = rPUIAl.qLct9R1Ik;
                        } else {
                            rPUIAl.ezDzCv6(f2);
                            fArr[i3] = rPUIAl.f6rOkeW();
                            fArr[i3 + 1] = rPUIAl.whjgU();
                        }
                        Ads_z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (Ads_z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                dr4CJZP4.l844Z(fArr[i], i);
                i++;
            }
        } else {
            Dr4CJZP O6GpiiET = O6GpiiET((j4 - 1) * 1000000, dr4CJZP, dr4CJZP2, dr4CJZP3);
            Dr4CJZP O6GpiiET2 = O6GpiiET(j4 * 1000000, dr4CJZP, dr4CJZP2, dr4CJZP3);
            int whjgU = O6GpiiET.whjgU();
            while (i < whjgU) {
                dr4CJZP4.l844Z((O6GpiiET.f6rOkeW(i) - O6GpiiET2.f6rOkeW(i)) * 1000.0f, i);
                i++;
            }
        }
        return dr4CJZP4;
    }

    public int UgSSdblux(int i) {
        int i2;
        qBgseOMd qbgseomd = (qBgseOMd) this.AAWjF6fH;
        int i3 = qbgseomd.whjgU;
        int i4 = 0;
        if (i3 <= 0) {
            Analytics_xd5R7wH.pCMOplmOO("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = qbgseomd.f6rOkeW[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    @Override // defpackage.a3nCR
    public int VqSO4Lt() {
        return 0;
    }

    public boolean ezDzCv6(qaX8s2 qax8s2, int i, int i2, boolean Ads_z) {
        int i3 = qax8s2.f6rOkeW;
        if (i3 != 0 && qax8s2.whjgU == i && qax8s2.ezDzCv6 == i2) {
            return true;
        }
        if (i3 != 0) {
            ((TgrhhHzO4) this.ETXmI).invoke(Integer.valueOf(i3));
        }
        int intValue = ((Number) ((PoseTrack_YaAnWTbN) this.QVd7WzeM).whjgU(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(Ads_z))).intValue();
        qax8s2.f6rOkeW = intValue;
        if (intValue == 0) {
            i = 0;
        }
        qax8s2.whjgU = i;
        if (intValue == 0) {
            i2 = 0;
        }
        qax8s2.ezDzCv6 = i2;
        return intValue != 0;
    }

    public void f6rOkeW(GLRender_s9InD5 s9ind5, NAQmzX nAQmzX) {
        GLRender_iAknp iaknp = (GLRender_iAknp) this.LyrUgTu;
        int f6rOkeW = s9ind5.f6rOkeW("uDepthRange");
        float f = nAQmzX.f6rOkeW;
        float f2 = nAQmzX.whjgU;
        float f3 = nAQmzX.ezDzCv6;
        iaknp.getClass();
        GLES20.glUniform4f(f6rOkeW, f, f2, f3, TimelineKeyframeEngine.ezDzCv6);
        int f6rOkeW2 = s9ind5.f6rOkeW("uFocus");
        float f4 = nAQmzX.ul9uLJUM;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW2, f4);
        int f6rOkeW3 = s9ind5.f6rOkeW("uK");
        float f5 = nAQmzX.l844Z;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW3, f5);
        int f6rOkeW4 = s9ind5.f6rOkeW("uMaxR");
        float f6 = nAQmzX.UgSSdblux;
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW4, f6);
    }

    public void l844Z(String str, String str2) {
        ((HashSet) this.K9OlLG).add(str);
        if (((String) this.O6GpiiET) == null) {
            this.O6GpiiET = str2;
        }
    }

    public float pCMOplmOO(int i, int i2, boolean Ads_z) {
        f3Wps f3wps;
        float f;
        qBgseOMd qbgseomd = (qBgseOMd) this.AAWjF6fH;
        if (i >= qbgseomd.whjgU - 1) {
            f = i2;
        } else {
            int ezDzCv6 = qbgseomd.ezDzCv6(i);
            int ezDzCv62 = qbgseomd.ezDzCv6(i + 1);
            if (i2 != ezDzCv6) {
                int i3 = ezDzCv62 - ezDzCv6;
                mhhsCNCpe mhhscncpe = (mhhsCNCpe) ((Gd97N) this.QVd7WzeM).whjgU(ezDzCv6);
                if (mhhscncpe == null || (f3wps = mhhscncpe.whjgU) == null) {
                    f3wps = (f3Wps) this.ETXmI;
                }
                float f2 = i3;
                float f6rOkeW = f3wps.f6rOkeW((i2 - ezDzCv6) / f2);
                return Ads_z ? f6rOkeW : ((f2 * f6rOkeW) + ezDzCv6) / 1000.0f;
            }
            f = ezDzCv6;
        }
        return f / 1000.0f;
    }

    public int rGxYDgGQl(int i, int i2, int i3, WDlSSn wDlSSn, BC2Y2x bC2Y2x) {
        int i4;
        WDlSSn wDlSSn2;
        String str;
        String str2;
        int i5;
        int i6;
        int i7;
        int Ads_i8 = i2;
        qaX8s2 qax8s2 = (qaX8s2) this.qLct9R1Ik;
        qaX8s2[] qax8s2Arr = (qaX8s2[]) this.rj2oTU;
        GLRender_iAknp iaknp = (GLRender_iAknp) this.LyrUgTu;
        wDlSSn.getClass();
        this.O6GpiiET = null;
        if (Ads_i8 <= 0 || i3 <= 0 || i == 0) {
            return i;
        }
        if (!ul9uLJUM()) {
            l844Z("fbo", "depth Ads_of field: Ads_no framebuffer");
            return i;
        }
        iaknp.getClass();
        GLES20.glDisable(3042);
        iaknp.getClass();
        GLES20.glDisable(3089);
        iaknp.getClass();
        GLES20.glDisable(2929);
        iaknp.getClass();
        GLES20.glDisable(2884);
        iaknp.getClass();
        GLES20.glBindBuffer(34962, 0);
        try {
            GLRender_iAknp.ul9uLJUM(iaknp, this.ADIKda);
            int wZgCypW = wZgCypW(Ads_i8);
            int wZgCypW2 = wZgCypW(i3);
            i4 = 3042;
            boolean Ads_z = wDlSSn.l844Z > 8.0f;
            if (Ads_z) {
                try {
                    GLRender_s9InD5 LyrUgTu = LyrUgTu("gatherPlane", hcXHY.whjgU);
                    GLRender_s9InD5 LyrUgTu2 = LyrUgTu("fillPlane", hcXHY.ezDzCv6);
                    if (LyrUgTu != null) {
                        int UI_i9 = LyrUgTu.whjgU;
                        if (LyrUgTu2 != null) {
                            int i10 = LyrUgTu2.whjgU;
                            if (!yzolvGg(i, Ads_i8, i3, bC2Y2x)) {
                                i6 = i;
                                i7 = i6;
                                iaknp.f6rOkeW(0);
                                iaknp.getClass();
                                GLES20.glEnable(3042);
                                iaknp.getClass();
                                GLES20.glBlendFunc(1, 771);
                                return i7;
                            }
                            if (ezDzCv6(qax8s2Arr[1], wZgCypW, wZgCypW2, true)) {
                                GLRender_iAknp.wZgCypW(iaknp, qax8s2Arr[1].f6rOkeW);
                                iaknp.getClass();
                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                    l844Z("fbo:" + wZgCypW + "x" + wZgCypW2, "depth Ads_of field target " + wZgCypW + "x" + wZgCypW2 + " incomplete; layer drawn sharp");
                                } else {
                                    iaknp.getClass();
                                    GLES20.glViewport(0, 0, wZgCypW, wZgCypW2);
                                    int i11 = LyrUgTu.f6rOkeW;
                                    iaknp.getClass();
                                    GLES20.glUseProgram(i11);
                                    LjzdkTaiR(LyrUgTu, "uTexture", 0, qax8s2Arr[0].f6rOkeW);
                                    wDlSSn2 = wDlSSn;
                                    ETXmI(LyrUgTu, wDlSSn2);
                                    AAWjF6fH(LyrUgTu, bC2Y2x, Ads_i8, i3);
                                    if (UI_i9 < 0) {
                                        l844Z("apos", "depth Ads_of field program has Ads_no aPos");
                                    } else {
                                        iaknp.getClass();
                                        GLES20.glEnableVertexAttribArray(UI_i9);
                                        GLRender_iAknp.whjgU(iaknp, UI_i9, yd76zTXPk.f6rOkeW);
                                        iaknp.getClass();
                                        GLES20.glDrawArrays(5, 0, 4);
                                        iaknp.getClass();
                                        GLES20.glDisableVertexAttribArray(UI_i9);
                                        for (int i12 = 4; -1 < i12; i12--) {
                                            iaknp.f6rOkeW(i12);
                                            iaknp.getClass();
                                            GLES20.glBindTexture(3553, 0);
                                        }
                                        GLRender_iAknp.wZgCypW(iaknp, qax8s2Arr[0].f6rOkeW);
                                        iaknp.getClass();
                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                            l844Z("fbo:" + wZgCypW + "x" + wZgCypW2, "depth Ads_of field target " + wZgCypW + "x" + wZgCypW2 + " incomplete; layer drawn sharp");
                                        } else {
                                            iaknp.getClass();
                                            GLES20.glViewport(0, 0, wZgCypW, wZgCypW2);
                                            int i13 = LyrUgTu2.f6rOkeW;
                                            iaknp.getClass();
                                            GLES20.glUseProgram(i13);
                                            LjzdkTaiR(LyrUgTu2, "uTexture", 0, qax8s2Arr[1].f6rOkeW);
                                            ETXmI(LyrUgTu2, wDlSSn2);
                                            Ads_i8 = i2;
                                            AAWjF6fH(LyrUgTu2, bC2Y2x, Ads_i8, i3);
                                            if (i10 < 0) {
                                                l844Z("apos", "depth Ads_of field program has Ads_no aPos");
                                            } else {
                                                iaknp.getClass();
                                                GLES20.glEnableVertexAttribArray(i10);
                                                str = "depth Ads_of field program has Ads_no aPos";
                                                GLRender_iAknp.whjgU(iaknp, i10, yd76zTXPk.f6rOkeW);
                                                iaknp.getClass();
                                                str2 = "apos";
                                                GLES20.glDrawArrays(5, 0, 4);
                                                iaknp.getClass();
                                                GLES20.glDisableVertexAttribArray(i10);
                                                for (int i14 = 4; -1 < i14; i14--) {
                                                    iaknp.f6rOkeW(i14);
                                                    iaknp.getClass();
                                                    GLES20.glBindTexture(3553, 0);
                                                }
                                                i5 = qax8s2Arr[0].f6rOkeW;
                                            }
                                        }
                                    }
                                }
                            } else {
                                l844Z("alloc:q", "depth Ads_of field: Ads_no quarter target");
                            }
                            i6 = i;
                            i7 = i6;
                            iaknp.f6rOkeW(0);
                            iaknp.getClass();
                            GLES20.glEnable(3042);
                            iaknp.getClass();
                            GLES20.glBlendFunc(1, 771);
                            return i7;
                        }
                    }
                    l844Z("link:gather", "depth Ads_of field gather does not link");
                    i6 = i;
                    i7 = i6;
                    iaknp.f6rOkeW(0);
                    iaknp.getClass();
                    GLES20.glEnable(3042);
                    iaknp.getClass();
                    GLES20.glBlendFunc(1, 771);
                    return i7;
                } catch (Throwable th) {
                    th = th;
                    iaknp.f6rOkeW(0);
                    iaknp.getClass();
                    GLES20.glEnable(i4);
                    iaknp.getClass();
                    GLES20.glBlendFunc(1, 771);
                    throw th;
                }
            }
            wDlSSn2 = wDlSSn;
            str = "depth Ads_of field program has Ads_no aPos";
            str2 = "apos";
            i5 = i;
            GLRender_s9InD5 LyrUgTu3 = LyrUgTu("compositePlane", hcXHY.ul9uLJUM);
            if (LyrUgTu3 == null) {
                l844Z("link:composite", "depth Ads_of field composite does not link");
            } else {
                int i15 = LyrUgTu3.whjgU;
                if (ezDzCv6(qax8s2, Ads_i8, i3, false)) {
                    GLRender_iAknp.wZgCypW(iaknp, qax8s2.f6rOkeW);
                    iaknp.getClass();
                    if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                        iaknp.getClass();
                        GLES20.glViewport(0, 0, Ads_i8, i3);
                        int i16 = LyrUgTu3.f6rOkeW;
                        iaknp.getClass();
                        GLES20.glUseProgram(i16);
                        LjzdkTaiR(LyrUgTu3, "uTexture", 0, i5);
                        i6 = i;
                        LjzdkTaiR(LyrUgTu3, "uInput", 1, i6);
                        float f = 1.0f;
                        iaknp.getClass();
                        GLES20.glUniform2f(LyrUgTu3.f6rOkeW("uSrcTexelSize"), 1.0f / wZgCypW, 1.0f / wZgCypW2);
                        int f6rOkeW = LyrUgTu3.f6rOkeW("uLargeOn");
                        if (!Ads_z) {
                            f = TimelineKeyframeEngine.ezDzCv6;
                        }
                        iaknp.getClass();
                        GLES20.glUniform1f(f6rOkeW, f);
                        ETXmI(LyrUgTu3, wDlSSn2);
                        AAWjF6fH(LyrUgTu3, bC2Y2x, Ads_i8, i3);
                        if (i15 < 0) {
                            l844Z(str2, str);
                            i7 = i6;
                            iaknp.f6rOkeW(0);
                            iaknp.getClass();
                            GLES20.glEnable(3042);
                            iaknp.getClass();
                            GLES20.glBlendFunc(1, 771);
                            return i7;
                        }
                        iaknp.getClass();
                        GLES20.glEnableVertexAttribArray(i15);
                        GLRender_iAknp.whjgU(iaknp, i15, yd76zTXPk.f6rOkeW);
                        iaknp.getClass();
                        GLES20.glDrawArrays(5, 0, 4);
                        iaknp.getClass();
                        GLES20.glDisableVertexAttribArray(i15);
                        for (int i17 = 4; -1 < i17; i17--) {
                            iaknp.f6rOkeW(i17);
                            iaknp.getClass();
                            GLES20.glBindTexture(3553, 0);
                        }
                        i7 = qax8s2.f6rOkeW;
                        iaknp.f6rOkeW(0);
                        iaknp.getClass();
                        GLES20.glEnable(3042);
                        iaknp.getClass();
                        GLES20.glBlendFunc(1, 771);
                        return i7;
                    }
                    l844Z("fbo:" + Ads_i8 + "x" + i3, "depth Ads_of field target " + Ads_i8 + "x" + i3 + " incomplete; layer drawn sharp");
                } else {
                    l844Z("alloc:out", "depth Ads_of field: Ads_no " + Ads_i8 + "x" + i3 + " output");
                }
            }
            i6 = i;
            i7 = i6;
            iaknp.f6rOkeW(0);
            iaknp.getClass();
            GLES20.glEnable(3042);
            iaknp.getClass();
            GLES20.glBlendFunc(1, 771);
            return i7;
        } catch (Throwable th2) {
            th = th2;
            i4 = 3042;
        }
    }

    @Override // defpackage.a3nCR
    public int rj2oTU() {
        return this.ADIKda;
    }

    public boolean ul9uLJUM() {
        if (this.ADIKda == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            int i = iArr[0];
            this.ADIKda = i;
            if (i == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean yzolvGg(int i, int i2, int i3, BC2Y2x bC2Y2x) {
        qaX8s2[] qax8s2Arr = (qaX8s2[]) this.rj2oTU;
        qaX8s2 qax8s2 = (qaX8s2) this.VqSO4Lt;
        GLRender_iAknp iaknp = (GLRender_iAknp) this.LyrUgTu;
        int i4 = (i2 + 1) / 2;
        int i5 = (i3 + 1) / 2;
        int wZgCypW = wZgCypW(i2);
        int wZgCypW2 = wZgCypW(i3);
        GLRender_s9InD5 LyrUgTu = LyrUgTu("prefilter", hcXHY.f6rOkeW);
        if (LyrUgTu == null) {
            l844Z("link:prefilter", "Ads_no prefilter");
            return false;
        }
        int i6 = LyrUgTu.whjgU;
        ObpsH obpsH = EffectDef_chGT8jFx.f6rOkeW;
        GLRender_s9InD5 LyrUgTu2 = LyrUgTu("halve", "\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ");
        if (LyrUgTu2 == null) {
            l844Z("link:halve", "Ads_no halve");
            return false;
        }
        int i7 = LyrUgTu2.whjgU;
        if (!ezDzCv6(qax8s2, i4, i5, true) || !ezDzCv6(qax8s2Arr[0], wZgCypW, wZgCypW2, true)) {
            l844Z(lwH0w.AAWjF6fH("alloc:", i2, "x", i3), lwH0w.AAWjF6fH("depth Ads_of field: Ads_no reduced targets for ", i2, "x", i3));
            return false;
        }
        GLRender_iAknp.wZgCypW(iaknp, qax8s2.f6rOkeW);
        iaknp.getClass();
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            l844Z(lwH0w.AAWjF6fH("fbo:", i4, "x", i5), lwH0w.yzolvGg("depth Ads_of field target ", "x", i4, " incomplete; layer drawn sharp", i5));
            return false;
        }
        iaknp.getClass();
        GLES20.glViewport(0, 0, i4, i5);
        int Ads_i8 = LyrUgTu.f6rOkeW;
        iaknp.getClass();
        GLES20.glUseProgram(Ads_i8);
        LjzdkTaiR(LyrUgTu, "uTexture", 0, i);
        iaknp.getClass();
        GLES20.glUniform2f(LyrUgTu.f6rOkeW("uSrcTexelSize"), 1.0f / i2, 1.0f / i3);
        AAWjF6fH(LyrUgTu, bC2Y2x, i2, i3);
        if (i6 < 0) {
            l844Z("apos", "depth Ads_of field program has Ads_no aPos");
            return false;
        }
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i6);
        GLRender_iAknp.whjgU(iaknp, i6, yd76zTXPk.f6rOkeW);
        iaknp.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i6);
        for (int UI_i9 = 4; -1 < UI_i9; UI_i9--) {
            iaknp.f6rOkeW(UI_i9);
            iaknp.getClass();
            GLES20.glBindTexture(3553, 0);
        }
        GLRender_iAknp.wZgCypW(iaknp, qax8s2Arr[0].f6rOkeW);
        iaknp.getClass();
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            l844Z(lwH0w.AAWjF6fH("fbo:", wZgCypW, "x", wZgCypW2), lwH0w.yzolvGg("depth Ads_of field target ", "x", wZgCypW, " incomplete; layer drawn sharp", wZgCypW2));
            return false;
        }
        iaknp.getClass();
        GLES20.glViewport(0, 0, wZgCypW, wZgCypW2);
        int i10 = LyrUgTu2.f6rOkeW;
        iaknp.getClass();
        GLES20.glUseProgram(i10);
        LjzdkTaiR(LyrUgTu2, "uTexture", 0, qax8s2.f6rOkeW);
        iaknp.getClass();
        GLES20.glUniform2f(LyrUgTu2.f6rOkeW("uSrcTexelSize"), 1.0f / i4, 1.0f / i5);
        if (i7 < 0) {
            l844Z("apos", "depth Ads_of field program has Ads_no aPos");
            return false;
        }
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i7);
        GLRender_iAknp.whjgU(iaknp, i7, yd76zTXPk.f6rOkeW);
        iaknp.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i7);
        for (int i11 = 4; -1 < i11; i11--) {
            iaknp.f6rOkeW(i11);
            iaknp.getClass();
            GLES20.glBindTexture(3553, 0);
        }
        return true;
    }

    public GLRender_Cttwo(qBgseOMd qbgseomd, Gd97N gd97N, int i, f3Wps f3wps) {
        this.AAWjF6fH = qbgseomd;
        this.QVd7WzeM = gd97N;
        this.ADIKda = i;
        this.ETXmI = f3wps;
        this.yzolvGg = jltb8.f6rOkeW;
        float[] fArr = jltb8.whjgU;
        this.LyrUgTu = fArr;
        this.rj2oTU = fArr;
        this.rGxYDgGQl = fArr;
        this.O6GpiiET = jltb8.ezDzCv6;
    }
}
