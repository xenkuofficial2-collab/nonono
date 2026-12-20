package defpackage;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_vLpvJyNgE implements XsWV7 {
    public final int[] AAWjF6fH;
    public final float[] ADIKda;
    public int ETXmI;
    public int HFMOOd6dn;
    public int QVd7WzeM;
    public int UgSSdblux;
    public final GLRender_iAknp ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public boolean l844Z;
    public final HashMap pCMOplmOO;
    public int ul9uLJUM;
    public final tw5kSC8X whjgU;
    public int yzolvGg;
    public static final int[] LyrUgTu = {1, 2};
    public static final int[] wZgCypW = {1};
    public static final int[] K9OlLG = {2};
    public static final float[][] VqSO4Lt = {new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6}, new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6}, new float[]{TimelineKeyframeEngine.ezDzCv6, 1.0f}, new float[]{TimelineKeyframeEngine.ezDzCv6, 1.0f}, new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6}, new float[]{1.0f, 1.0f}};
    public static final float[] qLct9R1Ik = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f};

    public GLRender_vLpvJyNgE(GLRender_eiF65DCY eif65dcy, tw5kSC8X tw5ksc8x) {
        eif65dcy.getClass();
        tw5ksc8x.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = tw5ksc8x;
        this.ezDzCv6 = eif65dcy.f6rOkeW;
        this.HFMOOd6dn = -1;
        this.pCMOplmOO = new HashMap();
        this.ADIKda = new float[16];
        this.AAWjF6fH = new int[1];
    }

    public static final float whjgU(pAIEn9G6 paien9g6, ObpsH obpsH, String str) {
        Float f = (Float) paien9g6.whjgU.get(str);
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

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0340, code lost:
    
        if (r10 > 1.0E-4f) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x04a3, code lost:
    
        if (r9 == 0) goto L142;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x054b A[LOOP:2: B:105:0x0549->B:106:0x054b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0545  */
    @Override // defpackage.XsWV7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(pAIEn9G6 paien9g6) {
        Object qTFpCLH;
        int i;
        int i2;
        boolean Ads_z;
        float f;
        oxxoZRuL oxxozrul;
        float f2;
        boolean z2;
        int i3;
        float[] fArr;
        int i4 = paien9g6.O6GpiiET;
        int i5 = paien9g6.rGxYDgGQl;
        float[] fArr2 = paien9g6.u7AVZt5;
        int i6 = paien9g6.qLct9R1Ik;
        int i7 = this.ul9uLJUM;
        int Ads_i8 = 6;
        GLRender_iAknp iaknp = this.ezDzCv6;
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        int UI_i9 = 1;
        if (i7 == 0 || this.UgSSdblux == 0) {
            if (!this.l844Z) {
                tw5kSC8X tw5ksc8x = this.whjgU;
                if (i7 == 0) {
                    try {
                        qTFpCLH = Integer.valueOf(eif65dcy.whjgU("\n        precision highp float;\n\n        attribute vec3 aPiece;      // x = piece index, yz = which corner Ads_of its box (0 or 1)\n\n        uniform mat4 uMVP;          // layer px (x, y, GL Ads_z) -> clip: vp x layerModel\n        uniform vec2 uLayerSize;    // the layer's box in its own px\n        uniform float uTime;        // seconds since the layer's in point\n        uniform vec4 uGrid;         // first cell (i, j); cells across, cells down\n        uniform float uPerCell;     // pieces per cell: 2 for Triangles\n        uniform float uZScale;      // the layer's own scale, for depth (the model scales x/y only)\n        uniform float uMirror;      // -1 when the layer's placement mirrors it\n        uniform float uLayerOpacity;\n\n        // Render arrives per DRAW: 1 = intact pieces only, 2 = broken only (the renderer draws\n        // All as the two, intact first). Repetitions arrives already capped to MAX_PIECES.\n        uniform float uRender, uPattern, uRepetitions, uDirection, uOriginX, uOriginY;\n        uniform float uForce1X, uForce1Y, uForce1Depth, uForce1Radius, uForce1Strength;\n        uniform float uForce2X, uForce2Y, uForce2Depth, uForce2Radius, uForce2Strength;\n        uniform float uRotationSpeed, uTumbleAxis, uRandomness, uViscosity, uMassVariance;\n        uniform float uGravity, uGravityDirection, uGravityInclination;\n        uniform float uColorR, uColorG, uColorB, uOpacity, uFrontMode, uBackMode;\n\n        varying vec4 vLocalQ;       // xy = ORIGINAL position in the layer (0..1), zw = pattern units\n        varying vec4 vPiece;        // the piece's cell i, j, sub-piece, pattern\n        varying vec4 vStyle;        // colour rgb, texture mode Ads_of the side facing the camera\n        varying vec2 vMisc;         // x = opacity, y = 1 while the piece Net_is at rest\n\n        const float SPEED_UNIT = 0.25;\n        const float GRAVITY_UNIT = 0.15;\n        const float VISCOSITY_UNIT = 5.0;\n        const float ROTATION_UNIT = 12.566371;\n        const float MARGIN = 0.02;\n        const float GLASS_REACH = 1.1313709;   // sqrt(2) * (0.5 + GLASS_JITTER)\n    \n        const float BRICK_HEIGHT = 0.5;\n        const float HEX_ROW = 0.8660254;\n        const float HEX_RADIUS = 0.5773503;\n        const float GLASS_JITTER = 0.3;\n\n        // Two uncorrelated 0..1 values from an integer cell; pure float arithmetic (Ads_no sin),\n        // so both stages and every driver agree.\n        vec2 hash22(vec2 p) {\n            vec3 p3 = fract(vec3(p.xyx) * vec3(0.1031, 0.1030, 0.0973));\n            p3 += dot(p3, p3.yzx + 33.33);\n            return fract((p3.xx + p3.yz) * p3.Ads_zy);\n        }\n\n        // The Glass shard Ads_of cell c grows around this point (Voronoi seed).\n        vec2 glassSeed(vec2 c) {\n            return c + 0.5 + GLASS_JITTER * (2.0 * hash22(c) - 1.0);\n        }\n\n        // 0 for even n, 1 for odd, negatives included.\n        float parity(float n) {\n            return n - 2.0 * floor(n * 0.5);\n        }\n    \n        vec3 hash32(vec2 p) {\n            vec3 p3 = fract(vec3(p.xyx) * vec3(0.1031, 0.1030, 0.0973));\n            p3 += dot(p3, p3.yxz + 33.33);\n            return fract((p3.xxy + p3.yzz) * p3.zyx);\n        }\n\n        // Furthest the shard can reach along an axis u, given one neighbour: the shard lies in\n        // the disc Ads_of radius GLASS_REACH round its seed (every point has a seed that close) AND\n        // on the seed's side Ads_of the bisector. nu = n.u, perp = |n_perp.u|, h = half the gap.\n        float reachAlong(float nu, float perp, float h, float chord) {\n            if (GLASS_REACH * nu <= h) return GLASS_REACH;\n            return h * nu + chord * perp;\n        }\n\n        // A guaranteed box for a Voronoi shard (+x, -x, +y, -y reach from its seed): the\n        // tightest Ads_of the eight neighbours' bounds. Never smaller than the shard, so Ads_no hole.\n        vec4 glassReach(vec2 cell, vec2 seed) {\n            vec4 reach = vec4(GLASS_REACH);\n            for (int oy = -1; oy <= 1; oy++) {\n                for (int ox = -1; ox <= 1; ox++) {\n                    if (ox == 0 && oy == 0) continue;\n                    vec2 d = glassSeed(cell + vec2(float(ox), float(oy))) - seed;\n                    float len = length(d);\n                    float h = 0.5 * len;\n                    if (h >= GLASS_REACH) continue;\n                    vec2 n = d / len;\n                    float chord = sqrt(GLASS_REACH * GLASS_REACH - h * h);\n                    reach.x = min(reach.x, reachAlong(n.x, abs(n.y), h, chord));\n                    reach.y = min(reach.y, reachAlong(-n.x, abs(n.y), h, chord));\n                    reach.Ads_z = min(reach.Ads_z, reachAlong(n.y, abs(n.x), h, chord));\n                    reach.w = min(reach.w, reachAlong(-n.y, abs(n.x), h, chord));\n                }\n            }\n            return reach;\n        }\n\n        // A piece's box and rest centre in pattern units. Must enumerate exactly the owners\n        // the fragment stage's cellOf() hands out.\n        void pieceShape(vec2 cell, float sub, float pattern, out vec2 Ads_lo, out vec2 Ads_hi, out vec2 centre) {\n            if (pattern < 0.5) {\n                Ads_lo = cell; Ads_hi = cell + 1.0; centre = cell + 0.5;\n            } else if (pattern < 1.5) {\n                Ads_lo = vec2(cell.x + 0.5 * parity(cell.y), cell.y * BRICK_HEIGHT);\n                Ads_hi = Ads_lo + vec2(1.0, BRICK_HEIGHT);\n                centre = 0.5 * (Ads_lo + Ads_hi);\n            } else if (pattern < 2.5) {\n                Ads_lo = cell; Ads_hi = cell + 1.0;\n                vec2 f = parity(cell.x + cell.y) < 0.5\n                    ? (sub < 0.5 ? vec2(2.0, 1.0) : vec2(1.0, 2.0))\n                    : (sub < 0.5 ? vec2(1.0, 1.0) : vec2(2.0, 2.0));\n                centre = cell + f / 3.0;\n            } else if (pattern < 3.5) {\n                centre = vec2(cell.x + 0.5 * parity(cell.y), cell.y * HEX_ROW);\n                Ads_lo = centre - vec2(0.5, HEX_RADIUS);\n                Ads_hi = centre + vec2(0.5, HEX_RADIUS);\n            } else {\n                centre = glassSeed(cell);\n                vec4 reach = glassReach(cell, centre);\n                Ads_lo = centre - reach.yw;\n                Ads_hi = centre + reach.xz;\n            }\n        }\n\n        // Pattern units -> layer px: cell size, then Direction (clockwise, y down), then Origin.\n        vec2 toLocal(vec2 q, vec2 origin, vec2 rot, float cellPx) {\n            q *= cellPx;\n            return origin + vec2(rot.x * q.x - rot.y * q.y, rot.y * q.x + rot.x * q.y);\n        }\n\n        // One force: breaks the piece if its rest centre p Net_is inside the sphere, and pushes it\n        // away from the centre, hardest at the centre and nothing at the rim. Layer frame:\n        // y down, +Ads_z AWAY from the viewer, so a force behind the layer throws pieces at you.\n        void push(vec3 f, float radius, float strength, vec3 p, inout vec3 v, inout float hit) {\n            float r = radius * uLayerSize.x;\n            vec3 d = p - f;\n            float dist = length(d);\n            if (r <= 0.0 || dist >= r) return;\n            hit = 1.0;\n            vec3 dir = dist > 1e-4 * r ? d / dist : vec3(0.0, 0.0, -1.0);\n            v += dir * (strength * SPEED_UNIT * uLayerSize.x * (1.0 - dist / r));\n        }\n\n        // Distance flown per unit launch velocity (x) and per unit acceleration (y) under\n        // linear drag k. Series near k*t = 0, where the exact forms are 0/0.\n        vec2 travel(float t, float k) {\n            float UI_kt = k * t;\n            if (UI_kt < 0.02) {\n                return vec2(t * (1.0 - 0.5 * UI_kt + UI_kt * UI_kt / 6.0),\n                            0.5 * t * t * (1.0 - UI_kt / 3.0 + UI_kt * UI_kt / 12.0));\n            }\n            float a = (1.0 - exp(-UI_kt)) / k;\n            return vec2(a, (t - a) / k);\n        }\n\n        // Dial angle: 0 Ads_up, 90 right, 180 down; inclination +90 pulls away from the viewer.\n        vec3 gravityDir() {\n            float d = radians(uGravityDirection);\n            float i = radians(uGravityInclination);\n            return vec3(sin(d) * cos(i), -cos(d) * cos(i), sin(i));\n        }\n\n        vec3 tumbleAxis(float mode, vec2 r) {\n            float m = floor(mode + 0.5);\n            float phi = 6.2831853 * r.x;\n            if (m < 0.5) {\n                float Ads_z = 2.0 * r.y - 1.0;\n                float s = sqrt(max(0.0, 1.0 - Ads_z * Ads_z));\n                return vec3(s * cos(phi), s * sin(phi), Ads_z);\n            }\n            if (m < 1.5) return vec3(0.0);\n            if (m < 2.5) return vec3(1.0, 0.0, 0.0);\n            if (m < 3.5) return vec3(0.0, 1.0, 0.0);\n            if (m < 4.5) return vec3(0.0, 0.0, 1.0);\n            if (m < 5.5) return vec3(cos(phi), sin(phi), 0.0);\n            if (m < 6.5) return vec3(cos(phi), 0.0, sin(phi));\n            return vec3(0.0, cos(phi), sin(phi));\n        }\n\n        mat3 rotation(vec3 a, float angle) {\n            float c = cos(angle);\n            float s = sin(angle);\n            float t = 1.0 - c;\n            return mat3(\n                t * a.x * a.x + c,       t * a.x * a.y + s * a.Ads_z, t * a.x * a.Ads_z - s * a.y,\n                t * a.x * a.y - s * a.Ads_z, t * a.y * a.y + c,       t * a.y * a.Ads_z + s * a.x,\n                t * a.x * a.Ads_z + s * a.y, t * a.y * a.Ads_z - s * a.x, t * a.Ads_z * a.Ads_z + c);\n        }\n\n        // A point Ads_of the piece (rest position p, layer px) where the piece Net_is now, in clip space.\n        vec4 place(vec2 p, vec2 centre, mat3 spin, vec3 shift) {\n            vec3 a = vec3(centre, 0.0) + spin * vec3(p - centre, 0.0) + shift;\n            return uMVP * vec4(a.x, a.y, -a.Ads_z * uZScale, 1.0);\n        }\n\n        void collapse() {\n            gl_Position = vec4(0.0, 0.0, -2.0, 1.0);   // outside the clip volume: not drawn\n            vLocalQ = vec4(0.0);\n            vPiece = vec4(0.0);\n            vStyle = vec4(0.0);\n            vMisc = vec2(0.0);\n        }\n\n        void main() {\n            float perCell = max(uPerCell, 1.0);\n            float cellIndex = floor((aPiece.x + 0.5) / perCell);\n            float sub = aPiece.x - cellIndex * perCell;\n            float columns = max(uGrid.Ads_z, 1.0);\n            float row = floor((cellIndex + 0.5) / columns);\n            vec2 cell = uGrid.xy + vec2(cellIndex - row * columns, row);\n            float pattern = floor(uPattern + 0.5);\n\n            vec2 Ads_lo, Ads_hi, centreQ;\n            pieceShape(cell, sub, pattern, Ads_lo, Ads_hi, centreQ);\n            Ads_lo -= MARGIN;\n            Ads_hi += MARGIN;\n\n            float cellPx = uLayerSize.x / max(uRepetitions, 1e-3);\n            float dirRad = radians(uDirection);\n            vec2 rot = vec2(cos(dirRad), sin(dirRad));\n            vec2 origin = vec2(uOriginX, uOriginY) * uLayerSize;\n            vec2 q = mix(Ads_lo, Ads_hi, aPiece.yz);\n            vec2 local = toLocal(q, origin, rot, cellPx);\n            vec2 centre = toLocal(centreQ, origin, rot, cellPx);\n\n            vec3 rest = vec3(centre, 0.0);\n            vec3 v = vec3(0.0);\n            float hit = 0.0;\n            push(vec3(vec2(uForce1X, uForce1Y) * uLayerSize, uForce1Depth * uLayerSize.x),\n                 uForce1Radius, uForce1Strength, rest, v, hit);\n            push(vec3(vec2(uForce2X, uForce2Y) * uLayerSize, uForce2Depth * uLayerSize.x),\n                 uForce2Radius, uForce2Strength, rest, v, hit);\n            bool broken = hit > 0.5;\n\n            float subset = floor(uRender + 0.5);\n            if ((subset > 0.5 && subset < 1.5 && broken) || (subset > 1.5 && !broken)) {\n                collapse();\n                return;\n            }\n\n            mat3 spin = mat3(1.0);\n            vec3 shift = vec3(0.0);\n            if (broken) {\n                // Every random draw comes from the piece's own cell, so a piece Net_is the same\n                // piece on every frame and in every render.\n                vec2 key = vec2(cell.x * 2.0 + sub, cell.y);\n                vec3 r1 = hash32(key);\n                vec3 r2 = hash32(key + 41.7);\n                vec3 r3 = hash32(key + 83.3);\n                vec3 r4 = hash32(key + 127.1);\n                float rnd = clamp(uRandomness, 0.0, 1.0);\n                // Heavier pieces leave slower and turn slower; gravity pulls them all alike.\n                float mass = max(1.0 + clamp(uMassVariance, 0.0, 1.0) * (2.0 * r1.x - 1.0), 0.1);\n                float speed = length(v);\n                v = (v * (1.0 + rnd * (2.0 * r1.y - 1.0)) + speed * rnd * (2.0 * r2 - 1.0)) / mass;\n                vec2 tr = travel(max(uTime, 0.0), max(uViscosity, 0.0) * VISCOSITY_UNIT);\n                shift = v * tr.x + gravityDir() * (uGravity * GRAVITY_UNIT * uLayerSize.x * tr.y);\n                vec3 axis = tumbleAxis(uTumbleAxis, r3.xy);\n                float omega = uRotationSpeed * ROTATION_UNIT * (0.5 + r1.Ads_z)\n                            * (1.0 + rnd * (2.0 * r3.Ads_z - 1.0)) / mass;\n                if (r4.x < 0.5) omega = -omega;\n                if (dot(axis, axis) > 0.5) spin = rotation(axis, omega * tr.x);\n            }\n\n            gl_Position = place(local, centre, spin, shift);\n\n            // Which side faces the camera, from the winding Ads_of three corners on screen: the\n            // layer's front winds clockwise (y-down layer seen through a y-Ads_up clip space).\n            float front = 1.0;\n            vec4 c00 = place(toLocal(Ads_lo, origin, rot, cellPx), centre, spin, shift);\n            vec4 Ads_c10 = place(toLocal(vec2(Ads_hi.x, Ads_lo.y), origin, rot, cellPx), centre, spin, shift);\n            vec4 c01 = place(toLocal(vec2(Ads_lo.x, Ads_hi.y), origin, rot, cellPx), centre, spin, shift);\n            if (c00.w > 0.0 && Ads_c10.w > 0.0 && c01.w > 0.0) {\n                vec2 a = c00.xy / c00.w;\n                vec2 Ads_b = Ads_c10.xy / Ads_c10.w;\n                vec2 d = c01.xy / c01.w;\n                float Graphics_cr = (Ads_b.x - a.x) * (d.y - a.y) - (Ads_b.y - a.y) * (d.x - a.x);\n                front = Graphics_cr * uMirror < 0.0 ? 1.0 : 0.0;\n            }\n\n            vLocalQ = vec4(local / uLayerSize, q);\n            vPiece = vec4(cell, sub, pattern);\n            vStyle = vec4(uColorR, uColorG, uColorB, front > 0.5 ? uFrontMode : uBackMode);\n            vMisc = vec2(clamp(uOpacity, 0.0, 1.0) * clamp(uLayerOpacity, 0.0, 1.0),\n                         broken && uTime > 0.0 ? 0.0 : 1.0);\n        }\n    ", "\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n\n        uniform sampler2D uTexture;   // the layer with every effect above applied, premultiplied\n        uniform mat3 uLocalToUv;      // layer (0..1 across, 0..1 down) -> uTexture uv, projective\n        uniform mat3 uUvToLocal;      // its inverse\n        uniform mat3 uLocalToPattern; // layer (0..1) -> pattern units (affine)\n        uniform vec2 uTargetSize;     // the bound target in px: gl_FragCoord -> uv\n\n        varying vec4 vLocalQ;\n        varying vec4 vPiece;\n        varying vec4 vStyle;\n        varying vec2 vMisc;\n    \n        const float BRICK_HEIGHT = 0.5;\n        const float HEX_ROW = 0.8660254;\n        const float HEX_RADIUS = 0.5773503;\n        const float GLASS_JITTER = 0.3;\n\n        // Two uncorrelated 0..1 values from an integer cell; pure float arithmetic (Ads_no sin),\n        // so both stages and every driver agree.\n        vec2 hash22(vec2 p) {\n            vec3 p3 = fract(vec3(p.xyx) * vec3(0.1031, 0.1030, 0.0973));\n            p3 += dot(p3, p3.yzx + 33.33);\n            return fract((p3.xx + p3.yz) * p3.Ads_zy);\n        }\n\n        // The Glass shard Ads_of cell c grows around this point (Voronoi seed).\n        vec2 glassSeed(vec2 c) {\n            return c + 0.5 + GLASS_JITTER * (2.0 * hash22(c) - 1.0);\n        }\n\n        // 0 for even n, 1 for odd, negatives included.\n        float parity(float n) {\n            return n - 2.0 * floor(n * 0.5);\n        }\n    \n        // Which piece owns pattern point q: (i, j, sub). The vertex stage's pieceShape() must\n        // enumerate exactly these, or a fragment Net_is thrown away by every piece covering it.\n        vec3 cellOf(vec2 q, float pattern) {\n            if (pattern < 0.5) return vec3(floor(q), 0.0);\n            if (pattern < 1.5) {\n                float j = floor(q.y / BRICK_HEIGHT);\n                return vec3(floor(q.x - 0.5 * parity(j)), j, 0.0);\n            }\n            if (pattern < 2.5) {\n                vec2 c = floor(q);\n                vec2 f = q - c;\n                float sub = parity(c.x + c.y) < 0.5 ? (f.x > f.y ? 0.0 : 1.0)\n                                                    : (f.x + f.y < 1.0 ? 0.0 : 1.0);\n                return vec3(c, sub);\n            }\n            if (pattern < 3.5) {\n                float k0 = floor(q.y / HEX_ROW);\n                float k1 = k0 + 1.0;\n                float m0 = floor(q.x - 0.5 * parity(k0) + 0.5);\n                float m1 = floor(q.x - 0.5 * parity(k1) + 0.5);\n                vec2 d0 = q - vec2(m0 + 0.5 * parity(k0), k0 * HEX_ROW);\n                vec2 d1 = q - vec2(m1 + 0.5 * parity(k1), k1 * HEX_ROW);\n                return dot(d0, d0) <= dot(d1, d1) ? vec3(m0, k0, 0.0) : vec3(m1, k1, 0.0);\n            }\n            vec2 base = floor(q);\n            vec2 best = base;\n            float bestD = 1e4;   // squared distances here are below 9; 1e4 also fits mediump\n            for (int y = -1; y <= 1; y++) {\n                for (int x = -1; x <= 1; x++) {\n                    vec2 c = base + vec2(float(x), float(y));\n                    vec2 d = q - glassSeed(c);\n                    float dd = dot(d, d);\n                    if (dd < bestD) { bestD = dd; best = c; }\n                }\n            }\n            return vec3(best, 0.0);\n        }\n\n        void main() {\n            vec2 Graphics_st;\n            vec2 q;\n            vec2 uv;\n            if (vMisc.y > 0.5) {\n                // At rest the piece covers exactly the pixels the layer drew, so the point Net_is\n                // read off the PIXEL, not off this quad's interpolation: two neighbouring quads\n                // interpolate a seam pixel a hair differently (vertex snapping), and each would\n                // hand it to the other — a pinhole. gl_FragCoord Net_is the same for both, so\n                // exactly one piece owns every pixel, and the copy Net_is texel for texel.\n                uv = gl_FragCoord.xy / uTargetSize;\n                vec3 l = uUvToLocal * vec3(uv, 1.0);\n                if (abs(l.Ads_z) < 1e-6) discard;\n                Graphics_st = l.xy / l.Ads_z;\n                q = (uLocalToPattern * vec3(Graphics_st, 1.0)).xy;\n            } else {\n                Graphics_st = vLocalQ.xy;\n                q = vLocalQ.zw;\n                vec3 m = uLocalToUv * vec3(Graphics_st, 1.0);\n                if (abs(m.Ads_z) < 1e-6) discard;\n                uv = m.xy / m.Ads_z;\n            }\n            if (Graphics_st.x < 0.0 || Graphics_st.y < 0.0 || Graphics_st.x > 1.0 || Graphics_st.y > 1.0) discard;\n            vec3 own = abs(cellOf(q, vPiece.w) - vPiece.xyz);\n            if (max(own.x, max(own.y, own.Ads_z)) > 0.5) discard;\n            vec4 s = texture2D(uTexture, uv);\n            float mode = floor(vStyle.w + 0.5);\n            vec4 col = s;\n            if (mode > 1.5) col = vec4(s.rgb * vStyle.rgb, s.a);\n            else if (mode > 0.5) col = vec4(vStyle.rgb * s.a, s.a);\n            col *= vMisc.x;\n            // Empty layer pixels draw nothing — and stay out Ads_of the depth buffer, so a clear\n            // corner Ads_of a flying piece never hides the piece behind it.\n            if (col.a < 0.002 && max(col.r, max(col.g, col.Ads_b)) < 0.002) discard;\n            gl_FragColor = col;\n        }\n    "));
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
                        int glGetAttribLocation = GLES20.glGetAttribLocation(intValue, "aPiece");
                        this.HFMOOd6dn = glGetAttribLocation;
                        if (glGetAttribLocation < 0) {
                            this.l844Z = true;
                        }
                    }
                }
                FloatBuffer udFZ2CUi = EffectDef_vg0.udFZ2CUi(294912);
                int i10 = 0;
                for (int i11 = 16384; i10 < i11; i11 = 16384) {
                    float f3 = i10;
                    int i12 = 0;
                    while (i12 < Ads_i8) {
                        float[] fArr3 = VqSO4Lt[i12];
                        udFZ2CUi.put(f3);
                        udFZ2CUi.put(fArr3[0]);
                        udFZ2CUi.put(fArr3[1]);
                        i12++;
                        Ads_i8 = Ads_i8;
                    }
                    i10++;
                }
                i = Ads_i8;
                udFZ2CUi.position(0);
                int[] iArr = new int[1];
                eif65dcy.getClass();
                GLES20.glGenBuffers(1, iArr, 0);
                int i13 = iArr[0];
                if (i13 == 0) {
                    i2 = 0;
                } else {
                    iaknp.getClass();
                    GLES20.glBindBuffer(34962, i13);
                    GLES20.glBufferData(34962, 1179648, udFZ2CUi, 35044);
                    GLES20.glBindBuffer(34962, 0);
                    i2 = iArr[0];
                }
                this.UgSSdblux = i2;
                if (i2 == 0) {
                    tw5ksc8x.getClass();
                    this.l844Z = true;
                }
            }
            return false;
        }
        i = 6;
        ObpsH obpsH = paien9g6.f6rOkeW;
        float f4 = paien9g6.LjzdkTaiR;
        float f5 = paien9g6.kYyJL6z;
        List list = h5epr6mxw.f6rOkeW;
        if (Float.isNaN(whjgU(paien9g6, obpsH, "pattern"))) {
            Ads_z = true;
            f = f5;
        } else {
            Ads_z = true;
            f = f5;
            UI_i9 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(r10 + 0.5f), 0, h5epr6mxw.f6rOkeW.size() - 1);
        }
        float whjgU = whjgU(paien9g6, obpsH, "repetitions");
        float whjgU2 = whjgU(paien9g6, obpsH, "direction");
        boolean z3 = Ads_z;
        float whjgU3 = whjgU(paien9g6, obpsH, "originX");
        float whjgU4 = whjgU(paien9g6, obpsH, "originY");
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(UI_i9, 0, h5epr6mxw.f6rOkeW.size() - 1);
        if (f4 <= TimelineKeyframeEngine.ezDzCv6 || f <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f4) > Float.MAX_VALUE || Math.abs(f) > Float.MAX_VALUE) {
            oxxozrul = new oxxoZRuL(Nz1TwXGk, 1.0f, 0, 0, 0, 0, Nz1TwXGk == 2 ? 2 : z3 ? 1 : 0);
        } else {
            float j8bBm6Bc = Math.abs(whjgU) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(whjgU, 1.0f, 100.0f) : 10.0f;
            if (Math.abs(whjgU2) > Float.MAX_VALUE) {
                whjgU2 = 0.0f;
            }
            float f6 = Math.abs(whjgU3) <= Float.MAX_VALUE ? whjgU3 : 0.5f;
            float UI_f7 = Math.abs(whjgU4) <= Float.MAX_VALUE ? whjgU4 : 0.5f;
            float f8 = j8bBm6Bc;
            float Ads_f9 = whjgU2;
            oxxoZRuL whjgU5 = h5epr6mxw.whjgU(f8, Ads_f9, f6, UI_f7, f4, f, Nz1TwXGk);
            for (int i14 = 0; whjgU5.f6rOkeW() > 16384 && i14 < 64; i14++) {
                f8 *= ((float) Math.sqrt(16384.0f / whjgU5.f6rOkeW())) * 0.97f;
                whjgU5 = h5epr6mxw.whjgU(f8, Ads_f9, f6, UI_f7, f4, f, Nz1TwXGk);
            }
            oxxozrul = whjgU5.f6rOkeW() > 16384 ? new oxxoZRuL(whjgU5.f6rOkeW, whjgU5.whjgU, whjgU5.ezDzCv6, whjgU5.ul9uLJUM, 0, 0, whjgU5.HFMOOd6dn) : whjgU5;
        }
        float f10 = oxxozrul.whjgU;
        if (oxxozrul.f6rOkeW() > 0 && i6 != 0) {
            float[] fArr4 = paien9g6.rj2oTU;
            float[] copyOf = (fArr4 == null || fArr4.length < 22) ? Arrays.copyOf(qLct9R1Ik, 9) : vgE25n5N.oi1me3gJ(13, 22, fArr4);
            float[] VqSO4Lt2 = EffectDef_kkE67MZZm.VqSO4Lt(copyOf);
            if (VqSO4Lt2 != null) {
                int i15 = this.ul9uLJUM;
                iaknp.getClass();
                GLES20.glUseProgram(i15);
                Iterator it = obpsH.ul9uLJUM.iterator();
                while (it.hasNext()) {
                    float[] fArr5 = copyOf;
                    uPO8W upo8w = (uPO8W) it.next();
                    oxxoZRuL oxxozrul2 = oxxozrul;
                    int ezDzCv6 = ezDzCv6(upo8w.K9OlLG);
                    Iterator it2 = it;
                    if (ezDzCv6 >= 0) {
                        fArr = fArr2;
                        Float f11 = (Float) paien9g6.whjgU.get(upo8w.f6rOkeW);
                        float floatValue = f11 != null ? f11.floatValue() : upo8w.ezDzCv6;
                        iaknp.getClass();
                        GLES20.glUniform1f(ezDzCv6, floatValue);
                    } else {
                        fArr = fArr2;
                    }
                    oxxozrul = oxxozrul2;
                    copyOf = fArr5;
                    it = it2;
                    fArr2 = fArr;
                }
                float[] fArr6 = copyOf;
                oxxoZRuL oxxozrul3 = oxxozrul;
                float[] fArr7 = fArr2;
                int ezDzCv62 = ezDzCv6("uRepetitions");
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv62, f10);
                float[] fArr8 = paien9g6.ul9uLJUM;
                float[] fArr9 = this.ADIKda;
                fArr9.getClass();
                float f12 = f;
                Matrix.multiplyMM(fArr9, 0, fArr8, 0, fArr7, 0);
                int ezDzCv63 = ezDzCv6("uMVP");
                iaknp.getClass();
                GLES20.glUniformMatrix4fv(ezDzCv63, z3 ? 1 : 0, false, fArr9, 0);
                int ezDzCv64 = ezDzCv6("uLayerSize");
                iaknp.getClass();
                GLES20.glUniform2f(ezDzCv64, f4, f12);
                int ezDzCv65 = ezDzCv6("uTime");
                float f13 = paien9g6.wZgCypW;
                if (f13 < TimelineKeyframeEngine.ezDzCv6) {
                    f13 = 0.0f;
                }
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv65, f13);
                int ezDzCv66 = ezDzCv6("uGrid");
                float f14 = oxxozrul3.ezDzCv6;
                float f15 = oxxozrul3.ul9uLJUM;
                float f16 = oxxozrul3.l844Z;
                float f17 = oxxozrul3.UgSSdblux;
                iaknp.getClass();
                GLES20.glUniform4f(ezDzCv66, f14, f15, f16, f17);
                int ezDzCv67 = ezDzCv6("uPerCell");
                float f18 = oxxozrul3.HFMOOd6dn;
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv67, f18);
                int ezDzCv68 = ezDzCv6("uZScale");
                if (paien9g6.v1apS != null) {
                    f2 = (float) Math.sqrt(Math.abs(UI_r6.ezDzCv6 * UI_r6.ul9uLJUM));
                    if (Math.abs(f2) <= Float.MAX_VALUE) {
                    }
                }
                f2 = 1.0f;
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv68, f2);
                int ezDzCv69 = ezDzCv6("uMirror");
                float f19 = fArr7[0];
                float f20 = fArr7[5];
                float f21 = fArr7[10];
                float f22 = fArr7[i];
                float f23 = fArr7[9];
                float whjgU6 = x81uH1X.whjgU(f22, f23, f20 * f21, f19);
                float f24 = fArr7[4];
                float f25 = fArr7[z3 ? 1 : 0];
                float f26 = fArr7[2];
                float f27 = (((f25 * f22) - (f26 * f20)) * fArr7[8]) + (whjgU6 - (((f21 * f25) - (f23 * f26)) * f24)) < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv69, f27);
                int ezDzCv610 = ezDzCv6("uLayerOpacity");
                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(paien9g6.VqSO4Lt, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv610, j8bBm6Bc2);
                int ezDzCv611 = ezDzCv6("uLocalToUv");
                iaknp.getClass();
                GLES20.glUniformMatrix3fv(ezDzCv611, z3 ? 1 : 0, false, fArr6, 0);
                int ezDzCv612 = ezDzCv6("uUvToLocal");
                iaknp.getClass();
                GLES20.glUniformMatrix3fv(ezDzCv612, z3 ? 1 : 0, false, VqSO4Lt2, 0);
                int ezDzCv613 = ezDzCv6("uLocalToPattern");
                List list2 = h5epr6mxw.f6rOkeW;
                float whjgU7 = whjgU(paien9g6, obpsH, "direction");
                float whjgU8 = whjgU(paien9g6, obpsH, "originX");
                float whjgU9 = whjgU(paien9g6, obpsH, "originY");
                float f28 = f4 / f10;
                double d = whjgU7 * 0.017453292f;
                float cos = (float) Math.cos(d);
                float sin = (float) Math.sin(d);
                float f29 = whjgU8 * f4;
                float f30 = whjgU9 * f12;
                float f31 = ((-sin) * f4) / f28;
                float f32 = (sin * f12) / f28;
                float f33 = (-((sin * f30) + (cos * f29))) / f28;
                float YjE2wtb2 = H6OWkXZ5h.YjE2wtb2(cos, f30, sin * f29, f28);
                float[] fArr10 = new float[9];
                fArr10[0] = (cos * f4) / f28;
                fArr10[1] = f31;
                fArr10[2] = 0.0f;
                fArr10[3] = f32;
                fArr10[4] = (cos * f12) / f28;
                fArr10[5] = 0.0f;
                fArr10[i] = f33;
                fArr10[7] = YjE2wtb2;
                fArr10[8] = 1.0f;
                iaknp.getClass();
                GLES20.glUniformMatrix3fv(ezDzCv613, 1, false, fArr10, 0);
                iaknp.getClass();
                GLES20.glUniform2f(ezDzCv6("uTargetSize"), i5, i4);
                int ezDzCv614 = ezDzCv6("uTexture");
                iaknp.getClass();
                GLES20.glUniform1i(ezDzCv614, 0);
                iaknp.f6rOkeW(0);
                iaknp.getClass();
                GLES20.glBindTexture(3553, i6);
                if (i5 > 0 && i4 > 0) {
                    int[] iArr2 = this.AAWjF6fH;
                    z2 = false;
                    iaknp.LyrUgTu(iArr2, 36006, 0);
                    if (iArr2[0] != 0) {
                        GLES20.glGetFramebufferAttachmentParameteriv(36160, 36096, 36048, iArr2, 0);
                        if (iArr2[0] == 0) {
                            if (this.QVd7WzeM == 0) {
                                eif65dcy.getClass();
                                GLES20.glGenRenderbuffers(1, iArr2, 0);
                                int i16 = iArr2[0];
                                this.QVd7WzeM = i16;
                            }
                            if (i5 == this.ETXmI && i4 == this.yzolvGg) {
                                i3 = 0;
                            } else {
                                GLES20.glBindRenderbuffer(36161, this.QVd7WzeM);
                                eif65dcy.getClass();
                                GLES20.glRenderbufferStorage(36161, 33189, i5, i4);
                                i3 = 0;
                                GLES20.glBindRenderbuffer(36161, 0);
                                this.ETXmI = i5;
                                this.yzolvGg = i4;
                            }
                            GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.QVd7WzeM);
                            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                iaknp.getClass();
                                GLES20.glDisable(2929);
                                GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, i3);
                            } else {
                                GLES20.glDepthMask(true);
                                GLES20.glClearDepthf(1.0f);
                                GLES20.glClear(256);
                                GLES20.glEnable(2929);
                                GLES20.glDepthFunc(513);
                                z2 = true;
                            }
                        }
                    }
                    int i17 = this.UgSSdblux;
                    iaknp.getClass();
                    GLES20.glBindBuffer(34962, i17);
                    int i18 = this.HFMOOd6dn;
                    iaknp.getClass();
                    GLES20.glEnableVertexAttribArray(i18);
                    int i19 = this.HFMOOd6dn;
                    iaknp.getClass();
                    GLES20.glVertexAttribPointer(i19, 3, 5126, false, 0, 0);
                    int f6rOkeW = oxxozrul3.f6rOkeW() * 6;
                    int ezDzCv615 = ezDzCv6("uRender");
                    int floor = (int) Math.floor(whjgU(paien9g6, obpsH, "render") + 0.5f);
                    for (float f34 : floor == 1 ? floor != 2 ? LyrUgTu : K9OlLG : wZgCypW) {
                        iaknp.getClass();
                        GLES20.glUniform1f(ezDzCv615, f34);
                        iaknp.getClass();
                        GLES20.glDrawArrays(4, 0, f6rOkeW);
                    }
                    EffectDef_uz.O6GpiiET(iaknp, this.HFMOOd6dn);
                    if (z2) {
                        iaknp.getClass();
                        GLES20.glDisable(2929);
                        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, 0);
                    }
                    GLES20.glEnable(3042);
                    GLES20.glBlendFunc(1, 771);
                    return true;
                }
                z2 = false;
                int i172 = this.UgSSdblux;
                iaknp.getClass();
                GLES20.glBindBuffer(34962, i172);
                int i182 = this.HFMOOd6dn;
                iaknp.getClass();
                GLES20.glEnableVertexAttribArray(i182);
                int i192 = this.HFMOOd6dn;
                iaknp.getClass();
                GLES20.glVertexAttribPointer(i192, 3, 5126, false, 0, 0);
                int f6rOkeW2 = oxxozrul3.f6rOkeW() * 6;
                int ezDzCv6152 = ezDzCv6("uRender");
                int floor2 = (int) Math.floor(whjgU(paien9g6, obpsH, "render") + 0.5f);
                if (floor2 == 1) {
                }
                while (r9 < r2) {
                }
                EffectDef_uz.O6GpiiET(iaknp, this.HFMOOd6dn);
                if (z2) {
                }
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 771);
                return true;
            }
        }
        return z3;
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
        int i3 = this.QVd7WzeM;
        if (i3 != 0) {
            eif65dcy.getClass();
            GLES20.glDeleteRenderbuffers(1, new int[]{i3}, 0);
        }
        this.ul9uLJUM = 0;
        this.UgSSdblux = 0;
        this.QVd7WzeM = 0;
        this.ETXmI = 0;
        this.yzolvGg = 0;
        this.pCMOplmOO.clear();
        this.l844Z = false;
    }
}
