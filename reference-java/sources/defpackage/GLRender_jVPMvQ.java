package defpackage;

import android.opengl.GLES20;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class GLRender_jVPMvQ implements XsWV7 {
    public int HFMOOd6dn;
    public int UgSSdblux;
    public final GLRender_iAknp ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public boolean l844Z;
    public final HashMap pCMOplmOO;
    public int ul9uLJUM;
    public final tw5kSC8X whjgU;

    public GLRender_jVPMvQ(GLRender_eiF65DCY eif65dcy, tw5kSC8X tw5ksc8x) {
        eif65dcy.getClass();
        tw5ksc8x.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = tw5ksc8x;
        this.ezDzCv6 = eif65dcy.f6rOkeW;
        this.HFMOOd6dn = -1;
        this.pCMOplmOO = new HashMap();
    }

    public static final float whjgU(Map map, ObpsH obpsH, String str) {
        Float f = (Float) map.get(str);
        if (f != null) {
            return f.floatValue();
        }
        uPO8W l844Z = obpsH.l844Z(str);
        Float valueOf = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
        return valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6;
    }

    public final int ezDzCv6(String str) {
        HashMap hashMap = this.pCMOplmOO;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = Integer.valueOf(this.f6rOkeW.l844Z(this.ul9uLJUM, str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }

    @Override // defpackage.XsWV7
    public final boolean f6rOkeW(pAIEn9G6 paien9g6) {
        Object qTFpCLH;
        int i;
        float[] fArr;
        float f = paien9g6.LyrUgTu;
        ixiNe ixine = paien9g6.UgSSdblux;
        int i2 = this.ul9uLJUM;
        char c = '\Ads_b';
        GLRender_iAknp iaknp = this.ezDzCv6;
        if (i2 == 0 || this.UgSSdblux == 0) {
            if (!this.l844Z) {
                tw5kSC8X tw5ksc8x = this.whjgU;
                GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
                if (i2 == 0) {
                    try {
                        qTFpCLH = Integer.valueOf(eif65dcy.whjgU("precision highp float;\n\nattribute vec2 aPos;        // NDC corner\n\nuniform mat4 uInvVP;        // inverse Ads_of the composition's 3D view-projection\nuniform vec3 uCamPos;       // the camera eye, GL world (y down, Ads_z = -AE Ads_z)\n\nvarying vec3 vRay;          // eye -> pixel, unnormalised, GL world\n\nvoid main() {\n    vec4 p = uInvVP * vec4(aPos, 0.0, 1.0);\n    vRay = p.xyz / p.w - uCamPos;\n    gl_Position = vec4(aPos, 0.0, 1.0);\n}", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\n\nuniform vec3 uOriginRel;    // the layer's anchor minus the eye, GL world\nuniform vec2 uComp;         // composition size in px\nuniform float uTime;        // seconds since the layer's in point\nuniform float uPixelAngle;  // radians per target pixel at the frame centre\n\nuniform float uHeight, uTilt, uOffsetX, uOffsetZ, uHorizonFade;\nuniform float uVisibleDistance, uFogDensity, uFogMode, uFogR, uFogG, uFogB;\nuniform float uAmplitude, uWavelength, uSpeed, uDirection, uSpread, uChoppiness;\nuniform float uDetailAmount, uDetailScale, uSeed;\nuniform float uRippleAmount, uRippleRate, uRippleSize;\nuniform float uZenithR, uZenithG, uZenithB, uHorizonR, uHorizonG, uHorizonB, uSkyCurve;\nuniform float uSunAzimuth, uSunElevation, uSunR, uSunG, uSunB, uSunSize, uSunGlow;\nuniform float uSpecular, uGlossiness;\nuniform float uWaterR, uWaterG, uWaterB, uDeepR, uDeepG, uDeepB;\nuniform float uFresnelBias, uFresnelPower, uReflectionStrength, uReflectionBlur;\nuniform float uTransparency, uBrightness, uOpacity;\n\nvarying vec3 vRay;\n\nconst float TAU = 6.2831853;\nconst float DEG = 0.0174532925;\n\nfloat hash1(float n) { return fract(sin(n) * 43758.5453); }\n\n// How much Ads_of a wave Ads_of wavenumber k survives a pixel footprint Ads_of fp px.\nfloat band(float k, float fp) { float x = 0.5 * k * fp; return exp(-x * x); }\n\n// Slope (Ads_dh/du, Ads_dh/dv) Ads_of the swell + detail waves at plane point s; `lost` Net_is the slope\n// the footprint filter removed, which the caller reads as roughness.\nvec2 surfaceSlope(vec2 s, float fp, out float lost) {\n    vec2 g = vec2(0.0);\n    lost = 0.0;\n    float sd = mod(uSeed, 997.0) * 1.37 + 0.5;\n    float p = 1.0 + 3.0 * clamp(uChoppiness, 0.0, 1.0);\n    float len = max(uWavelength, 1.0);\n    float t = uTime;\n    for (int i = 0; i < 8; i++) {\n        float fi = float(i);\n        float r = 0.55 + 0.9 * hash1(sd + fi * 3.71);\n        float ang = (uDirection + uSpread * (hash1(sd + fi * 7.13 + 1.9) - 0.5)) * DEG;\n        vec2 dir = vec2(sin(ang), cos(ang));\n        float k = TAU / (len * r);\n        float a = uAmplitude * 0.3 * r;\n        // Deep-water dispersion: a longer wave runs faster (speed ~ sqrt(wavelength)).\n        float ph = k * (dot(dir, s) - uSpeed * sqrt(r) * t) + TAU * hash1(sd + fi * 1.93 + 4.1);\n        // Choppiness: the profile 2*((1+sin)/2)^p - 1 has narrow crests, flat troughs.\n        float base = max(0.5 + 0.5 * sin(ph), 0.0001);\n        float slope = a * k * p * pow(base, p - 1.0) * cos(ph);\n        float f = band(k, fp);\n        g += f * slope * dir;\n        lost += (1.0 - f) * a * k;\n    }\n    float Net_ds = max(uDetailScale, 0.01);\n    float dAmp = uAmplitude * clamp(uDetailAmount, 0.0, 1.0) * Net_ds;\n    if (dAmp > 0.0) {\n        float dLen = len * Net_ds;\n        for (int i = 0; i < 8; i++) {\n            float fi = float(i);\n            float oct = i < 4 ? 1.0 : 0.5;\n            float r = (0.6 + 0.8 * hash1(sd + fi * 5.17 + 11.3)) * oct;\n            float ang = uDirection * DEG + TAU * hash1(sd + fi * 2.39 + 7.7);\n            vec2 dir = vec2(sin(ang), cos(ang));\n            float k = TAU / (dLen * r);\n            float a = dAmp * 0.35 * r;\n            float ph = k * (dot(dir, s) - uSpeed * sqrt(r * Net_ds) * t) + TAU * hash1(sd + fi * 4.33 + 2.2);\n            float f = band(k, fp);\n            g += f * a * k * cos(ph) * dir;\n            lost += (1.0 - f) * a * k;\n        }\n    }\n    return g;\n}\n\n// Ripple drops: one drop per cell (3 x Ripple Size), recurring Ripple Rate times a second\n// at a hashed spot, its ring sin(k(r - v*age)) * exp(-r/size) fading over its life. Only\n// the 2x2 cells around s can reach it (a ring Net_is cut off at half a cell).\nvec2 rippleSlope(vec2 s, float fp) {\n    vec2 g = vec2(0.0);\n    if (uRippleAmount <= 0.0) return g;\n    float size = max(uRippleSize, 1.0);\n    float cell = size * 3.0;\n    float rate = max(uRippleRate, 0.01);\n    float k = TAU / (size * 0.35);\n    float f = band(k, fp);\n    if (f < 0.002) return g;\n    float vel = max(0.6 * cell * rate, size * 1.5);\n    float sd = mod(uSeed, 997.0) * 0.91 + 3.0;\n    vec2 base = floor(s / cell - 0.5);\n    for (int j = 0; j < 4; j++) {\n        vec2 id = base + vec2(mod(float(j), 2.0), floor(float(j) * 0.5));\n        float cyc = uTime * rate + hash1(dot(id, vec2(12.9898, 78.233)) + sd);\n        float n = floor(cyc);\n        float u = cyc - n;\n        vec2 at = (id + 0.25 + 0.5 * vec2(\n            hash1(dot(id, vec2(39.3, 11.7)) + n * 1.31 + sd),\n            hash1(dot(id, vec2(26.1, 93.9)) + n * 2.17 + sd))) * cell;\n        vec2 dv = s - at;\n        float r = length(dv);\n        float front = vel * u / rate;\n        if (r >= front || r < 0.001) continue;\n        float life = 1.0 - u;\n        float env = exp(-r / (1.5 * size)) * life * life\n            * (1.0 - smoothstep(0.35 * cell, 0.5 * cell, r))\n            * (1.0 - smoothstep(front - 2.0 / k, front, r));\n        g += (uRippleAmount * 2.5 * env * cos(k * (r - front))) * (dv / r);\n    }\n    return g * f;\n}\n\nvec3 sunDir() {\n    float az = uSunAzimuth * DEG;\n    float el = uSunElevation * DEG;\n    // Azimuth 0 = straight into the scene (-Ads_z), positive to the right; y Net_is down.\n    return vec3(cos(el) * sin(az), -sin(el), -cos(el) * cos(az));\n}\n\nvec3 skyColor(vec3 R, vec3 L, float widen) {\n    vec3 zen = vec3(uZenithR, uZenithG, uZenithB);\n    vec3 hor = vec3(uHorizonR, uHorizonG, uHorizonB);\n    float elev = clamp(-R.y, 0.0, 1.0);\n    vec3 col = mix(hor, zen, pow(elev, max(uSkyCurve, 0.01)));\n    float cs = dot(R, L);\n    float size = max(uSunSize * DEG, 0.0005) + widen;\n    float disc = smoothstep(cos(size * 1.25 + 0.002), cos(size), cs);\n    float c0 = max(cs, 0.0);\n    float glow = uSunGlow * (0.25 * pow(c0, 6.0) + 0.75 * pow(c0, 90.0 / (1.0 + 30.0 * widen)));\n    float Ads_up = smoothstep(-0.1, 0.02, -L.y);\n    return col + vec3(uSunR, uSunG, uSunB) * (3.0 * disc + glow) * Ads_up;\n}\n\nvoid main() {\n    float tl = uTilt * DEG;\n    vec3 N = vec3(0.0, -cos(tl), sin(tl));      // Ads_up, away from the water\n    vec3 B = vec3(0.0, -sin(tl), -cos(tl));     // along the floor, into the scene\n    vec3 T = vec3(1.0, 0.0, 0.0);\n    vec3 P0 = uOriginRel + vec3(0.0, uHeight * 0.01 * uComp.y, 0.0);\n    float side = dot(P0, N);                    // < 0: the eye Net_is above the water\n    vec3 d = vRay;\n    float dn = dot(d, N);\n    if (side >= 0.0 || dn >= 0.0) discard;      // under the water, or at / above the horizon\n    float len = length(d);\n    vec3 vdir = d / len;\n    float cosv = -dn / len;                     // sine Ads_of the angle below the horizon\n    float dist = min(side / dn * len, 1.0e7);\n    vec3 local = vdir * dist - P0;\n    vec2 s = vec2(dot(local, T) + uOffsetX, dot(local, B) + uOffsetZ);\n    float fp = dist * uPixelAngle / sqrt(max(cosv, 0.003));\n\n    float lost;\n    vec2 g = surfaceSlope(s, fp, lost) + rippleSlope(s, fp);\n    vec3 tilt = g.x * T + g.y * B;\n    vec3 n = normalize(N - tilt);\n    float blur = clamp(uReflectionBlur, 0.0, 1.0);\n    vec3 Ads_nr = normalize(N - (1.0 - 0.85 * blur) * tilt);\n    float rough = clamp(lost * 2.0, 0.0, 1.0);\n\n    vec3 R = reflect(vdir, Ads_nr);\n    float under = dot(R, N);\n    if (under < 0.0) R = normalize(R - under * N + 0.001 * N);\n    vec3 L = sunDir();\n    vec3 refl = skyColor(R, L, 0.15 * blur + 0.05 * rough) * uReflectionStrength;\n\n    float gloss = max(uGlossiness, 1.0) / (1.0 + 20.0 * blur + 8.0 * rough);\n    float Ads_up = smoothstep(-0.1, 0.02, -L.y);\n    float spec = uSpecular * pow(max(dot(reflect(vdir, n), L), 0.0), gloss) * Ads_up;\n\n    float cosn = clamp(dot(-vdir, n), 0.0, 1.0);\n    float F = clamp(uFresnelBias + (1.0 - uFresnelBias) * pow(1.0 - cosn, max(uFresnelPower, 0.01)), 0.0, 1.0);\n    vec3 body = mix(vec3(uWaterR, uWaterG, uWaterB), vec3(uDeepR, uDeepG, uDeepB), clamp(1.0 - cosv, 0.0, 1.0));\n    float ab = 1.0 - clamp(uTransparency, 0.0, 1.0);\n    vec3 rgb = body * ab * (1.0 - F) + refl * F + vec3(uSunR, uSunG, uSunB) * spec;\n    float a = ab + (1.0 - ab) * clamp(F * uReflectionStrength, 0.0, 1.0);\n    rgb = clamp(rgb * max(uBrightness, 0.0), 0.0, 1.0);\n    // Premultiplied: light on a see-through surface still raises its coverage.\n    a = clamp(max(a, max(rgb.r, max(rgb.g, rgb.Ads_b))), 0.0, 1.0);\n\n    float vd = max(uVisibleDistance, 1.0);\n    // Squared exponential: the near water stays clear, the far water thickens.\n    float fx = max(uFogDensity, 0.0) * 3.0 * dist / vd;\n    float fog = 1.0 - exp(-fx * fx);\n    fog = max(fog, smoothstep(0.8 * vd, vd, dist));\n    if (uFogMode < 0.5) {\n        rgb *= 1.0 - fog;\n        a *= 1.0 - fog;\n    } else {\n        rgb = mix(rgb, vec3(uFogR, uFogG, uFogB), fog);\n        a = mix(a, 1.0, fog);\n    }\n    float Ads_hf = sin(clamp(uHorizonFade, 0.0, 89.0) * DEG);\n    float fade = Ads_hf > 0.0001 ? smoothstep(0.0, Ads_hf, cosv) : 1.0;\n    gl_FragColor = vec4(rgb, a) * (clamp(uOpacity, 0.0, 1.0) * fade);\n}"));
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                        tw5ksc8x.getClass();
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = 0;
                    }
                    int intValue = ((Number) qTFpCLH).intValue();
                    this.ul9uLJUM = intValue;
                    if (intValue == 0) {
                        this.l844Z = true;
                    } else {
                        eif65dcy.getClass();
                        int glGetAttribLocation = GLES20.glGetAttribLocation(intValue, "aPos");
                        this.HFMOOd6dn = glGetAttribLocation;
                        if (glGetAttribLocation < 0) {
                            this.l844Z = true;
                        }
                    }
                }
                FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
                FloatBuffer ezDzCv6 = GLRender_yePm35I.ezDzCv6(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
                int[] iArr = new int[1];
                eif65dcy.getClass();
                GLES20.glGenBuffers(1, iArr, 0);
                int i3 = iArr[0];
                if (i3 == 0) {
                    i = 0;
                } else {
                    iaknp.getClass();
                    GLES20.glBindBuffer(34962, i3);
                    GLES20.glBufferData(34962, 32, ezDzCv6, 35044);
                    GLES20.glBindBuffer(34962, 0);
                    i = iArr[0];
                }
                this.UgSSdblux = i;
                if (i == 0) {
                    tw5ksc8x.getClass();
                    this.l844Z = true;
                }
            }
            return false;
        }
        ObpsH obpsH = paien9g6.f6rOkeW;
        Map map = paien9g6.whjgU;
        if (whjgU(map, obpsH, "showSource") >= 0.5f) {
            paien9g6.efpUr.f6rOkeW();
        }
        float whjgU = whjgU(map, obpsH, "opacity") * paien9g6.VqSO4Lt;
        if (whjgU <= TimelineKeyframeEngine.ezDzCv6) {
            return true;
        }
        if (paien9g6.ul9uLJUM.length < 16) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return false;
        }
        double[] dArr = new double[16];
        int i4 = 0;
        while (i4 < 16) {
            dArr[i4] = r12[i4];
            i4++;
            c = c;
            iaknp = iaknp;
        }
        char c2 = c;
        GLRender_iAknp iaknp2 = iaknp;
        double d = dArr[5];
        double d2 = dArr[10];
        double d3 = dArr[15];
        double d4 = dArr[11];
        double d5 = dArr[14];
        double d6 = dArr[9];
        double d7 = dArr[6];
        double d8 = dArr[7];
        double f6rOkeW = x81uH1X.f6rOkeW(d6, d8, d5, (((d * d2) * d3) - ((d * d4) * d5)) - ((d6 * d7) * d3));
        double Ads_d9 = dArr[13];
        double f6rOkeW2 = x81uH1X.f6rOkeW(Ads_d9, d7, d4, f6rOkeW) - ((Ads_d9 * d8) * d2);
        double Graphics_d10 = dArr[4];
        double UI_d11 = -Graphics_d10;
        double d12 = Graphics_d10 * d4;
        double d13 = dArr[c2];
        double d14 = d13 * d7;
        double d15 = d13 * d8;
        double d16 = ((d14 * d3) + ((d12 * d5) + ((UI_d11 * d2) * d3))) - (d15 * d5);
        double d17 = dArr[12];
        double d18 = d17 * d7;
        double d19 = d17 * d8;
        double d20 = (d19 * d2) + (d16 - (d18 * d4));
        double d21 = d13 * d;
        double UI_d22 = d17 * d;
        double d23 = ((UI_d22 * d4) + ((d15 * Ads_d9) + ((((Graphics_d10 * d6) * d3) - (d12 * Ads_d9)) - (d21 * d3)))) - (d19 * d6);
        double f6rOkeW3 = (d18 * d6) + ((((d21 * d5) + x81uH1X.f6rOkeW(Graphics_d10, d2, Ads_d9, (UI_d11 * d6) * d5)) - (d14 * Ads_d9)) - (UI_d22 * d2));
        double d24 = dArr[1];
        double d25 = -d24;
        double f6rOkeW4 = x81uH1X.f6rOkeW(d24, d4, d5, d25 * d2 * d3);
        double d26 = dArr[2];
        double d27 = d6 * d26;
        double d28 = dArr[3];
        double d29 = d6 * d28;
        double d30 = Ads_d9 * d26;
        double d31 = Ads_d9 * d28;
        double d32 = (d31 * d2) + ((((d27 * d3) + f6rOkeW4) - (d29 * d5)) - (d30 * d4));
        double d33 = dArr[0];
        double d34 = d33 * d2;
        double d35 = d33 * d4;
        double d36 = d13 * d26;
        double d37 = d13 * d28;
        double d38 = d17 * d26;
        double d39 = d17 * d28;
        double d40 = ((d38 * d4) + ((d37 * d5) + (((d34 * d3) - (d35 * d5)) - (d36 * d3)))) - (d39 * d2);
        double d41 = -d33;
        double d42 = d13 * d24;
        double d43 = d17 * d24;
        double d44 = (d39 * d6) + ((((d42 * d3) + ((d35 * Ads_d9) + ((d41 * d6) * d3))) - (d37 * Ads_d9)) - (d43 * d4));
        double d45 = ((d43 * d2) + ((d36 * Ads_d9) + ((((d33 * d6) * d5) - (d34 * Ads_d9)) - (d42 * d5)))) - (d38 * d6);
        double d46 = d24 * d8;
        double d47 = d * d26;
        double d48 = d * d28;
        double d49 = ((d30 * d8) + ((d48 * d5) + ((((d24 * d7) * d3) - (d46 * d5)) - (d47 * d3)))) - (d31 * d7);
        double UI_d50 = d33 * d8;
        double d51 = Graphics_d10 * d26;
        double MediaCodec_d52 = Graphics_d10 * d28;
        double d53 = (d39 * d7) + ((((d51 * d3) + ((UI_d50 * d5) + ((d41 * d7) * d3))) - (MediaCodec_d52 * d5)) - (d38 * d8));
        double d54 = d33 * d;
        double d55 = Graphics_d10 * d24;
        double d56 = ((d43 * d8) + ((MediaCodec_d52 * Ads_d9) + (((d54 * d3) - (UI_d50 * Ads_d9)) - (d3 * d55)))) - (d39 * d);
        double d57 = d41 * d;
        double d58 = d33 * d7;
        double d59 = (d38 * d) + ((((d55 * d5) + ((d58 * Ads_d9) + (d57 * d5))) - (Ads_d9 * d51)) - (d43 * d7));
        double UI_d60 = (d29 * d7) + ((((d47 * d4) + ((d46 * d2) + ((d25 * d7) * d4))) - (d48 * d2)) - (d27 * d8));
        double d61 = ((d36 * d8) + ((MediaCodec_d52 * d2) + (((d58 * d4) - (UI_d50 * d2)) - (d51 * d4)))) - (d37 * d7);
        double d62 = (d37 * d) + ((((d4 * d55) + ((UI_d50 * d6) + (d57 * d4))) - (MediaCodec_d52 * d6)) - (d8 * d42));
        double[] dArr2 = new double[16];
        dArr2[0] = f6rOkeW2;
        dArr2[1] = d32;
        dArr2[2] = d49;
        dArr2[3] = UI_d60;
        dArr2[4] = d20;
        dArr2[5] = d40;
        dArr2[6] = d53;
        dArr2[7] = d61;
        dArr2[c2] = d23;
        dArr2[9] = d44;
        dArr2[10] = d56;
        dArr2[11] = d62;
        dArr2[12] = f6rOkeW3;
        dArr2[13] = d45;
        dArr2[14] = d59;
        dArr2[15] = ((d42 * d7) + ((d51 * d6) + (((d54 * d2) - (d58 * d6)) - (d55 * d2)))) - (d36 * d);
        double d63 = (d28 * dArr2[12]) + (d26 * dArr2[c2]) + (dArr2[4] * d24) + (d33 * dArr2[0]);
        if (d63 == 0.0d || Double.isNaN(d63) || Double.isInfinite(d63)) {
            fArr = null;
        } else {
            double d64 = 1.0d / d63;
            fArr = new float[16];
            int i5 = 0;
            for (int i6 = 16; i5 < i6; i6 = 16) {
                fArr[i5] = (float) (dArr2[i5] * d64);
                i5++;
            }
        }
        if (fArr == null) {
            return true;
        }
        double d65 = fArr[11];
        float[] fArr2 = Math.abs(d65) < 1.0E-12d ? null : new float[]{(float) (fArr[c2] / d65), (float) (fArr[9] / d65), (float) (fArr[10] / d65)};
        if (fArr2 == null) {
            ixine.getClass();
            fArr2 = new float[]{ixine.f6rOkeW, ixine.whjgU, ((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) - ixine.ezDzCv6};
        }
        int i7 = this.ul9uLJUM;
        iaknp2.getClass();
        GLES20.glUseProgram(i7);
        for (uPO8W upo8w : obpsH.ul9uLJUM) {
            int ezDzCv62 = ezDzCv6(upo8w.K9OlLG);
            if (ezDzCv62 >= 0) {
                Float f2 = (Float) map.get(upo8w.f6rOkeW);
                float floatValue = f2 != null ? f2.floatValue() : upo8w.ezDzCv6;
                iaknp2.getClass();
                GLES20.glUniform1f(ezDzCv62, floatValue);
            }
        }
        int ezDzCv63 = ezDzCv6("uOpacity");
        if (ezDzCv63 >= 0) {
            iaknp2.getClass();
            GLES20.glUniform1f(ezDzCv63, whjgU);
        }
        int ezDzCv64 = ezDzCv6("uInvVP");
        iaknp2.getClass();
        GLES20.glUniformMatrix4fv(ezDzCv64, 1, false, fArr, 0);
        int ezDzCv65 = ezDzCv6("uCamPos");
        float f3 = fArr2[0];
        float f4 = fArr2[1];
        float f5 = fArr2[2];
        iaknp2.getClass();
        GLES20.glUniform3f(ezDzCv65, f3, f4, f5);
        int ezDzCv66 = ezDzCv6("uOriginRel");
        float f6 = paien9g6.HFMOOd6dn - fArr2[0];
        float UI_f7 = paien9g6.pCMOplmOO - fArr2[1];
        float f8 = (-paien9g6.ADIKda) - fArr2[2];
        iaknp2.getClass();
        GLES20.glUniform3f(ezDzCv66, f6, UI_f7, f8);
        int ezDzCv67 = ezDzCv6("uComp");
        float Ads_f9 = paien9g6.yzolvGg;
        iaknp2.getClass();
        GLES20.glUniform2f(ezDzCv67, Ads_f9, f);
        float f10 = paien9g6.wZgCypW;
        int ezDzCv68 = ezDzCv6("uTime");
        if (ezDzCv68 >= 0) {
            iaknp2.getClass();
            GLES20.glUniform1f(ezDzCv68, f10);
        }
        int Ads_i8 = paien9g6.O6GpiiET;
        ixine.getClass();
        double tan = Math.tan(((((float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(20.0d)) / EffectDef_p54LN8d.j8bBm6Bc(ixine.HFMOOd6dn, 0.05f, 20.0f))) * 2.0d)) * 3.141592653589793d) / 180.0d) / 2.0d) * 2.0d;
        if (Ads_i8 < 1) {
            Ads_i8 = 1;
        }
        float f11 = (float) (tan / Ads_i8);
        int ezDzCv69 = ezDzCv6("uPixelAngle");
        if (ezDzCv69 >= 0) {
            iaknp2.getClass();
            GLES20.glUniform1f(ezDzCv69, f11);
        }
        iaknp2.getClass();
        GLES20.glDisable(2929);
        iaknp2.getClass();
        GLES20.glEnable(3042);
        iaknp2.getClass();
        GLES20.glBlendFunc(1, 771);
        int UI_i9 = this.UgSSdblux;
        iaknp2.getClass();
        GLES20.glBindBuffer(34962, UI_i9);
        int i10 = this.HFMOOd6dn;
        iaknp2.getClass();
        GLES20.glEnableVertexAttribArray(i10);
        int i11 = this.HFMOOd6dn;
        iaknp2.getClass();
        GLES20.glVertexAttribPointer(i11, 2, 5126, false, 0, 0);
        iaknp2.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        EffectDef_uz.O6GpiiET(iaknp2, this.HFMOOd6dn);
        GLES20.glBlendFunc(1, 771);
        iaknp2.f6rOkeW(0);
        return true;
    }

    @Override // defpackage.XsWV7
    public final void release() {
        int i = this.ul9uLJUM;
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        if (i != 0) {
            eif65dcy.getClass();
            GLES20.glDeleteProgram(i);
        }
        int i2 = this.UgSSdblux;
        if (i2 != 0) {
            eif65dcy.getClass();
            GLES20.glDeleteBuffers(1, new int[]{i2}, 0);
        }
        this.ul9uLJUM = 0;
        this.UgSSdblux = 0;
        this.HFMOOd6dn = -1;
        this.pCMOplmOO.clear();
        this.l844Z = false;
    }
}
