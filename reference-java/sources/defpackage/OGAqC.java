package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class OGAqC {
    public static final List f6rOkeW;

    static {
        aEscxe1F aescxe1f = aEscxe1F.f6rOkeW;
        rNQUL1DZ rnqul1dz = rNQUL1DZ.TEMPORAL;
        ObpsH obpsH = new ObpsH("posterize_time", "Posterize Time", "Gerak", Timeline_xc1.LjzdkTaiR(uPO8W.f6rOkeW(aEscxe1F.pCMOplmOO(aescxe1f, "frameRate", "Frame Rate", 24.0f, 0.1f, 240.0f, null, 96), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, null, null, 31743)), Timeline_xc1.LjzdkTaiR(new Rq51cP("\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n        varying vec2 vTex;\n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize, uSrcTexelSize, uCompSize;\n        vec4 readUv(vec2 p) {\n            if (p.x<0.0 || p.y<0.0 || p.x>1.0 || p.y>1.0) return vec4(0.0);\n            return texture2D(uTexture,clamp(p,0.5*uSrcTexelSize,1.0-0.5*uSrcTexelSize));\n        }\n        vec3 straight(vec4 c) { return c.a>0.00001 ? c.rgb/c.a : vec3(0.0); }\n        float luma(vec3 c) { return dot(c,vec3(0.2126,0.7152,0.0722)); }\n        float hash(vec2 p) { return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453); }\n        float noise(vec2 p) {\n            vec2 i=floor(p),f=fract(p); f=f*f*(3.0-2.0*f);\n            return mix(mix(hash(i),hash(i+vec2(1,0)),f.x),\n                       mix(hash(i+vec2(0,1)),hash(i+vec2(1,1)),f.x),f.y);\n        }\n    void main(){gl_FragColor=texture2D(uTexture,vTex);}", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, v9PYFr2V.rj2oTU("frameRate", 4.0f), null, TimelineKeyframeEngine.ezDzCv6, new wJmQWKH(24, 1600, new KdoVZ(24), 4), null, null, null, null, null, null, rnqul1dz, null, null, null, 0, null, null, null, 134085536);
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new uPO8W("time", "Echo Time (seconds)", -0.033f, -10.0f, 10.0f, 1000.0f, null, null, null, 3, false, null, false, null, null, 32192), aEscxe1F.pCMOplmOO(aescxe1f, "count", "Number Ads_of Echoes", 1.0f, TimelineKeyframeEngine.ezDzCv6, 32.0f, null, 32), aEscxe1F.pCMOplmOO(aescxe1f, "intensity", "Starting Intensity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, null, 96), aEscxe1F.pCMOplmOO(aescxe1f, "decay", "Decay", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, null, 96), Graphics_eUIIUBuip.rj2oTU("operator", "Echo Operator", oq9Xze3p.w1oFEcp8("Add", "Maximum", "Minimum", "Screen", "Composite In Back", "Composite In Front", "Blend"), 0, null, 24));
        DataModel_yluye yluyeVar = new DataModel_yluye("time", Float.valueOf(-0.1f));
        Float valueOf = Float.valueOf(5.0f);
        f6rOkeW = oq9Xze3p.w1oFEcp8(obpsH, new ObpsH("echo", "Echo", "Gerak", w1oFEcp8, Timeline_xc1.LjzdkTaiR(new Rq51cP("\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n        varying vec2 vTex;\n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize, uSrcTexelSize, uCompSize;\n        vec4 readUv(vec2 p) {\n            if (p.x<0.0 || p.y<0.0 || p.x>1.0 || p.y>1.0) return vec4(0.0);\n            return texture2D(uTexture,clamp(p,0.5*uSrcTexelSize,1.0-0.5*uSrcTexelSize));\n        }\n        vec3 straight(vec4 c) { return c.a>0.00001 ? c.rgb/c.a : vec3(0.0); }\n        float luma(vec3 c) { return dot(c,vec3(0.2126,0.7152,0.0722)); }\n        float hash(vec2 p) { return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453); }\n        float noise(vec2 p) {\n            vec2 i=floor(p),f=fract(p); f=f*f*(3.0-2.0*f);\n            return mix(mix(hash(i),hash(i+vec2(1,0)),f.x),\n                       mix(hash(i+vec2(0,1)),hash(i+vec2(1,1)),f.x),f.y);\n        }\n    \n        uniform sampler2D uTemporalFrame;\n        uniform float uTemporalWeight,uTemporalFirst,uTemporalNorm,uOperator;\n        void main() {\n            vec4 a=texture2D(uTexture,vTex),Ads_b=texture2D(uTemporalFrame,vTex)*uTemporalWeight;\n            if(uTemporalFirst>0.5) {gl_FragColor=Ads_b;return;}\n            vec4 result;\n            if(uOperator<0.5) result=a+Ads_b;\n            else if(uOperator<1.5)result=max(a,Ads_b);\n            else if(uOperator<2.5)result=min(a,Ads_b);\n            else if(uOperator<3.5)result=a+Ads_b-a*Ads_b;\n            else if(uOperator<4.5)result=Ads_b+a*(1.0-Ads_b.a);\n            else if(uOperator<5.5)result=a+Ads_b*(1.0-a.a);\n            // Blend averages the intensity-scaled echoes, including transparent frames.\n            else result=(a*uTemporalNorm+Ads_b)/max(uTemporalNorm+1.0,1.0);\n            result.a=clamp(result.a,0.0,1.0);result.rgb=clamp(result.rgb,0.0,result.a);\n            gl_FragColor=result;\n        }\n        ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(yluyeVar, new DataModel_yluye("count", valueOf), new DataModel_yluye("decay", Float.valueOf(0.7f)), new DataModel_yluye("operator", valueOf)), null, TimelineKeyframeEngine.ezDzCv6, new wJmQWKH(24, 1600, new KdoVZ(25), 4), null, null, null, null, null, null, rnqul1dz, null, null, null, 0, null, null, null, 134085536));
    }

    public static long HFMOOd6dn(float f, long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            j3 = 0;
        }
        return (long) Math.floor(((j3 + 0.999d) * f) / 1000.0d);
    }

    public static long UgSSdblux(long j, long j2, float f, int i) {
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 1, 240);
        long ezDzCv6 = ezDzCv6(j, j2, f, Nz1TwXGk);
        if (ezDzCv6 >= ((long) Math.floor(((j + 0.999d) * Nz1TwXGk) / 1000.0d))) {
            return j;
        }
        return (long) Math.floor(((ezDzCv6 * 1000.0d) / (Nz1TwXGk >= 1 ? Nz1TwXGk : 1)) + 0.5d);
    }

    public static long ezDzCv6(long j, long j2, float f, int i) {
        double d;
        long j3 = j2;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 1, 240);
        float j8bBm6Bc = Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, 0.1f, 240.0f) : 24.0f;
        long HFMOOd6dn = HFMOOd6dn(j8bBm6Bc, j, j3);
        double d2 = Nz1TwXGk;
        long ceil = (long) Math.ceil((((((HFMOOd6dn * 1000.0d) / j8bBm6Bc) + j3) - 0.999d) * d2) / 1000.0d);
        while (true) {
            d = d2;
            if (ceil <= 0 || !ul9uLJUM(Nz1TwXGk, j3, j8bBm6Bc, HFMOOd6dn, ceil - 1)) {
                break;
            }
            ceil--;
            j3 = j2;
            d2 = d;
        }
        while (true) {
            long j4 = ceil;
            if (ul9uLJUM(Nz1TwXGk, j2, j8bBm6Bc, HFMOOd6dn, j4)) {
                return Math.min((long) Math.floor(((j + 0.999d) * d) / 1000.0d), j4);
            }
            ceil = j4 + 1;
        }
    }

    public static ArrayList f6rOkeW(long j, Map map) {
        map.getClass();
        Float f = (Float) map.get("count");
        float floatValue = f != null ? f.floatValue() : 1.0f;
        int Nz1TwXGk = Math.abs(floatValue) <= Float.MAX_VALUE ? EffectDef_p54LN8d.Nz1TwXGk((int) floatValue, 0, 32) : 1;
        Float f2 = (Float) map.get("time");
        float floatValue2 = f2 != null ? f2.floatValue() : -0.033f;
        float j8bBm6Bc = Math.abs(floatValue2) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(floatValue2, -10.0f, 10.0f) : -0.033f;
        Float f3 = (Float) map.get("intensity");
        float floatValue3 = f3 != null ? f3.floatValue() : 1.0f;
        float j8bBm6Bc2 = Math.abs(floatValue3) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(floatValue3, TimelineKeyframeEngine.ezDzCv6, 10.0f) : 1.0f;
        Float f4 = (Float) map.get("decay");
        float floatValue4 = f4 != null ? f4.floatValue() : 0.5f;
        float j8bBm6Bc3 = Math.abs(floatValue4) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(floatValue4, TimelineKeyframeEngine.ezDzCv6, 1.0f) : 0.5f;
        yLL1s yll1s = new yLL1s(0, Nz1TwXGk, 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
        Iterator it = yll1s.iterator();
        while (true) {
            if (!((vga4y9f) it).QVd7WzeM) {
                return arrayList;
            }
            DataModel_yluye yluyeVar = new DataModel_yluye(Long.valueOf(ModelVideoImportPipeline.RJNeFuOXC(r1.nextInt() * j8bBm6Bc * 1000.0d) + j), Float.valueOf(j8bBm6Bc2));
            j8bBm6Bc2 *= j8bBm6Bc3;
            arrayList.add(yluyeVar);
        }
    }

    public static long l844Z(float f, long j, long j2) {
        return j2 + ((long) Math.floor(((HFMOOd6dn(r2, j, j2) / (Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, 0.1f, 240.0f) : 24.0f)) * 1000.0d) + 1.0E-6d));
    }

    public static final boolean ul9uLJUM(int i, long j, float f, long j2, long j3) {
        double d = j3 * 1000.0d;
        if (i < 1) {
            i = 1;
        }
        long floor = (long) Math.floor((d / i) + 0.5d);
        return floor >= j && HFMOOd6dn(f, floor, j) >= j2;
    }

    public static List whjgU() {
        return f6rOkeW;
    }
}
