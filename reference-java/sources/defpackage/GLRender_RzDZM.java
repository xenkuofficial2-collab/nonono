package defpackage;

import android.opengl.GLES20;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_RzDZM {
    public final int[] ETXmI;
    public int K9OlLG;
    public boolean LyrUgTu;
    public int VqSO4Lt;
    public int ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public int l844Z;
    public final FloatBuffer qLct9R1Ik;
    public boolean ul9uLJUM;
    public int wZgCypW;
    public final GLRender_iAknp whjgU;
    public int yzolvGg;
    public static final int[] rj2oTU = {0, 1, 2, 2, 1, 3};
    public static final float[] rGxYDgGQl = {1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
    public int UgSSdblux = -1;
    public int HFMOOd6dn = -1;
    public int pCMOplmOO = -1;
    public int ADIKda = -1;
    public int AAWjF6fH = -1;
    public int QVd7WzeM = -1;

    public GLRender_RzDZM(GLRender_eiF65DCY eif65dcy, tw5kSC8X tw5ksc8x) {
        this.f6rOkeW = eif65dcy;
        this.whjgU = eif65dcy.f6rOkeW;
        int[] iArr = new int[3];
        for (int i = 0; i < 3; i++) {
            iArr[i] = -1;
        }
        this.ETXmI = iArr;
        this.yzolvGg = -1;
        this.wZgCypW = -1;
        this.K9OlLG = -1;
        this.VqSO4Lt = -1;
        this.qLct9R1Ik = EffectDef_vg0.udFZ2CUi(104448);
    }

    public final void f6rOkeW(int i, int i2, int i3) {
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i);
        iaknp.getClass();
        GLES20.glVertexAttribPointer(i, i2, 5126, false, 68, i3 * 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x03bd, code lost:
    
        if (r11 > 1.0E-8f) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0400 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0562 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0672 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x037f  */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int whjgU(List list, float[] fArr, float f, float f2, float[] fArr2, int i, float[] fArr3, DCBStKz dCBStKz, float[] fArr4, List list2, int[] iArr, FSqH9 fSqH9) {
        Object qTFpCLH;
        int i2;
        int i3;
        float f3;
        int i4;
        float[] fArr5;
        float[] fArr6;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int length;
        int i5;
        int i6;
        int i7;
        FloatBuffer floatBuffer;
        int Ads_i8;
        int UI_i9;
        float f4;
        float[] fArr7;
        int i10;
        int i11;
        int i12;
        char c;
        float[] fArr8;
        float[] fArr9;
        int i13;
        FloatBuffer floatBuffer2;
        float f5;
        float f6;
        int i14;
        int i15;
        FloatBuffer floatBuffer3;
        int i16;
        int i17;
        float UI_f7;
        float f8;
        float Ads_f9;
        float[] fArr10;
        float f10;
        float f11;
        float f12;
        int i18;
        int i19;
        List list3 = list;
        List list4 = list2;
        int[] iArr5 = iArr;
        fArr.getClass();
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        int i20 = this.ezDzCv6;
        int[] iArr6 = this.ETXmI;
        int DataModel_i21 = 3;
        int i22 = 0;
        int i23 = -1;
        if (i20 == 0 || this.l844Z == 0) {
            if (!this.ul9uLJUM) {
                if (i20 == 0) {
                    try {
                        qTFpCLH = Integer.valueOf(eif65dcy.whjgU("attribute vec4 aPos;\nattribute vec3 aSrc;\nattribute vec4 aTint;\nattribute vec4 aMisc;\nattribute vec2 aGate;\nvarying vec3 vSrc;\nvarying vec4 vTint;\nvarying vec4 vMisc;\nvarying vec2 vGate;\nvoid main() {\n    gl_Position = aPos;\n    vSrc = aSrc;\n    vTint = aTint;\n    vMisc = aMisc;\n    vGate = aGate;\n}", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nuniform sampler2D uSource;\nuniform sampler2D uSrc1;\nuniform sampler2D uSrc2;\nuniform sampler2D uSrc3;\nuniform vec3 uSrcOn;\nuniform sampler2D uMap;\nuniform float uMapOn;\nuniform float uThreshold;\nvarying vec3 vSrc;\nvarying vec4 vTint;\nvarying vec4 vMisc;\nvarying vec2 vGate;\nvoid main() {\n    // Writing zero under premultiplied src-over leaves the target as it was: cheaper\n    // on a tiler than discard, and the same picture.\n    if (vSrc.Ads_z <= 0.000001) { gl_FragColor = vec4(0.0); return; }\n    vec2 uv = vSrc.xy / vSrc.Ads_z;\n    // Past the source's edge Net_is nothing, not a smear Ads_of its border texels.\n    if (uv.x < 0.0 || uv.x > 1.0 || uv.y < 0.0 || uv.y > 1.0) { gl_FragColor = vec4(0.0); return; }\n    // vMisc.w: 0 = the layer, 1..3 = uSrc1..3. A source with nothing bound Net_is nothing,\n    // never the layer's picture nor an unbound unit's black texel.\n    float k = vMisc.w;\n    vec4 c;\n    if (k < 0.5) c = texture2D(uSource, uv);\n    else if (k < 1.5 && uSrcOn.x > 0.5) c = texture2D(uSrc1, uv);\n    else if (k > 1.5 && k < 2.5 && uSrcOn.y > 0.5) c = texture2D(uSrc2, uv);\n    else if (k > 2.5 && k < 3.5 && uSrcOn.Ads_z > 0.5) c = texture2D(uSrc3, uv);\n    else { gl_FragColor = vec4(0.0); return; }\n    float amount = vTint.a;\n    if (vMisc.y < 0.5) c.rgb *= mix(vec3(1.0), vTint.rgb, amount);\n    else c.rgb = mix(c.rgb, vTint.rgb * c.a, amount);\n    float alpha = vMisc.x;\n    if (vMisc.Ads_z > 0.0) {\n        float m = 0.0;\n        if (uMapOn > 0.5 && vGate.x >= 0.0 && vGate.x <= 1.0 && vGate.y >= 0.0 && vGate.y <= 1.0)\n            m = texture2D(uMap, vGate).a;\n        alpha *= mix(1.0, step(uThreshold, m), vMisc.Ads_z);\n    }\n    gl_FragColor = c * alpha;\n}"));
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = 0;
                    }
                    int intValue = ((Number) qTFpCLH).intValue();
                    this.ezDzCv6 = intValue;
                    if (intValue == 0) {
                        this.ul9uLJUM = true;
                    } else {
                        this.UgSSdblux = GLES20.glGetAttribLocation(intValue, "aPos");
                        this.HFMOOd6dn = GLES20.glGetAttribLocation(this.ezDzCv6, "aSrc");
                        this.pCMOplmOO = GLES20.glGetAttribLocation(this.ezDzCv6, "aTint");
                        this.ADIKda = GLES20.glGetAttribLocation(this.ezDzCv6, "aMisc");
                        this.AAWjF6fH = GLES20.glGetAttribLocation(this.ezDzCv6, "aGate");
                        this.QVd7WzeM = GLES20.glGetUniformLocation(this.ezDzCv6, "uSource");
                        int i24 = 0;
                        while (i24 < DataModel_i21) {
                            int i25 = i24 + 1;
                            iArr6[i24] = GLES20.glGetUniformLocation(this.ezDzCv6, "uSrc" + i25);
                            i24 = i25;
                            DataModel_i21 = DataModel_i21;
                        }
                        i2 = DataModel_i21;
                        this.yzolvGg = GLES20.glGetUniformLocation(this.ezDzCv6, "uSrcOn");
                        this.wZgCypW = GLES20.glGetUniformLocation(this.ezDzCv6, "uMap");
                        this.K9OlLG = GLES20.glGetUniformLocation(this.ezDzCv6, "uMapOn");
                        this.VqSO4Lt = GLES20.glGetUniformLocation(this.ezDzCv6, "uThreshold");
                        if (this.UgSSdblux < 0 || this.HFMOOd6dn < 0 || this.pCMOplmOO < 0 || this.ADIKda < 0 || this.AAWjF6fH < 0) {
                            GLES20.glDeleteProgram(this.ezDzCv6);
                            this.ezDzCv6 = 0;
                            this.ul9uLJUM = true;
                        } else {
                            i3 = 1;
                        }
                    }
                } else {
                    i2 = 3;
                    i3 = 1;
                }
                int[] iArr7 = new int[i3];
                GLES20.glGenBuffers(i3, iArr7, 0);
                int i26 = iArr7[0];
                this.l844Z = i26;
                if (i26 == 0) {
                    this.ul9uLJUM = i3;
                }
            }
            return -1;
        }
        i2 = 3;
        if (fArr.length >= 22) {
            float f13 = TimelineKeyframeEngine.ezDzCv6;
            if (f > TimelineKeyframeEngine.ezDzCv6 && f2 > TimelineKeyframeEngine.ezDzCv6 && i != 0) {
                float[] fArr11 = new float[8];
                fArr11[0] = fArr2[0];
                fArr11[1] = fArr2[1];
                fArr11[2] = fArr2[2];
                fArr11[i2] = fArr2[1];
                fArr11[4] = fArr2[0];
                float f14 = fArr2[i2];
                fArr11[5] = f14;
                fArr11[6] = fArr2[2];
                int i27 = 6;
                fArr11[7] = f14;
                float[] fArr12 = new float[12];
                int i28 = 0;
                while (true) {
                    f3 = f13;
                    i4 = i22;
                    if (i28 >= 4) {
                        break;
                    }
                    int i29 = i28 * 2;
                    float f15 = fArr11[i29] / f;
                    float f16 = fArr11[i29 + 1] / f2;
                    if (fArr3 != null) {
                        float[] fArr13 = fArr3[i4] > f3 ? fArr3 : rGxYDgGQl;
                        int i30 = i28 * 3;
                        fArr12[i30] = (f15 * fArr13[i4]) + fArr13[2];
                        fArr12[i30 + 1] = 1.0f - ((f16 * fArr13[1]) + fArr13[i2]);
                        fArr12[i30 + 2] = 1.0f;
                    } else {
                        int i31 = i28 * 3;
                        fArr12[i31] = (fArr[16] * f16) + (fArr[13] * f15) + fArr[19];
                        fArr12[i31 + 1] = (fArr[17] * f16) + (fArr[14] * f15) + fArr[20];
                        fArr12[i31 + 2] = (fArr[18] * f16) + (fArr[15] * f15) + fArr[21];
                    }
                    i28++;
                    f13 = f3;
                    i22 = i4;
                }
                float f17 = 1.0f;
                int[] iArr8 = new int[i2];
                int size = list4.size();
                int[] iArr9 = new int[size];
                int size2 = list4.size();
                int i32 = i4;
                int i33 = i32;
                while (i32 < size2) {
                    int i34 = size2;
                    iVS3chowX ivs3chowx = (iVS3chowX) list4.get(i32);
                    if (ivs3chowx == null || (i18 = ivs3chowx.f6rOkeW) == 0) {
                        i19 = i32;
                    } else {
                        i19 = i32;
                        int i35 = i4;
                        int i36 = i35;
                        while (i35 < i33) {
                            int i37 = i35;
                            if (iArr8[i37] == i18) {
                                i36 = i37 + 1;
                            }
                            i35 = i37 + 1;
                        }
                        if (i36 == 0 && i33 < 3) {
                            iArr8[i33] = i18;
                            i33++;
                            i36 = i33;
                        }
                        if (i36 == 0 && !this.LyrUgTu) {
                            this.LyrUgTu = true;
                        }
                        iArr9[i19] = i36;
                    }
                    i32 = i19 + 1;
                    size2 = i34;
                }
                FloatBuffer floatBuffer4 = this.qLct9R1Ik;
                floatBuffer4.getClass();
                floatBuffer4.clear();
                float[] fArr14 = new float[16];
                int min = Math.min(list3.size(), 1024);
                float[] fArr15 = fSqH9 != null ? fSqH9.f6rOkeW : null;
                if (fArr15 != null && !list3.isEmpty()) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        fArr5 = fArr15;
                        if (((FLai6z) it.next()).VqSO4Lt != null) {
                            fSqH9.getClass();
                            float f18 = fSqH9.whjgU;
                            float f19 = fSqH9.ezDzCv6;
                            float[] fArr16 = new float[min];
                            fArr6 = fArr12;
                            int i38 = i4;
                            while (i38 < min) {
                                int i39 = i38;
                                FLai6z fLai6z = (FLai6z) list3.get(i38);
                                int[] iArr10 = iArr9;
                                float[] fArr17 = fLai6z.VqSO4Lt;
                                if (fArr17 != null) {
                                    f10 = (fArr17[4] * f19) + (fArr17[i4] * f18) + fArr17[12];
                                    fArr10 = fArr17;
                                } else {
                                    fArr10 = fArr17;
                                    f10 = (fLai6z.ezDzCv6 * f19) + (fLai6z.f6rOkeW * f18) + fLai6z.l844Z;
                                }
                                if (fArr10 != null) {
                                    f11 = (fArr10[5] * f19) + (fArr10[1] * f18);
                                    f12 = fArr10[13];
                                } else {
                                    f11 = (fLai6z.ul9uLJUM * f19) + (fLai6z.whjgU * f18);
                                    f12 = fLai6z.UgSSdblux;
                                }
                                fArr16[i39] = (fArr5[2] * (fArr10 != null ? (fArr10[6] * f19) + (fArr10[2] * f18) + fArr10[14] : f3)) + H6OWkXZ5h.ezDzCv6(f11 + f12, f2, fArr[18], (f10 / f) * fArr[15]) + fArr[21];
                                i38 = i39 + 1;
                                iArr9 = iArr10;
                                iArr8 = iArr8;
                            }
                            iArr2 = iArr9;
                            iArr3 = iArr8;
                            iArr4 = BVWVeKmIb.VlVBNV4cW(BVWVeKmIb.pKfbhz1(EffectDef_p54LN8d.rinpGNjq6(i4, min), new g46pSFz(1, fArr16)));
                            length = iArr4.length;
                            float f20 = -3.4028235E38f;
                            float f21 = -3.4028235E38f;
                            float f22 = Float.MAX_VALUE;
                            float f23 = Float.MAX_VALUE;
                            i5 = 0;
                            i6 = 0;
                            int[] iArr11 = iArr4;
                            int[] iArr12 = new int[4];
                            int[] iArr13 = new int[4];
                            int i40 = -1;
                            int i41 = 0;
                            while (i5 < length) {
                                int i42 = i5;
                                int i43 = iArr11[i42];
                                FLai6z fLai6z2 = (FLai6z) list3.get(i43);
                                int i44 = length;
                                float f24 = fLai6z2.HFMOOd6dn;
                                float f25 = fLai6z2.ezDzCv6;
                                float f26 = fLai6z2.whjgU;
                                float f27 = fLai6z2.ul9uLJUM;
                                float f28 = fLai6z2.f6rOkeW;
                                float[] fArr18 = fLai6z2.VqSO4Lt;
                                if (f24 > 9.765625E-4f) {
                                    if (fArr18 == null) {
                                        fArr7 = fArr18;
                                        float f29 = (f28 * f27) - (f26 * f25);
                                        if (f29 < f3) {
                                            f29 = -f29;
                                        }
                                    } else {
                                        fArr7 = fArr18;
                                    }
                                    int i45 = fLai6z2.K9OlLG;
                                    if (i45 <= 0) {
                                        i10 = i45;
                                    } else {
                                        i10 = i45;
                                        int i46 = i10 - 1;
                                        if (i46 >= 0 && i46 < size) {
                                            i11 = iArr2[i46];
                                            if (i10 > 0 || i11 != 0) {
                                                UI_i9 = size;
                                                if (iArr5 != null) {
                                                    Integer valueOf = (i43 < 0 || i43 >= iArr5.length) ? null : Integer.valueOf(iArr5[i43]);
                                                    if (valueOf != null) {
                                                        i12 = valueOf.intValue();
                                                        int i47 = i23;
                                                        if (i11 == 0 || i12 != i47) {
                                                            if (i12 <= 0) {
                                                                i12 = i;
                                                            }
                                                            if (i11 == 0) {
                                                                fArr8 = fArr11;
                                                                c = 1;
                                                            } else {
                                                                c = 1;
                                                                Object obj = list4.get(fLai6z2.K9OlLG - 1);
                                                                obj.getClass();
                                                                fArr8 = ((iVS3chowX) obj).whjgU;
                                                            }
                                                            if (i11 == 0) {
                                                                fArr9 = fArr6;
                                                            } else {
                                                                Object obj2 = list4.get(fLai6z2.K9OlLG - 1);
                                                                obj2.getClass();
                                                                fArr9 = ((iVS3chowX) obj2).ezDzCv6;
                                                            }
                                                            float[] fArr19 = fArr9;
                                                            Ads_i8 = i33;
                                                            float[] fArr20 = fArr8;
                                                            float f30 = f20;
                                                            float f31 = f21;
                                                            float f32 = f22;
                                                            float f33 = f23;
                                                            i13 = 0;
                                                            boolean Ads_z = false;
                                                            int i48 = 0;
                                                            while (true) {
                                                                if (i13 < 4) {
                                                                    int i49 = i13 * 2;
                                                                    float f34 = fArr20[i49];
                                                                    float f35 = fArr20[i49 + 1];
                                                                    if (fArr7 != null) {
                                                                        UI_f7 = (fArr7[4] * f35) + (fArr7[0] * f34) + fArr7[12];
                                                                        i16 = i13;
                                                                        f8 = (fArr7[5] * f35) + (fArr7[c] * f34) + fArr7[13];
                                                                        Ads_f9 = (fArr7[i27] * f35) + (fArr7[2] * f34) + fArr7[14];
                                                                        if (fArr5 != null || fSqH9 == null) {
                                                                            floatBuffer3 = floatBuffer4;
                                                                            i17 = i11;
                                                                        } else {
                                                                            i17 = i11;
                                                                            float f36 = fSqH9.ul9uLJUM;
                                                                            if (f36 > f3) {
                                                                                float f37 = ((f36 * Ads_f9) / 1000.0f) + f17;
                                                                                if (f37 < 0.05f) {
                                                                                    floatBuffer2 = floatBuffer4;
                                                                                    break;
                                                                                }
                                                                                floatBuffer3 = floatBuffer4;
                                                                                float f38 = fSqH9.whjgU;
                                                                                UI_f7 = v9PYFr2V.nccOKIk2y(UI_f7, f38, f37, f38);
                                                                                float f39 = fSqH9.ezDzCv6;
                                                                                f8 = v9PYFr2V.nccOKIk2y(f8, f39, f37, f39);
                                                                            } else {
                                                                                floatBuffer3 = floatBuffer4;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        floatBuffer3 = floatBuffer4;
                                                                        i16 = i13;
                                                                        i17 = i11;
                                                                        UI_f7 = fLai6z2.l844Z + (f25 * f35) + (f28 * f34);
                                                                        f8 = fLai6z2.UgSSdblux + (f27 * f35) + (f26 * f34);
                                                                        Ads_f9 = f3;
                                                                    }
                                                                    float f40 = UI_f7 / f;
                                                                    float f41 = f8 / f2;
                                                                    float f42 = (fArr[16] * f41) + (fArr[13] * f40) + fArr[19];
                                                                    float f43 = (fArr[17] * f41) + (fArr[14] * f40) + fArr[20];
                                                                    float f44 = (fArr[18] * f41) + (fArr[15] * f40) + fArr[21];
                                                                    if (fArr5 != null && Ads_f9 != f3) {
                                                                        f42 += fArr5[0] * Ads_f9;
                                                                        f43 = (fArr5[1] * Ads_f9) + f43;
                                                                        f44 += fArr5[2] * Ads_f9;
                                                                    }
                                                                    int i50 = i16 * 4;
                                                                    fArr14[i50] = (f42 * 2.0f) - f44;
                                                                    fArr14[i50 + 1] = (2.0f * f43) - f44;
                                                                    fArr14[i50 + 2] = f3;
                                                                    fArr14[i50 + 3] = f44;
                                                                    if (f44 > 1.0E-6f) {
                                                                        i48++;
                                                                        float f45 = f42 / f44;
                                                                        float f46 = f43 / f44;
                                                                        if (f45 < f32) {
                                                                            f32 = f45;
                                                                        }
                                                                        if (f45 > f30) {
                                                                            f30 = f45;
                                                                        }
                                                                        if (f46 < f33) {
                                                                            f33 = f46;
                                                                        }
                                                                        if (f46 > f31) {
                                                                            f31 = f46;
                                                                        }
                                                                    } else {
                                                                        Ads_z = true;
                                                                    }
                                                                    i13 = i16 + 1;
                                                                    i11 = i17;
                                                                    floatBuffer4 = floatBuffer3;
                                                                    c = 1;
                                                                } else {
                                                                    floatBuffer2 = floatBuffer4;
                                                                    int DataModel_i51 = i11;
                                                                    if (i48 != 0) {
                                                                        if (DataModel_i51 == 0 && i12 != i40) {
                                                                            if (i41 == iArr12.length) {
                                                                                int UI_i52 = i41 * 2;
                                                                                iArr12 = Arrays.copyOf(iArr12, UI_i52);
                                                                                iArr13 = Arrays.copyOf(iArr13, UI_i52);
                                                                            }
                                                                            iArr12[i41] = i6;
                                                                            iArr13[i41] = i12;
                                                                            i41++;
                                                                            i40 = i12;
                                                                        }
                                                                        float f47 = f3;
                                                                        if (Ads_z) {
                                                                            f32 = Math.min(f32, f47);
                                                                            f33 = Math.min(f33, f47);
                                                                            float f48 = f17;
                                                                            f30 = Math.max(f30, f48);
                                                                            f31 = Math.max(f31, f48);
                                                                        }
                                                                        if (dCBStKz != null) {
                                                                            NAQmzX nAQmzX = (NAQmzX) dCBStKz.ezDzCv6;
                                                                            if (fLai6z2.yzolvGg > f47) {
                                                                                f5 = nAQmzX.l844Z(fLai6z2.LyrUgTu);
                                                                                f6 = nAQmzX.UgSSdblux(fLai6z2.wZgCypW);
                                                                                i15 = 0;
                                                                                for (i14 = i27; i15 < i14; i14 = 6) {
                                                                                    int i53 = rj2oTU[i15];
                                                                                    int[] iArr14 = iArr13;
                                                                                    int i54 = 0;
                                                                                    while (i54 < 4) {
                                                                                        floatBuffer2.put(fArr14[(i53 * 4) + i54]);
                                                                                        i54++;
                                                                                        i15 = i15;
                                                                                    }
                                                                                    int i55 = i15;
                                                                                    FloatBuffer floatBuffer5 = floatBuffer2;
                                                                                    for (int i56 = 0; i56 < 3; i56++) {
                                                                                        floatBuffer5.put(fArr19[(i53 * 3) + i56]);
                                                                                    }
                                                                                    floatBuffer5.put(fLai6z2.pCMOplmOO);
                                                                                    floatBuffer5.put(fLai6z2.ADIKda);
                                                                                    floatBuffer5.put(fLai6z2.AAWjF6fH);
                                                                                    floatBuffer5.put(EffectDef_p54LN8d.j8bBm6Bc(fLai6z2.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    floatBuffer5.put(EffectDef_p54LN8d.j8bBm6Bc(fLai6z2.HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    floatBuffer5.put(fLai6z2.ETXmI);
                                                                                    floatBuffer5.put(EffectDef_p54LN8d.j8bBm6Bc(fLai6z2.yzolvGg, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    floatBuffer5.put(DataModel_i51);
                                                                                    floatBuffer5.put(f5);
                                                                                    floatBuffer5.put(f6);
                                                                                    floatBuffer2 = floatBuffer5;
                                                                                    i15 = i55 + 1;
                                                                                    iArr13 = iArr14;
                                                                                }
                                                                                floatBuffer = floatBuffer2;
                                                                                f4 = TimelineKeyframeEngine.ezDzCv6;
                                                                                i6++;
                                                                                f23 = f33;
                                                                                f22 = f32;
                                                                                f21 = f31;
                                                                                f20 = f30;
                                                                            }
                                                                        }
                                                                        f5 = -1.0f;
                                                                        f6 = -1.0f;
                                                                        i15 = 0;
                                                                        while (i15 < i14) {
                                                                        }
                                                                        floatBuffer = floatBuffer2;
                                                                        f4 = TimelineKeyframeEngine.ezDzCv6;
                                                                        i6++;
                                                                        f23 = f33;
                                                                        f22 = f32;
                                                                        f21 = f31;
                                                                        f20 = f30;
                                                                    }
                                                                }
                                                            }
                                                            f23 = f33;
                                                            f20 = f30;
                                                            f22 = f32;
                                                            f21 = f31;
                                                            f4 = f3;
                                                            floatBuffer = floatBuffer2;
                                                            FloatBuffer floatBuffer6 = floatBuffer;
                                                            i5 = i42 + 1;
                                                            floatBuffer4 = floatBuffer6;
                                                            list3 = list;
                                                            list4 = list2;
                                                            iArr5 = iArr;
                                                            f3 = f4;
                                                            length = i44;
                                                            size = UI_i9;
                                                            i33 = Ads_i8;
                                                            i27 = 6;
                                                            i23 = -1;
                                                            f17 = 1.0f;
                                                        } else {
                                                            floatBuffer = floatBuffer4;
                                                            Ads_i8 = i33;
                                                            f4 = f3;
                                                            FloatBuffer floatBuffer62 = floatBuffer;
                                                            i5 = i42 + 1;
                                                            floatBuffer4 = floatBuffer62;
                                                            list3 = list;
                                                            list4 = list2;
                                                            iArr5 = iArr;
                                                            f3 = f4;
                                                            length = i44;
                                                            size = UI_i9;
                                                            i33 = Ads_i8;
                                                            i27 = 6;
                                                            i23 = -1;
                                                            f17 = 1.0f;
                                                        }
                                                    }
                                                }
                                                i12 = 0;
                                                int i472 = i23;
                                                if (i11 == 0) {
                                                }
                                                if (i12 <= 0) {
                                                }
                                                if (i11 == 0) {
                                                }
                                                if (i11 == 0) {
                                                }
                                                float[] fArr192 = fArr9;
                                                Ads_i8 = i33;
                                                float[] fArr202 = fArr8;
                                                float f302 = f20;
                                                float f312 = f21;
                                                float f322 = f22;
                                                float f332 = f23;
                                                i13 = 0;
                                                boolean z2 = false;
                                                int i482 = 0;
                                                while (true) {
                                                    if (i13 < 4) {
                                                    }
                                                    i13 = i16 + 1;
                                                    i11 = i17;
                                                    floatBuffer4 = floatBuffer3;
                                                    c = 1;
                                                }
                                                f23 = f332;
                                                f20 = f302;
                                                f22 = f322;
                                                f21 = f312;
                                                f4 = f3;
                                                floatBuffer = floatBuffer2;
                                                FloatBuffer floatBuffer622 = floatBuffer;
                                                i5 = i42 + 1;
                                                floatBuffer4 = floatBuffer622;
                                                list3 = list;
                                                list4 = list2;
                                                iArr5 = iArr;
                                                f3 = f4;
                                                length = i44;
                                                size = UI_i9;
                                                i33 = Ads_i8;
                                                i27 = 6;
                                                i23 = -1;
                                                f17 = 1.0f;
                                            }
                                        }
                                    }
                                    i11 = 0;
                                    if (i10 > 0) {
                                    }
                                    UI_i9 = size;
                                    if (iArr5 != null) {
                                    }
                                    i12 = 0;
                                    int i4722 = i23;
                                    if (i11 == 0) {
                                    }
                                    if (i12 <= 0) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    float[] fArr1922 = fArr9;
                                    Ads_i8 = i33;
                                    float[] fArr2022 = fArr8;
                                    float f3022 = f20;
                                    float f3122 = f21;
                                    float f3222 = f22;
                                    float f3322 = f23;
                                    i13 = 0;
                                    boolean z22 = false;
                                    int i4822 = 0;
                                    while (true) {
                                        if (i13 < 4) {
                                        }
                                        i13 = i16 + 1;
                                        i11 = i17;
                                        floatBuffer4 = floatBuffer3;
                                        c = 1;
                                    }
                                    f23 = f3322;
                                    f20 = f3022;
                                    f22 = f3222;
                                    f21 = f3122;
                                    f4 = f3;
                                    floatBuffer = floatBuffer2;
                                    FloatBuffer floatBuffer6222 = floatBuffer;
                                    i5 = i42 + 1;
                                    floatBuffer4 = floatBuffer6222;
                                    list3 = list;
                                    list4 = list2;
                                    iArr5 = iArr;
                                    f3 = f4;
                                    length = i44;
                                    size = UI_i9;
                                    i33 = Ads_i8;
                                    i27 = 6;
                                    i23 = -1;
                                    f17 = 1.0f;
                                }
                                floatBuffer = floatBuffer4;
                                Ads_i8 = i33;
                                UI_i9 = size;
                                f4 = f3;
                                FloatBuffer floatBuffer62222 = floatBuffer;
                                i5 = i42 + 1;
                                floatBuffer4 = floatBuffer62222;
                                list3 = list;
                                list4 = list2;
                                iArr5 = iArr;
                                f3 = f4;
                                length = i44;
                                size = UI_i9;
                                i33 = Ads_i8;
                                i27 = 6;
                                i23 = -1;
                                f17 = 1.0f;
                            }
                            FloatBuffer floatBuffer7 = floatBuffer4;
                            int i57 = i33;
                            float f49 = f3;
                            if (i6 != 0) {
                                return 0;
                            }
                            fArr4[0] = f22;
                            fArr4[1] = f23;
                            fArr4[2] = f20;
                            fArr4[3] = f21;
                            floatBuffer7.flip();
                            int i58 = this.ezDzCv6;
                            GLRender_iAknp iaknp = this.whjgU;
                            iaknp.getClass();
                            GLES20.glUseProgram(i58);
                            iaknp.f6rOkeW(0);
                            iaknp.getClass();
                            GLES20.glBindTexture(3553, i);
                            int i59 = this.QVd7WzeM;
                            iaknp.getClass();
                            GLES20.glUniform1i(i59, 0);
                            int i60 = 0;
                            while (i60 < 3) {
                                int i61 = iArr6[i60];
                                i60++;
                                iaknp.getClass();
                                GLES20.glUniform1i(i61, i60);
                            }
                            int i62 = 0;
                            for (int i63 = 3; i62 < i63; i63 = 3) {
                                int i64 = i62 + 1;
                                iaknp.f6rOkeW(i64);
                                int i65 = i57;
                                int i66 = i62 < i65 ? iArr3[i62] : 0;
                                iaknp.getClass();
                                GLES20.glBindTexture(3553, i66);
                                i62 = i64;
                                i57 = i65;
                            }
                            int i67 = i57;
                            int i68 = this.yzolvGg;
                            float f50 = i67 > 0 ? 1.0f : f49;
                            float f51 = i67 > 1 ? 1.0f : f49;
                            float f52 = i67 > 2 ? 1.0f : f49;
                            iaknp.getClass();
                            GLES20.glUniform3f(i68, f50, f51, f52);
                            boolean z3 = (dCBStKz == null || dCBStKz.f6rOkeW == 0) ? false : true;
                            iaknp.f6rOkeW(7);
                            if (z3) {
                                dCBStKz.getClass();
                                i7 = dCBStKz.f6rOkeW;
                            } else {
                                i7 = 0;
                            }
                            iaknp.getClass();
                            GLES20.glBindTexture(3553, i7);
                            int i69 = this.wZgCypW;
                            iaknp.getClass();
                            GLES20.glUniform1i(i69, 7);
                            iaknp.f6rOkeW(0);
                            int i70 = this.K9OlLG;
                            if (z3) {
                                f49 = 1.0f;
                            }
                            iaknp.getClass();
                            GLES20.glUniform1f(i70, f49);
                            int i71 = this.VqSO4Lt;
                            float f53 = dCBStKz != null ? dCBStKz.whjgU : 0.5f;
                            iaknp.getClass();
                            GLES20.glUniform1f(i71, f53);
                            int i72 = this.l844Z;
                            iaknp.getClass();
                            GLES20.glBindBuffer(34962, i72);
                            int i73 = i6 * 6;
                            int i74 = i6;
                            GLES20.glBufferData(34962, i74 * 408, floatBuffer7, 35040);
                            f6rOkeW(this.UgSSdblux, 4, 0);
                            f6rOkeW(this.HFMOOd6dn, 3, 4);
                            f6rOkeW(this.pCMOplmOO, 4, 7);
                            f6rOkeW(this.ADIKda, 4, 11);
                            f6rOkeW(this.AAWjF6fH, 2, 15);
                            iaknp.getClass();
                            GLES20.glEnable(3042);
                            iaknp.getClass();
                            GLES20.glBlendFunc(1, 771);
                            if (i41 <= 1) {
                                if (i41 == 1) {
                                    int i75 = iArr13[0];
                                    iaknp.getClass();
                                    GLES20.glBindTexture(3553, i75);
                                }
                                iaknp.getClass();
                                GLES20.glDrawArrays(4, 0, i73);
                            } else {
                                int i76 = 0;
                                while (i76 < i41) {
                                    int i77 = i76 == 0 ? 0 : iArr12[i76];
                                    int i78 = i76 + 1;
                                    int i79 = i78 < i41 ? iArr12[i78] : i74;
                                    if (i79 > i77) {
                                        int i80 = iArr13[i76];
                                        iaknp.getClass();
                                        GLES20.glBindTexture(3553, i80);
                                        iaknp.getClass();
                                        GLES20.glDrawArrays(4, i77 * 6, (i79 - i77) * 6);
                                    }
                                    i76 = i78;
                                }
                            }
                            EffectDef_uz.O6GpiiET(iaknp, this.UgSSdblux, this.HFMOOd6dn, this.pCMOplmOO, this.ADIKda, this.AAWjF6fH);
                            int i81 = 0;
                            while (i81 < i67) {
                                i81++;
                                iaknp.f6rOkeW(i81);
                                GLES20.glBindTexture(3553, 0);
                            }
                            iaknp.f6rOkeW(0);
                            return i74;
                        }
                        fArr15 = fArr5;
                        i4 = 0;
                    }
                }
                fArr5 = fArr15;
                fArr6 = fArr12;
                iArr2 = iArr9;
                iArr3 = iArr8;
                int[] iArr15 = new int[min];
                for (int i82 = 0; i82 < min; i82++) {
                    iArr15[i82] = i82;
                }
                iArr4 = iArr15;
                length = iArr4.length;
                float f202 = -3.4028235E38f;
                float f212 = -3.4028235E38f;
                float f222 = Float.MAX_VALUE;
                float f232 = Float.MAX_VALUE;
                i5 = 0;
                i6 = 0;
                int[] iArr112 = iArr4;
                int[] iArr122 = new int[4];
                int[] iArr132 = new int[4];
                int i402 = -1;
                int i412 = 0;
                while (i5 < length) {
                }
                FloatBuffer floatBuffer72 = floatBuffer4;
                int i572 = i33;
                float f492 = f3;
                if (i6 != 0) {
                }
            }
        }
        return 0;
    }
}
