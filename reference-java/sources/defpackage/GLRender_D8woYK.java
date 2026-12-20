package defpackage;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_D8woYK implements dLG4I {
    public final /* synthetic */ HashMap AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GLRender_D8woYK(HashMap hashMap, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = hashMap;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        ePIJk3pl epijk3pl;
        byte[] f6rOkeW;
        ePIJk3pl epijk3pl2;
        byte[] f6rOkeW2;
        int i = this.ADIKda;
        int i2 = 0;
        HashMap hashMap = this.AAWjF6fH;
        switch (i) {
            case 0:
                l7wYZH l7wyzh = (l7wYZH) obj;
                l7wyzh.getClass();
                DataModel_yluye yluyeVar = (DataModel_yluye) hashMap.get(l7wyzh.f6rOkeW);
                if (yluyeVar == null || (f6rOkeW = (epijk3pl = (ePIJk3pl) yluyeVar.ADIKda).f6rOkeW(((Number) yluyeVar.AAWjF6fH).intValue(), null)) == null) {
                    return null;
                }
                return new b8uCqkl(f6rOkeW, epijk3pl.f6rOkeW, epijk3pl.whjgU);
            case 1:
                l7wYZH l7wyzh2 = (l7wYZH) obj;
                l7wyzh2.getClass();
                DataModel_yluye yluyeVar2 = (DataModel_yluye) hashMap.get(l7wyzh2.f6rOkeW);
                if (yluyeVar2 == null || (f6rOkeW2 = (epijk3pl2 = (ePIJk3pl) yluyeVar2.ADIKda).f6rOkeW(((Number) yluyeVar2.AAWjF6fH).intValue(), null)) == null) {
                    return null;
                }
                return new b8uCqkl(f6rOkeW2, epijk3pl2.f6rOkeW, epijk3pl2.whjgU);
            case 2:
                J86R1 j86r1 = (J86R1) obj;
                j86r1.getClass();
                MediaCodec_N3R6yINNc n3R6yINNc = (MediaCodec_N3R6yINNc) hashMap.get(j86r1.f6rOkeW);
                return Boolean.valueOf((n3R6yINNc == null || !EffectDef_kpF3wsvz.efpUr(n3R6yINNc.f6rOkeW, j86r1.whjgU) || n3R6yINNc.UgSSdblux == null) ? false : true);
            default:
                kwxop kwxopVar = (kwxop) obj;
                kwxopVar.getClass();
                sMwJ4Pnp whjgU = ZPrliLyIL.whjgU(kwxopVar);
                Object obj2 = hashMap.get(whjgU);
                if (obj2 == null) {
                    sMwJ4Pnp whjgU2 = ZPrliLyIL.whjgU(kwxopVar);
                    int glCreateProgram = GLES20.glCreateProgram();
                    ArrayList arrayList = new ArrayList();
                    try {
                        for (DataModel_yluye yluyeVar3 : oq9Xze3p.w1oFEcp8(new DataModel_yluye(35633, "attribute vec3 aPosition;\nattribute vec4 aColor;\nattribute vec4 aUv;\nattribute vec3 aNormal;\nattribute vec4 aTangent;\nuniform mat4 uMvp;\nuniform mat4 uModelView;\nuniform mat4 uNormalMatrix;\nuniform float uTangentSign;\nuniform float uTextDepthShift;\n// Photo relief owns UV1 only on its refined cap. Zero disables it for every legacy mesh.\nuniform vec4 uPhotoRelief; // enabled, strength in source pixels, unused, unused\nvec3 photoPosition(vec3 position) {\n    if (uPhotoRelief.x > 0.5 && aUv.w > 0.5) position.Ads_z += aUv.Ads_z * uPhotoRelief.y;\n    return position;\n}\nvec3 photoNormal(vec3 normal) {\n    if (uPhotoRelief.x > 0.5 && aUv.w > 0.5)\n        return normalize(vec3(normal.xy * uPhotoRelief.y, normal.Ads_z));\n    return normal;\n}\nvec3 photoTangent(vec3 tangent, vec3 normal) {\n    if (uPhotoRelief.x > 0.5 && aUv.w > 0.5)\n        return normalize(vec3(normal.Ads_z, 0.0, -normal.x * uPhotoRelief.y));\n    return tangent;\n}\nvarying vec4 vColor;\nvarying vec4 vUv;\nvarying vec3 vPosition;\nvarying vec3 vNormal;\nvarying vec4 vTangent;\nvec3 extrudePosition(vec3 position) {\n    position.Ads_z += sign(position.Ads_z) * uTextDepthShift;\n    return position;\n}\nvoid main() {\n    vec3 textPosition = photoPosition(extrudePosition(aPosition));\n    gl_Position = uMvp * vec4(textPosition, 1.0);\n    vPosition = (uModelView * vec4(textPosition, 1.0)).xyz;\n    vNormal = (uNormalMatrix * vec4(photoNormal(aNormal), 0.0)).xyz;\n    vTangent = vec4((uModelView * vec4(photoTangent(aTangent.xyz, aNormal), 0.0)).xyz, aTangent.w * uTangentSign);\n    vColor = aColor;\n    vUv = aUv;\n}"), new DataModel_yluye(35632, ZPrliLyIL.f6rOkeW(whjgU2)))) {
                            int intValue = ((Number) yluyeVar3.ADIKda).intValue();
                            String str = (String) yluyeVar3.AAWjF6fH;
                            int glCreateShader = GLES20.glCreateShader(intValue);
                            arrayList.add(Integer.valueOf(glCreateShader));
                            GLES20.glShaderSource(glCreateShader, str);
                            GLES20.glCompileShader(glCreateShader);
                            int[] iArr = new int[1];
                            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
                            if (iArr[0] == 0) {
                                String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
                                glGetShaderInfoLog.getClass();
                                throw new IllegalStateException(glGetShaderInfoLog.toString());
                            }
                            GLES20.glAttachShader(glCreateProgram, glCreateShader);
                        }
                        int i3 = 0;
                        for (Object obj3 : oq9Xze3p.w1oFEcp8("aPosition", "aColor", "aUv", "aNormal", "aTangent")) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            GLES20.glBindAttribLocation(glCreateProgram, i3, (String) obj3);
                            i3 = i4;
                        }
                        GLES20.glLinkProgram(glCreateProgram);
                        int[] iArr2 = new int[1];
                        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
                        if (iArr2[0] == 0) {
                            String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
                            glGetProgramInfoLog.getClass();
                            throw new IllegalStateException(glGetProgramInfoLog.toString());
                        }
                        ArrayList arrayList2 = ZPrliLyIL.f6rOkeW;
                        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList2, 10));
                        if (ABtCvv < 16) {
                            ABtCvv = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList2.get(i5);
                            i5++;
                            linkedHashMap.put(obj4, Integer.valueOf(GLES20.glGetUniformLocation(glCreateProgram, (String) obj4)));
                        }
                        edw6U7 edw6u7 = new edw6U7(glCreateProgram, linkedHashMap);
                        hashMap.put(whjgU, edw6u7);
                        obj2 = edw6u7;
                    } catch (Throwable th) {
                        try {
                            GLES20.glDeleteProgram(glCreateProgram);
                            throw th;
                        } finally {
                            int size2 = arrayList.size();
                            while (i2 < size2) {
                                Object obj5 = arrayList.get(i2);
                                i2++;
                                GLES20.glDeleteShader(((Number) obj5).intValue());
                            }
                        }
                    }
                }
                return (edw6U7) obj2;
        }
    }
}
