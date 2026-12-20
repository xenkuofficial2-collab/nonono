.class public final Ldev/palettelab/Detector;
.super Ljava/lang/Object;
.source "Detector.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/Detector$Result;,
        Ldev/palettelab/Detector$Swatch;,
        Ldev/palettelab/Detector$Region;
    }
.end annotation


# static fields
.field private static final GRID:I = 0xc8


# direct methods
.method private constructor <init>()V
    .registers 1

    .prologue
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static cornerRef([III)I
    .registers 12

    .prologue
    const/4 v0, 0x0

    const/4 v8, 0x2

    const/4 v7, 0x1

    const/4 v6, 0x4

    .line 262
    new-array v1, v6, [I

    aput v0, v1, v0

    add-int/lit8 v2, p1, -0x1

    aput v2, v1, v7

    add-int/lit8 v2, p2, -0x1

    mul-int/2addr v2, p1

    aput v2, v1, v8

    const/4 v2, 0x3

    mul-int v3, p2, p1

    add-int/lit8 v3, v3, -0x1

    aput v3, v1, v2

    .line 263
    new-array v2, v6, [I

    new-array v3, v6, [I

    new-array v4, v6, [I

    .line 264
    :goto_1e
    if-ge v0, v6, :cond_3f

    aget v5, v1, v0

    aget v5, p0, v5

    shr-int/lit8 v5, v5, 0x10

    and-int/lit16 v5, v5, 0xff

    aput v5, v2, v0

    aget v5, v1, v0

    aget v5, p0, v5

    shr-int/lit8 v5, v5, 0x8

    and-int/lit16 v5, v5, 0xff

    aput v5, v3, v0

    aget v5, v1, v0

    aget v5, p0, v5

    and-int/lit16 v5, v5, 0xff

    aput v5, v4, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1e

    .line 265
    :cond_3f
    invoke-static {v2}, Ljava/util/Arrays;->sort([I)V

    invoke-static {v3}, Ljava/util/Arrays;->sort([I)V

    invoke-static {v4}, Ljava/util/Arrays;->sort([I)V

    .line 266
    aget v0, v2, v7

    aget v1, v2, v8

    add-int/2addr v0, v1

    div-int/lit8 v0, v0, 0x2

    shl-int/lit8 v0, v0, 0x10

    aget v1, v3, v7

    aget v2, v3, v8

    add-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    aget v1, v4, v7

    aget v2, v4, v8

    add-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    or-int/2addr v0, v1

    return v0
.end method

.method private static d2(FFFFFF)F
    .registers 9

    .prologue
    .line 275
    sub-float v0, p0, p3

    sub-float v1, p1, p4

    sub-float v2, p2, p5

    .line 276
    mul-float/2addr v0, v0

    mul-float/2addr v1, v1

    add-float/2addr v0, v1

    mul-float v1, v2, v2

    add-float/2addr v0, v1

    return v0
.end method

.method private static lin(I)F
    .registers 5

    .prologue
    .line 280
    int-to-float v0, p0

    const/high16 v1, 0x437f0000    # 255.0f

    div-float/2addr v0, v1

    .line 281
    const v1, 0x3d25aee6    # 0.04045f

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_10

    const v1, 0x414eb852    # 12.92f

    div-float/2addr v0, v1

    :goto_f
    return v0

    :cond_10
    const v1, 0x3d6147ae    # 0.055f

    add-float/2addr v0, v1

    const v1, 0x3f870a3d    # 1.055f

    div-float/2addr v0, v1

    float-to-double v0, v0

    const-wide v2, 0x4003333340000000L    # 2.4000000953674316

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    double-to-float v0, v0

    goto :goto_f
.end method

.method private static oklab(I[F[F[FI)V
    .registers 11

    .prologue
    .line 285
    shr-int/lit8 v0, p0, 0x10

    and-int/lit16 v0, v0, 0xff

    invoke-static {v0}, Ldev/palettelab/Detector;->lin(I)F

    move-result v0

    shr-int/lit8 v1, p0, 0x8

    and-int/lit16 v1, v1, 0xff

    invoke-static {v1}, Ldev/palettelab/Detector;->lin(I)F

    move-result v1

    and-int/lit16 v2, p0, 0xff

    invoke-static {v2}, Ldev/palettelab/Detector;->lin(I)F

    move-result v2

    .line 286
    const v3, 0x3ed30eb1

    mul-float/2addr v3, v0

    const v4, 0x3f094d17

    mul-float/2addr v4, v1

    add-float/2addr v3, v4

    const v4, 0x3d52b909

    mul-float/2addr v4, v2

    add-float/2addr v3, v4

    float-to-double v4, v3

    invoke-static {v4, v5}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v4

    double-to-float v3, v4

    .line 287
    const v4, 0x3e58fd3b

    mul-float/2addr v4, v0

    const v5, 0x3f2e4253

    mul-float/2addr v5, v1

    add-float/2addr v4, v5

    const v5, 0x3ddbf2f0

    mul-float/2addr v5, v2

    add-float/2addr v4, v5

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v4

    double-to-float v4, v4

    .line 288
    const v5, 0x3db4d7ec

    mul-float/2addr v0, v5

    const v5, 0x3e903d74

    mul-float/2addr v1, v5

    add-float/2addr v0, v1

    const v1, 0x3f214649

    mul-float/2addr v1, v2

    add-float/2addr v0, v1

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v0

    double-to-float v0, v0

    .line 289
    const v1, 0x3e578152

    mul-float/2addr v1, v3

    const v2, 0x3f4b2a89

    mul-float/2addr v2, v4

    add-float/2addr v1, v2

    const v2, 0x3b856ece

    mul-float/2addr v2, v0

    sub-float/2addr v1, v2

    aput v1, p1, p4

    .line 290
    const v1, 0x3ffd2f0e

    mul-float/2addr v1, v3

    const v2, 0x401b6e0e

    mul-float/2addr v2, v4

    sub-float/2addr v1, v2

    const v2, 0x3ee6b438

    mul-float/2addr v2, v0

    add-float/2addr v1, v2

    aput v1, p2, p4

    .line 291
    const v1, 0x3cd434b4

    mul-float/2addr v1, v3

    const v2, 0x3f4863bb

    mul-float/2addr v2, v4

    add-float/2addr v1, v2

    const v2, 0x3f4f0560

    mul-float/2addr v0, v2

    sub-float v0, v1, v0

    aput v0, p3, p4

    .line 292
    return-void
.end method

.method private static rgbDist(II)I
    .registers 6

    .prologue
    .line 270
    shr-int/lit8 v0, p0, 0x10

    and-int/lit16 v0, v0, 0xff

    shr-int/lit8 v1, p1, 0x10

    and-int/lit16 v1, v1, 0xff

    sub-int/2addr v0, v1

    shr-int/lit8 v1, p0, 0x8

    and-int/lit16 v1, v1, 0xff

    shr-int/lit8 v2, p1, 0x8

    and-int/lit16 v2, v2, 0xff

    sub-int/2addr v1, v2

    and-int/lit16 v2, p0, 0xff

    and-int/lit16 v3, p1, 0xff

    sub-int/2addr v2, v3

    .line 271
    mul-int/2addr v0, v0

    mul-int/2addr v1, v1

    add-int/2addr v0, v1

    mul-int v1, v2, v2

    add-int/2addr v0, v1

    int-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    double-to-int v0, v0

    return v0
.end method

.method public static run([III)Ldev/palettelab/Detector$Result;
    .registers 43

    .prologue
    .line 44
    new-instance v18, Ldev/palettelab/Detector$Result;

    invoke-direct/range {v18 .. v18}, Ldev/palettelab/Detector$Result;-><init>()V

    .line 45
    const/4 v4, 0x0

    move-object/from16 v0, v18

    iput v4, v0, Ldev/palettelab/Detector$Result;->cropX:I

    const/4 v4, 0x0

    move-object/from16 v0, v18

    iput v4, v0, Ldev/palettelab/Detector$Result;->cropY:I

    move/from16 v0, p1

    move-object/from16 v1, v18

    iput v0, v1, Ldev/palettelab/Detector$Result;->cropW:I

    move/from16 v0, p2

    move-object/from16 v1, v18

    iput v0, v1, Ldev/palettelab/Detector$Result;->cropH:I

    .line 46
    if-eqz p0, :cond_27

    const/4 v4, 0x2

    move/from16 v0, p1

    if-lt v0, v4, :cond_27

    const/4 v4, 0x2

    move/from16 v0, p2

    if-ge v0, v4, :cond_3a

    :cond_27
    const/4 v4, 0x0

    move-object/from16 v0, v18

    iput v4, v0, Ldev/palettelab/Detector$Result;->gh:I

    move-object/from16 v0, v18

    iput v4, v0, Ldev/palettelab/Detector$Result;->gw:I

    const/4 v4, 0x0

    new-array v4, v4, [I

    move-object/from16 v0, v18

    iput-object v4, v0, Ldev/palettelab/Detector$Result;->regionAt:[I

    move-object/from16 v4, v18

    .line 256
    :goto_39
    return-object v4

    .line 49
    :cond_3a
    const/high16 v4, 0x3f800000    # 1.0f

    const/high16 v5, 0x43480000    # 200.0f

    invoke-static/range {p1 .. p2}, Ljava/lang/Math;->max(II)I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v5, v6

    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    move-result v4

    .line 50
    const/4 v5, 0x2

    move/from16 v0, p1

    int-to-float v6, v0

    mul-float/2addr v6, v4

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v12

    const/4 v5, 0x2

    move/from16 v0, p2

    int-to-float v6, v0

    mul-float/2addr v4, v6

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    move-result v11

    .line 51
    mul-int v4, v12, v11

    new-array v9, v4, [I

    .line 52
    const/4 v4, 0x0

    move/from16 v16, v4

    :goto_69
    move/from16 v0, v16

    if-ge v0, v11, :cond_f4

    .line 53
    mul-int v4, v16, p2

    div-int v14, v4, v11

    add-int/lit8 v4, v14, 0x1

    add-int/lit8 v5, v16, 0x1

    mul-int v5, v5, p2

    div-int/2addr v5, v11

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v17

    .line 54
    const/4 v4, 0x1

    sub-int v5, v17, v14

    div-int/lit8 v5, v5, 0x3

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v19

    .line 55
    const/4 v4, 0x0

    move v15, v4

    :goto_87
    if-ge v15, v12, :cond_ee

    .line 56
    mul-int v4, v15, p1

    div-int v5, v4, v12

    add-int/lit8 v4, v5, 0x1

    add-int/lit8 v6, v15, 0x1

    mul-int v6, v6, p1

    div-int/2addr v6, v12

    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    move-result v20

    .line 57
    const/4 v4, 0x1

    sub-int v6, v20, v5

    div-int/lit8 v6, v6, 0x3

    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    move-result v21

    .line 58
    const/4 v10, 0x0

    const/4 v8, 0x0

    const/4 v7, 0x0

    const/4 v6, 0x0

    move v13, v14

    .line 59
    :goto_a6
    move/from16 v0, v17

    if-ge v13, v0, :cond_da

    move v4, v5

    :goto_ab
    move/from16 v0, v20

    if-ge v4, v0, :cond_d6

    .line 60
    mul-int v22, v13, p1

    add-int v22, v22, v4

    aget v22, p0, v22

    .line 61
    shr-int/lit8 v23, v22, 0x10

    move/from16 v0, v23

    and-int/lit16 v0, v0, 0xff

    move/from16 v23, v0

    add-int v10, v10, v23

    shr-int/lit8 v23, v22, 0x8

    move/from16 v0, v23

    and-int/lit16 v0, v0, 0xff

    move/from16 v23, v0

    add-int v8, v8, v23

    move/from16 v0, v22

    and-int/lit16 v0, v0, 0xff

    move/from16 v22, v0

    add-int v7, v7, v22

    add-int/lit8 v6, v6, 0x1

    .line 59
    add-int v4, v4, v21

    goto :goto_ab

    :cond_d6
    add-int v4, v13, v19

    move v13, v4

    goto :goto_a6

    .line 63
    :cond_da
    mul-int v4, v16, v12

    add-int/2addr v4, v15

    div-int v5, v10, v6

    shl-int/lit8 v5, v5, 0x10

    div-int/2addr v8, v6

    shl-int/lit8 v8, v8, 0x8

    or-int/2addr v5, v8

    div-int v6, v7, v6

    or-int/2addr v5, v6

    aput v5, v9, v4

    .line 55
    add-int/lit8 v4, v15, 0x1

    move v15, v4

    goto :goto_87

    .line 52
    :cond_ee
    add-int/lit8 v4, v16, 0x1

    move/from16 v16, v4

    goto/16 :goto_69

    .line 68
    :cond_f4
    const/4 v13, 0x0

    const/4 v10, 0x0

    .line 69
    invoke-static {v9, v12, v11}, Ldev/palettelab/Detector;->cornerRef([III)I

    move-result v6

    .line 70
    new-array v7, v11, [I

    new-array v15, v12, [I

    .line 71
    const/4 v4, 0x0

    move v5, v4

    :goto_100
    if-ge v5, v11, :cond_125

    const/4 v4, 0x0

    :goto_103
    if-ge v4, v12, :cond_121

    .line 72
    mul-int v8, v5, v12

    add-int/2addr v8, v4

    aget v8, v9, v8

    invoke-static {v8, v6}, Ldev/palettelab/Detector;->rgbDist(II)I

    move-result v8

    const/16 v14, 0x1a

    if-le v8, v14, :cond_11e

    aget v8, v7, v5

    add-int/lit8 v8, v8, 0x1

    aput v8, v7, v5

    aget v8, v15, v4

    add-int/lit8 v8, v8, 0x1

    aput v8, v15, v4

    .line 71
    :cond_11e
    add-int/lit8 v4, v4, 0x1

    goto :goto_103

    :cond_121
    add-int/lit8 v4, v5, 0x1

    move v5, v4

    goto :goto_100

    .line 73
    :cond_125
    const/4 v4, 0x1

    div-int/lit8 v5, v12, 0x32

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v16

    const/4 v4, 0x1

    div-int/lit8 v5, v11, 0x32

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v17

    .line 74
    const/4 v4, -0x1

    const/4 v6, -0x1

    const/4 v14, -0x1

    const/4 v8, -0x1

    .line 75
    const/4 v5, 0x0

    :goto_138
    if-ge v5, v11, :cond_14a

    aget v19, v7, v5

    move/from16 v0, v19

    move/from16 v1, v16

    if-lt v0, v1, :cond_147

    if-gez v4, :cond_145

    move v4, v5

    :cond_145
    add-int/lit8 v6, v5, 0x1

    :cond_147
    add-int/lit8 v5, v5, 0x1

    goto :goto_138

    .line 76
    :cond_14a
    const/4 v7, 0x0

    move v5, v14

    :goto_14c
    if-ge v7, v12, :cond_15c

    aget v14, v15, v7

    move/from16 v0, v17

    if-lt v14, v0, :cond_159

    if-gez v5, :cond_157

    move v5, v7

    :cond_157
    add-int/lit8 v8, v7, 0x1

    :cond_159
    add-int/lit8 v7, v7, 0x1

    goto :goto_14c

    .line 77
    :cond_15c
    if-ltz v4, :cond_897

    if-ltz v5, :cond_897

    .line 78
    sub-int v7, v8, v5

    int-to-long v14, v7

    sub-int v7, v6, v4

    int-to-long v0, v7

    move-wide/from16 v16, v0

    mul-long v14, v14, v16

    .line 79
    long-to-double v0, v14

    move-wide/from16 v16, v0

    const-wide v20, 0x3fb47ae147ae147bL    # 0.08

    int-to-double v0, v12

    move-wide/from16 v22, v0

    mul-double v20, v20, v22

    int-to-double v0, v11

    move-wide/from16 v22, v0

    mul-double v20, v20, v22

    cmpl-double v7, v16, v20

    if-ltz v7, :cond_897

    mul-int v7, v12, v11

    int-to-long v0, v7

    move-wide/from16 v16, v0

    cmp-long v7, v14, v16

    if-gez v7, :cond_897

    move v7, v6

    move v10, v4

    move v13, v5

    .line 81
    :goto_18c
    if-nez v13, :cond_194

    if-nez v10, :cond_194

    if-ne v8, v12, :cond_194

    if-eq v7, v11, :cond_894

    .line 82
    :cond_194
    sub-int v6, v8, v13

    sub-int v5, v7, v10

    .line 83
    mul-int v4, v6, v5

    new-array v4, v4, [I

    .line 84
    const/4 v7, 0x0

    :goto_19d
    if-ge v7, v5, :cond_1ab

    add-int v8, v7, v10

    mul-int/2addr v8, v12

    add-int/2addr v8, v13

    mul-int v14, v7, v6

    invoke-static {v9, v8, v4, v14, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_19d

    .line 85
    :cond_1ab
    int-to-float v7, v13

    move/from16 v0, p1

    int-to-float v8, v0

    mul-float/2addr v7, v8

    int-to-float v8, v12

    div-float/2addr v7, v8

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    move-object/from16 v0, v18

    iput v7, v0, Ldev/palettelab/Detector$Result;->cropX:I

    .line 86
    int-to-float v7, v10

    move/from16 v0, p2

    int-to-float v8, v0

    mul-float/2addr v7, v8

    int-to-float v8, v11

    div-float/2addr v7, v8

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    move-object/from16 v0, v18

    iput v7, v0, Ldev/palettelab/Detector$Result;->cropY:I

    .line 87
    const/4 v7, 0x1

    move-object/from16 v0, v18

    iget v8, v0, Ldev/palettelab/Detector$Result;->cropX:I

    sub-int v8, p1, v8

    int-to-float v9, v6

    move/from16 v0, p1

    int-to-float v10, v0

    mul-float/2addr v9, v10

    int-to-float v10, v12

    div-float/2addr v9, v10

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v9

    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    move-result v7

    move-object/from16 v0, v18

    iput v7, v0, Ldev/palettelab/Detector$Result;->cropW:I

    .line 88
    const/4 v7, 0x1

    move-object/from16 v0, v18

    iget v8, v0, Ldev/palettelab/Detector$Result;->cropY:I

    sub-int v8, p2, v8

    int-to-float v9, v5

    move/from16 v0, p2

    int-to-float v10, v0

    mul-float/2addr v9, v10

    int-to-float v10, v11

    div-float/2addr v9, v10

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v9

    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    move-result v7

    move-object/from16 v0, v18

    iput v7, v0, Ldev/palettelab/Detector$Result;->cropH:I

    move-object v10, v4

    move v11, v5

    move v12, v6

    .line 91
    :goto_208
    mul-int v27, v12, v11

    .line 92
    move-object/from16 v0, v18

    iput v12, v0, Ldev/palettelab/Detector$Result;->gw:I

    move-object/from16 v0, v18

    iput v11, v0, Ldev/palettelab/Detector$Result;->gh:I

    .line 95
    move/from16 v0, v27

    new-array v0, v0, [F

    move-object/from16 v28, v0

    move/from16 v0, v27

    new-array v0, v0, [F

    move-object/from16 v29, v0

    move/from16 v0, v27

    new-array v0, v0, [F

    move-object/from16 v30, v0

    .line 96
    const/4 v4, 0x0

    :goto_225
    move/from16 v0, v27

    if-ge v4, v0, :cond_237

    aget v5, v10, v4

    move-object/from16 v0, v28

    move-object/from16 v1, v29

    move-object/from16 v2, v30

    invoke-static {v5, v0, v1, v2, v4}, Ldev/palettelab/Detector;->oklab(I[F[F[FI)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_225

    .line 99
    :cond_237
    const/16 v20, 0x8

    .line 100
    move/from16 v0, v20

    new-array v0, v0, [F

    move-object/from16 v21, v0

    move/from16 v0, v20

    new-array v0, v0, [F

    move-object/from16 v22, v0

    move/from16 v0, v20

    new-array v0, v0, [F

    move-object/from16 v23, v0

    .line 101
    move/from16 v0, v27

    new-array v0, v0, [I

    move-object/from16 v24, v0

    .line 102
    const-wide/16 v6, 0x3039

    .line 103
    div-int/lit8 v4, v27, 0x2

    .line 104
    const/4 v5, 0x0

    aget v8, v28, v4

    aput v8, v21, v5

    const/4 v5, 0x0

    aget v8, v29, v4

    aput v8, v22, v5

    const/4 v5, 0x0

    aget v4, v30, v4

    aput v4, v23, v5

    .line 105
    move/from16 v0, v27

    new-array v0, v0, [F

    move-object/from16 v25, v0

    .line 106
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    move-object/from16 v0, v25

    invoke-static {v0, v4}, Ljava/util/Arrays;->fill([FF)V

    .line 107
    const/4 v4, 0x1

    move/from16 v19, v4

    move-wide/from16 v16, v6

    .line 108
    :goto_277
    move/from16 v0, v19

    move/from16 v1, v20

    if-ge v0, v1, :cond_2b7

    .line 109
    const-wide/16 v6, 0x0

    .line 110
    const/4 v4, 0x0

    move v13, v4

    move-wide v14, v6

    :goto_282
    move/from16 v0, v27

    if-ge v13, v0, :cond_2ae

    .line 111
    aget v4, v28, v13

    aget v5, v29, v13

    aget v6, v30, v13

    add-int/lit8 v7, v19, -0x1

    aget v7, v21, v7

    add-int/lit8 v8, v19, -0x1

    aget v8, v22, v8

    add-int/lit8 v9, v19, -0x1

    aget v9, v23, v9

    invoke-static/range {v4 .. v9}, Ldev/palettelab/Detector;->d2(FFFFFF)F

    move-result v4

    .line 112
    aget v5, v25, v13

    cmpg-float v5, v4, v5

    if-gez v5, :cond_2a4

    aput v4, v25, v13

    .line 113
    :cond_2a4
    aget v4, v25, v13

    float-to-double v4, v4

    add-double v6, v14, v4

    .line 110
    add-int/lit8 v4, v13, 0x1

    move v13, v4

    move-wide v14, v6

    goto :goto_282

    .line 115
    :cond_2ae
    const-wide v4, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    cmpg-double v4, v14, v4

    if-gez v4, :cond_30a

    .line 123
    :cond_2b7
    move/from16 v0, v19

    new-array v0, v0, [I

    move-object/from16 v20, v0

    .line 124
    const/4 v4, 0x0

    move/from16 v17, v4

    :goto_2c0
    const/16 v4, 0xa

    move/from16 v0, v17

    if-ge v0, v4, :cond_399

    .line 125
    move/from16 v0, v19

    new-array v0, v0, [F

    move-object/from16 v25, v0

    move/from16 v0, v19

    new-array v0, v0, [F

    move-object/from16 v26, v0

    move/from16 v0, v19

    new-array v0, v0, [F

    move-object/from16 v31, v0

    .line 126
    const/4 v4, 0x0

    move-object/from16 v0, v20

    invoke-static {v0, v4}, Ljava/util/Arrays;->fill([II)V

    .line 127
    const/4 v4, 0x0

    move/from16 v16, v4

    :goto_2e1
    move/from16 v0, v16

    move/from16 v1, v27

    if-ge v0, v1, :cond_36f

    .line 128
    const/4 v15, 0x0

    const v13, 0x7f7fffff    # Float.MAX_VALUE

    .line 129
    const/4 v14, 0x0

    :goto_2ec
    move/from16 v0, v19

    if-ge v14, v0, :cond_34c

    .line 130
    aget v4, v28, v16

    aget v5, v29, v16

    aget v6, v30, v16

    aget v7, v21, v14

    aget v8, v22, v14

    aget v9, v23, v14

    invoke-static/range {v4 .. v9}, Ldev/palettelab/Detector;->d2(FFFFFF)F

    move-result v4

    .line 131
    cmpg-float v5, v4, v13

    if-gez v5, :cond_88d

    move v5, v14

    .line 129
    :goto_305
    add-int/lit8 v14, v14, 0x1

    move v13, v4

    move v15, v5

    goto :goto_2ec

    .line 116
    :cond_30a
    const-wide v4, 0x5851f42d4c957f2dL    # 2.8296655102636685E117

    mul-long v4, v4, v16

    const-wide v6, 0x14057b7ef767814fL    # 3.190626645921225E-212

    add-long v8, v4, v6

    .line 117
    const/16 v4, 0xb

    ushr-long v4, v8, v4

    long-to-double v4, v4

    const-wide/high16 v6, 0x4340000000000000L    # 9.007199254740992E15

    div-double/2addr v4, v6

    mul-double/2addr v14, v4

    const-wide/16 v6, 0x0

    .line 118
    add-int/lit8 v5, v27, -0x1

    .line 119
    const/4 v4, 0x0

    :goto_326
    move/from16 v0, v27

    if-ge v4, v0, :cond_891

    aget v13, v25, v4

    float-to-double v0, v13

    move-wide/from16 v16, v0

    add-double v6, v6, v16

    cmpl-double v13, v6, v14

    if-ltz v13, :cond_349

    .line 120
    :goto_335
    aget v5, v28, v4

    aput v5, v21, v19

    aget v5, v29, v4

    aput v5, v22, v19

    aget v4, v30, v4

    aput v4, v23, v19

    .line 108
    add-int/lit8 v4, v19, 0x1

    move/from16 v19, v4

    move-wide/from16 v16, v8

    goto/16 :goto_277

    .line 119
    :cond_349
    add-int/lit8 v4, v4, 0x1

    goto :goto_326

    .line 133
    :cond_34c
    aput v15, v24, v16

    aget v4, v20, v15

    add-int/lit8 v4, v4, 0x1

    aput v4, v20, v15

    aget v4, v25, v15

    aget v5, v28, v16

    add-float/2addr v4, v5

    aput v4, v25, v15

    aget v4, v26, v15

    aget v5, v29, v16

    add-float/2addr v4, v5

    aput v4, v26, v15

    aget v4, v31, v15

    aget v5, v30, v16

    add-float/2addr v4, v5

    aput v4, v31, v15

    .line 127
    add-int/lit8 v4, v16, 0x1

    move/from16 v16, v4

    goto/16 :goto_2e1

    .line 135
    :cond_36f
    const/4 v4, 0x0

    :goto_370
    move/from16 v0, v19

    if-ge v4, v0, :cond_393

    aget v5, v20, v4

    if-lez v5, :cond_390

    aget v5, v25, v4

    aget v6, v20, v4

    int-to-float v6, v6

    div-float/2addr v5, v6

    aput v5, v21, v4

    aget v5, v26, v4

    aget v6, v20, v4

    int-to-float v6, v6

    div-float/2addr v5, v6

    aput v5, v22, v4

    aget v5, v31, v4

    aget v6, v20, v4

    int-to-float v6, v6

    div-float/2addr v5, v6

    aput v5, v23, v4

    :cond_390
    add-int/lit8 v4, v4, 0x1

    goto :goto_370

    .line 124
    :cond_393
    add-int/lit8 v4, v17, 0x1

    move/from16 v17, v4

    goto/16 :goto_2c0

    .line 139
    :cond_399
    move/from16 v0, v19

    new-array v0, v0, [I

    move-object/from16 v16, v0

    .line 140
    const/4 v4, 0x0

    :goto_3a0
    move/from16 v0, v19

    if-ge v4, v0, :cond_3a9

    aput v4, v16, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_3a0

    .line 141
    :cond_3a9
    const/4 v13, 0x1

    .line 142
    :cond_3aa
    if-eqz v13, :cond_42c

    .line 143
    const/4 v13, 0x0

    .line 144
    const/4 v4, 0x0

    move v15, v4

    :goto_3af
    move/from16 v0, v19

    if-ge v15, v0, :cond_3aa

    .line 145
    aget v4, v16, v15

    if-ne v4, v15, :cond_3bb

    aget v4, v20, v15

    if-nez v4, :cond_3bf

    .line 144
    :cond_3bb
    add-int/lit8 v4, v15, 0x1

    move v15, v4

    goto :goto_3af

    .line 146
    :cond_3bf
    add-int/lit8 v4, v15, 0x1

    move v14, v4

    :goto_3c2
    move/from16 v0, v19

    if-ge v14, v0, :cond_3bb

    .line 147
    aget v4, v16, v14

    if-ne v4, v14, :cond_88a

    aget v4, v20, v14

    if-nez v4, :cond_3d4

    move v4, v13

    .line 146
    :goto_3cf
    add-int/lit8 v5, v14, 0x1

    move v14, v5

    move v13, v4

    goto :goto_3c2

    .line 148
    :cond_3d4
    aget v4, v21, v15

    aget v5, v22, v15

    aget v6, v23, v15

    aget v7, v21, v14

    aget v8, v22, v14

    aget v9, v23, v14

    invoke-static/range {v4 .. v9}, Ldev/palettelab/Detector;->d2(FFFFFF)F

    move-result v4

    const v5, 0x3b04b5dd    # 0.002025f

    cmpg-float v4, v4, v5

    if-gez v4, :cond_88a

    .line 149
    aget v4, v20, v15

    aget v5, v20, v14

    add-int/2addr v4, v5

    .line 150
    aget v5, v21, v15

    aget v6, v20, v15

    int-to-float v6, v6

    mul-float/2addr v5, v6

    aget v6, v21, v14

    aget v7, v20, v14

    int-to-float v7, v7

    mul-float/2addr v6, v7

    add-float/2addr v5, v6

    int-to-float v6, v4

    div-float/2addr v5, v6

    aput v5, v21, v15

    .line 151
    aget v5, v22, v15

    aget v6, v20, v15

    int-to-float v6, v6

    mul-float/2addr v5, v6

    aget v6, v22, v14

    aget v7, v20, v14

    int-to-float v7, v7

    mul-float/2addr v6, v7

    add-float/2addr v5, v6

    int-to-float v6, v4

    div-float/2addr v5, v6

    aput v5, v22, v15

    .line 152
    aget v5, v23, v15

    aget v6, v20, v15

    int-to-float v6, v6

    mul-float/2addr v5, v6

    aget v6, v23, v14

    aget v7, v20, v14

    int-to-float v7, v7

    mul-float/2addr v6, v7

    add-float/2addr v5, v6

    int-to-float v6, v4

    div-float/2addr v5, v6

    aput v5, v23, v15

    .line 153
    aput v4, v20, v15

    const/4 v4, 0x0

    aput v4, v20, v14

    aput v15, v16, v14

    const/4 v4, 0x1

    goto :goto_3cf

    .line 158
    :cond_42c
    const/4 v4, 0x0

    move v5, v4

    :goto_42e
    move/from16 v0, v27

    if-ge v5, v0, :cond_441

    aget v4, v24, v5

    :goto_434
    aget v6, v16, v4

    if-eq v6, v4, :cond_43b

    aget v4, v16, v4

    goto :goto_434

    :cond_43b
    aput v4, v24, v5

    add-int/lit8 v4, v5, 0x1

    move v5, v4

    goto :goto_42e

    .line 161
    :cond_441
    invoke-virtual/range {v24 .. v24}, [I->clone()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [I

    .line 162
    move/from16 v0, v19

    new-array v13, v0, [I

    .line 163
    const/4 v5, 0x1

    move v9, v5

    :goto_44d
    add-int/lit8 v5, v11, -0x1

    if-ge v9, v5, :cond_49d

    const/4 v5, 0x1

    move v8, v5

    :goto_453
    add-int/lit8 v5, v12, -0x1

    if-ge v8, v5, :cond_499

    .line 164
    const/4 v5, 0x0

    invoke-static {v13, v5}, Ljava/util/Arrays;->fill([II)V

    .line 165
    const/4 v5, -0x1

    move v6, v5

    :goto_45d
    const/4 v5, 0x1

    if-gt v6, v5, :cond_478

    const/4 v5, -0x1

    :goto_461
    const/4 v7, 0x1

    if-gt v5, v7, :cond_474

    add-int v7, v9, v6

    mul-int/2addr v7, v12

    add-int/2addr v7, v8

    add-int/2addr v7, v5

    aget v7, v24, v7

    aget v14, v13, v7

    add-int/lit8 v14, v14, 0x1

    aput v14, v13, v7

    add-int/lit8 v5, v5, 0x1

    goto :goto_461

    :cond_474
    add-int/lit8 v5, v6, 0x1

    move v6, v5

    goto :goto_45d

    .line 166
    :cond_478
    mul-int v5, v9, v12

    add-int/2addr v5, v8

    aget v6, v24, v5

    aget v5, v13, v6

    .line 167
    const/4 v7, 0x0

    :goto_480
    move/from16 v0, v19

    if-ge v7, v0, :cond_490

    aget v14, v13, v7

    add-int/lit8 v15, v5, 0x1

    if-le v14, v15, :cond_48d

    aget v5, v13, v7

    move v6, v7

    :cond_48d
    add-int/lit8 v7, v7, 0x1

    goto :goto_480

    .line 168
    :cond_490
    mul-int v5, v9, v12

    add-int/2addr v5, v8

    aput v6, v4, v5

    .line 163
    add-int/lit8 v5, v8, 0x1

    move v8, v5

    goto :goto_453

    :cond_499
    add-int/lit8 v5, v9, 0x1

    move v9, v5

    goto :goto_44d

    .line 173
    :cond_49d
    move/from16 v0, v19

    new-array v6, v0, [I

    .line 174
    move/from16 v0, v19

    new-array v7, v0, [J

    move/from16 v0, v19

    new-array v8, v0, [J

    move/from16 v0, v19

    new-array v9, v0, [J

    .line 175
    const/4 v5, 0x0

    :goto_4ae
    move/from16 v0, v27

    if-ge v5, v0, :cond_4fa

    .line 176
    aget v13, v4, v5

    aget v14, v6, v13

    add-int/lit8 v14, v14, 0x1

    aput v14, v6, v13

    .line 177
    aget-wide v14, v7, v13

    aget v16, v10, v5

    shr-int/lit8 v16, v16, 0x10

    move/from16 v0, v16

    and-int/lit16 v0, v0, 0xff

    move/from16 v16, v0

    move/from16 v0, v16

    int-to-long v0, v0

    move-wide/from16 v16, v0

    add-long v14, v14, v16

    aput-wide v14, v7, v13

    aget-wide v14, v8, v13

    aget v16, v10, v5

    shr-int/lit8 v16, v16, 0x8

    move/from16 v0, v16

    and-int/lit16 v0, v0, 0xff

    move/from16 v16, v0

    move/from16 v0, v16

    int-to-long v0, v0

    move-wide/from16 v16, v0

    add-long v14, v14, v16

    aput-wide v14, v8, v13

    aget-wide v14, v9, v13

    aget v16, v10, v5

    move/from16 v0, v16

    and-int/lit16 v0, v0, 0xff

    move/from16 v16, v0

    move/from16 v0, v16

    int-to-long v0, v0

    move-wide/from16 v16, v0

    add-long v14, v14, v16

    aput-wide v14, v9, v13

    .line 175
    add-int/lit8 v5, v5, 0x1

    goto :goto_4ae

    .line 179
    :cond_4fa
    const/4 v5, 0x0

    :goto_4fb
    move/from16 v0, v19

    if-ge v5, v0, :cond_557

    .line 180
    aget v13, v6, v5

    int-to-double v14, v13

    move/from16 v0, v27

    int-to-double v0, v0

    move-wide/from16 v16, v0

    const-wide v20, 0x3f889374bc6a7efaL    # 0.012

    mul-double v16, v16, v20

    cmpg-double v13, v14, v16

    if-gez v13, :cond_515

    .line 179
    :goto_512
    add-int/lit8 v5, v5, 0x1

    goto :goto_4fb

    .line 181
    :cond_515
    new-instance v13, Ldev/palettelab/Detector$Swatch;

    invoke-direct {v13}, Ldev/palettelab/Detector$Swatch;-><init>()V

    .line 182
    aget v14, v6, v5

    int-to-float v14, v14

    move/from16 v0, v27

    int-to-float v15, v0

    div-float/2addr v14, v15

    iput v14, v13, Ldev/palettelab/Detector$Swatch;->share:F

    .line 183
    aget-wide v14, v7, v5

    aget v16, v6, v5

    move/from16 v0, v16

    int-to-long v0, v0

    move-wide/from16 v16, v0

    div-long v14, v14, v16

    long-to-int v14, v14

    shl-int/lit8 v14, v14, 0x10

    aget-wide v16, v8, v5

    aget v15, v6, v5

    int-to-long v0, v15

    move-wide/from16 v20, v0

    div-long v16, v16, v20

    move-wide/from16 v0, v16

    long-to-int v15, v0

    shl-int/lit8 v15, v15, 0x8

    or-int/2addr v14, v15

    aget-wide v16, v9, v5

    aget v15, v6, v5

    int-to-long v0, v15

    move-wide/from16 v20, v0

    div-long v16, v16, v20

    move-wide/from16 v0, v16

    long-to-int v15, v0

    or-int/2addr v14, v15

    iput v14, v13, Ldev/palettelab/Detector$Swatch;->color:I

    .line 184
    move-object/from16 v0, v18

    iget-object v14, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v14, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_512

    .line 186
    :cond_557
    move-object/from16 v0, v18

    iget-object v5, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    new-instance v6, Ldev/palettelab/Detector$1;

    invoke-direct {v6}, Ldev/palettelab/Detector$1;-><init>()V

    invoke-static {v5, v6}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 191
    move/from16 v0, v27

    new-array v0, v0, [I

    move-object/from16 v31, v0

    .line 192
    const/4 v5, -0x1

    move-object/from16 v0, v31

    invoke-static {v0, v5}, Ljava/util/Arrays;->fill([II)V

    .line 193
    move/from16 v0, v27

    new-array v0, v0, [I

    move-object/from16 v32, v0

    .line 194
    new-instance v33, Ljava/util/ArrayList;

    invoke-direct/range {v33 .. v33}, Ljava/util/ArrayList;-><init>()V

    .line 195
    new-instance v34, Ljava/util/ArrayList;

    invoke-direct/range {v34 .. v34}, Ljava/util/ArrayList;-><init>()V

    .line 196
    const/16 v5, 0xa

    move/from16 v0, v27

    int-to-double v6, v0

    const-wide v8, 0x3f747ae147ae147bL    # 0.005

    mul-double/2addr v6, v8

    double-to-int v6, v6

    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v35

    .line 197
    const/4 v8, 0x0

    .line 198
    const/4 v5, 0x0

    move/from16 v26, v5

    :goto_593
    move/from16 v0, v26

    move/from16 v1, v27

    if-ge v0, v1, :cond_6c6

    .line 199
    aget v5, v31, v26

    const/4 v6, -0x1

    if-eq v5, v6, :cond_5a5

    move v5, v8

    .line 198
    :goto_59f
    add-int/lit8 v6, v26, 0x1

    move/from16 v26, v6

    move v8, v5

    goto :goto_593

    .line 200
    :cond_5a5
    aget v36, v4, v26

    const/4 v7, 0x0

    const/4 v6, 0x0

    .line 201
    const/4 v14, 0x0

    const/4 v5, 0x0

    .line 202
    const-wide/16 v24, 0x0

    const-wide/16 v22, 0x0

    const-wide/16 v16, 0x0

    .line 203
    const/4 v9, 0x1

    aput v26, v32, v7

    aput v8, v31, v26

    move-wide/from16 v20, v16

    move v7, v11

    move v15, v12

    move/from16 v19, v6

    move v13, v9

    .line 204
    :goto_5bd
    if-lez v13, :cond_67f

    .line 205
    add-int/lit8 v6, v13, -0x1

    aget v37, v32, v6

    .line 206
    rem-int v16, v37, v12

    div-int v13, v37, v12

    .line 207
    add-int/lit8 v17, v19, 0x1

    .line 208
    move/from16 v0, v16

    if-ge v0, v15, :cond_5cf

    move/from16 v15, v16

    :cond_5cf
    add-int/lit8 v9, v16, 0x1

    if-le v9, v14, :cond_5d6

    add-int/lit8 v9, v16, 0x1

    move v14, v9

    .line 209
    :cond_5d6
    if-ge v13, v7, :cond_887

    move v9, v13

    :goto_5d9
    add-int/lit8 v7, v13, 0x1

    if-le v7, v5, :cond_5df

    add-int/lit8 v5, v13, 0x1

    .line 210
    :cond_5df
    aget v7, v10, v37

    shr-int/lit8 v7, v7, 0x10

    and-int/lit16 v7, v7, 0xff

    int-to-long v0, v7

    move-wide/from16 v38, v0

    add-long v24, v24, v38

    aget v7, v10, v37

    shr-int/lit8 v7, v7, 0x8

    and-int/lit16 v7, v7, 0xff

    int-to-long v0, v7

    move-wide/from16 v38, v0

    add-long v22, v22, v38

    aget v7, v10, v37

    and-int/lit16 v7, v7, 0xff

    int-to-long v0, v7

    move-wide/from16 v38, v0

    add-long v20, v20, v38

    .line 211
    if-lez v16, :cond_884

    add-int/lit8 v7, v37, -0x1

    aget v7, v31, v7

    const/16 v19, -0x1

    move/from16 v0, v19

    if-ne v7, v0, :cond_884

    add-int/lit8 v7, v37, -0x1

    aget v7, v4, v7

    move/from16 v0, v36

    if-ne v7, v0, :cond_884

    add-int/lit8 v7, v37, -0x1

    aput v8, v31, v7

    add-int/lit8 v7, v6, 0x1

    add-int/lit8 v19, v37, -0x1

    aput v19, v32, v6

    .line 212
    :goto_61c
    add-int/lit8 v6, v12, -0x1

    move/from16 v0, v16

    if-ge v0, v6, :cond_881

    add-int/lit8 v6, v37, 0x1

    aget v6, v31, v6

    const/16 v16, -0x1

    move/from16 v0, v16

    if-ne v6, v0, :cond_881

    add-int/lit8 v6, v37, 0x1

    aget v6, v4, v6

    move/from16 v0, v36

    if-ne v6, v0, :cond_881

    add-int/lit8 v6, v37, 0x1

    aput v8, v31, v6

    add-int/lit8 v6, v7, 0x1

    add-int/lit8 v16, v37, 0x1

    aput v16, v32, v7

    .line 213
    :goto_63e
    if-lez v13, :cond_87e

    sub-int v7, v37, v12

    aget v7, v31, v7

    const/16 v16, -0x1

    move/from16 v0, v16

    if-ne v7, v0, :cond_87e

    sub-int v7, v37, v12

    aget v7, v4, v7

    move/from16 v0, v36

    if-ne v7, v0, :cond_87e

    sub-int v7, v37, v12

    aput v8, v31, v7

    add-int/lit8 v7, v6, 0x1

    sub-int v16, v37, v12

    aput v16, v32, v6

    .line 214
    :goto_65c
    add-int/lit8 v6, v11, -0x1

    if-ge v13, v6, :cond_87b

    add-int v6, v37, v12

    aget v6, v31, v6

    const/4 v13, -0x1

    if-ne v6, v13, :cond_87b

    add-int v6, v37, v12

    aget v6, v4, v6

    move/from16 v0, v36

    if-ne v6, v0, :cond_87b

    add-int v6, v37, v12

    aput v8, v31, v6

    add-int/lit8 v6, v7, 0x1

    add-int v13, v37, v12

    aput v13, v32, v7

    :goto_679
    move v7, v9

    move/from16 v19, v17

    move v13, v6

    .line 215
    goto/16 :goto_5bd

    .line 216
    :cond_67f
    const/4 v6, 0x7

    new-array v6, v6, [I

    const/4 v9, 0x0

    aput v36, v6, v9

    const/4 v9, 0x1

    aput v19, v6, v9

    const/4 v9, 0x2

    aput v15, v6, v9

    const/4 v9, 0x3

    aput v7, v6, v9

    const/4 v7, 0x4

    aput v14, v6, v7

    const/4 v7, 0x5

    aput v5, v6, v7

    const/4 v5, 0x6

    aput v8, v6, v5

    move-object/from16 v0, v33

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    const/4 v5, 0x3

    new-array v5, v5, [F

    const/4 v6, 0x0

    move-wide/from16 v0, v24

    long-to-float v7, v0

    move/from16 v0, v19

    int-to-float v9, v0

    div-float/2addr v7, v9

    aput v7, v5, v6

    const/4 v6, 0x1

    move-wide/from16 v0, v22

    long-to-float v7, v0

    move/from16 v0, v19

    int-to-float v9, v0

    div-float/2addr v7, v9

    aput v7, v5, v6

    const/4 v6, 0x2

    move-wide/from16 v0, v20

    long-to-float v7, v0

    move/from16 v0, v19

    int-to-float v9, v0

    div-float/2addr v7, v9

    aput v7, v5, v6

    move-object/from16 v0, v34

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 218
    add-int/lit8 v5, v8, 0x1

    goto/16 :goto_59f

    .line 220
    :cond_6c6
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 221
    const/4 v4, 0x0

    move v5, v4

    :goto_6cd
    invoke-interface/range {v33 .. v33}, Ljava/util/List;->size()I

    move-result v4

    if-ge v5, v4, :cond_72b

    .line 222
    move-object/from16 v0, v33

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [I

    .line 223
    const/4 v7, 0x4

    aget v7, v4, v7

    const/4 v8, 0x2

    aget v8, v4, v8

    sub-int/2addr v7, v8

    const/4 v8, 0x5

    aget v8, v4, v8

    const/4 v9, 0x3

    aget v9, v4, v9

    sub-int/2addr v8, v9

    .line 224
    const/4 v9, 0x1

    aget v9, v4, v9

    move/from16 v0, v35

    if-ge v9, v0, :cond_6f4

    .line 221
    :cond_6f0
    :goto_6f0
    add-int/lit8 v4, v5, 0x1

    move v5, v4

    goto :goto_6cd

    .line 225
    :cond_6f4
    const/4 v9, 0x3

    if-lt v7, v9, :cond_6f0

    const/4 v9, 0x3

    if-lt v8, v9, :cond_6f0

    .line 226
    const/4 v9, 0x1

    aget v9, v4, v9

    int-to-double v14, v9

    const-wide v16, 0x3fbeb851eb851eb8L    # 0.12

    int-to-double v0, v7

    move-wide/from16 v20, v0

    mul-double v16, v16, v20

    int-to-double v8, v8

    mul-double v8, v8, v16

    cmpg-double v7, v14, v8

    if-gez v7, :cond_723

    const/4 v7, 0x1

    aget v4, v4, v7

    int-to-double v8, v4

    const-wide v14, 0x3faeb851eb851eb8L    # 0.06

    move/from16 v0, v27

    int-to-double v0, v0

    move-wide/from16 v16, v0

    mul-double v14, v14, v16

    cmpg-double v4, v8, v14

    if-ltz v4, :cond_6f0

    .line 227
    :cond_723
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6f0

    .line 230
    :cond_72b
    new-instance v4, Ldev/palettelab/Detector$2;

    move-object/from16 v0, v33

    invoke-direct {v4, v0}, Ldev/palettelab/Detector$2;-><init>(Ljava/util/List;)V

    invoke-static {v6, v4}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 233
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v4

    const/16 v5, 0xe

    if-le v4, v5, :cond_878

    new-instance v4, Ljava/util/ArrayList;

    const/4 v5, 0x0

    const/16 v7, 0xe

    invoke-interface {v6, v5, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object v13, v4

    .line 234
    :goto_74a
    invoke-interface/range {v33 .. v33}, Ljava/util/List;->size()I

    move-result v4

    new-array v0, v4, [I

    move-object/from16 v20, v0

    .line 235
    const/4 v4, -0x1

    move-object/from16 v0, v20

    invoke-static {v0, v4}, Ljava/util/Arrays;->fill([II)V

    .line 236
    const/4 v4, 0x0

    move v14, v4

    :goto_75a
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v4

    if-ge v14, v4, :cond_856

    .line 237
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v21

    .line 238
    move-object/from16 v0, v33

    move/from16 v1, v21

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, [I

    .line 239
    move-object/from16 v0, v34

    move/from16 v1, v21

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [F

    .line 240
    new-instance v22, Ldev/palettelab/Detector$Region;

    invoke-direct/range {v22 .. v22}, Ldev/palettelab/Detector$Region;-><init>()V

    .line 241
    add-int/lit8 v5, v14, 0x1

    move-object/from16 v0, v22

    iput v5, v0, Ldev/palettelab/Detector$Region;->id:I

    .line 242
    const/4 v5, 0x0

    aget v5, v4, v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    shl-int/lit8 v5, v5, 0x10

    const/4 v6, 0x1

    aget v6, v4, v6

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    shl-int/lit8 v6, v6, 0x8

    or-int/2addr v5, v6

    const/4 v6, 0x2

    aget v4, v4, v6

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    or-int/2addr v4, v5

    move-object/from16 v0, v22

    iput v4, v0, Ldev/palettelab/Detector$Region;->color:I

    .line 243
    const/4 v4, 0x1

    aget v4, v10, v4

    int-to-float v4, v4

    move/from16 v0, v27

    int-to-float v5, v0

    div-float/2addr v4, v5

    move-object/from16 v0, v22

    iput v4, v0, Ldev/palettelab/Detector$Region;->area:F

    .line 244
    const/4 v4, 0x2

    aget v4, v10, v4

    int-to-float v4, v4

    int-to-float v5, v12

    div-float/2addr v4, v5

    move-object/from16 v0, v22

    iput v4, v0, Ldev/palettelab/Detector$Region;->l:F

    const/4 v4, 0x3

    aget v4, v10, v4

    int-to-float v4, v4

    int-to-float v5, v11

    div-float/2addr v4, v5

    move-object/from16 v0, v22

    iput v4, v0, Ldev/palettelab/Detector$Region;->t:F

    const/4 v4, 0x4

    aget v4, v10, v4

    int-to-float v4, v4

    int-to-float v5, v12

    div-float/2addr v4, v5

    move-object/from16 v0, v22

    iput v4, v0, Ldev/palettelab/Detector$Region;->r:F

    const/4 v4, 0x5

    aget v4, v10, v4

    int-to-float v4, v4

    int-to-float v5, v11

    div-float/2addr v4, v5

    move-object/from16 v0, v22

    iput v4, v0, Ldev/palettelab/Detector$Region;->b:F

    .line 246
    const/4 v4, 0x1

    new-array v0, v4, [F

    move-object/from16 v23, v0

    const/4 v4, 0x1

    new-array v0, v4, [F

    move-object/from16 v24, v0

    const/4 v4, 0x1

    new-array v0, v4, [F

    move-object/from16 v25, v0

    .line 247
    move-object/from16 v0, v22

    iget v4, v0, Ldev/palettelab/Detector$Region;->color:I

    const/4 v5, 0x0

    move-object/from16 v0, v23

    move-object/from16 v1, v24

    move-object/from16 v2, v25

    invoke-static {v4, v0, v1, v2, v5}, Ldev/palettelab/Detector;->oklab(I[F[F[FI)V

    .line 248
    const-wide/16 v16, 0x0

    const/4 v15, 0x0

    .line 249
    const/4 v4, 0x0

    move/from16 v19, v4

    :goto_800
    move/from16 v0, v19

    move/from16 v1, v27

    if-ge v0, v1, :cond_831

    aget v4, v31, v19

    const/4 v5, 0x6

    aget v5, v10, v5

    if-ne v4, v5, :cond_874

    aget v4, v28, v19

    aget v5, v29, v19

    aget v6, v30, v19

    const/4 v7, 0x0

    aget v7, v23, v7

    const/4 v8, 0x0

    aget v8, v24, v8

    const/4 v9, 0x0

    aget v9, v25, v9

    invoke-static/range {v4 .. v9}, Ldev/palettelab/Detector;->d2(FFFFFF)F

    move-result v4

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v4

    add-double v6, v16, v4

    add-int/lit8 v4, v15, 0x1

    :goto_829
    add-int/lit8 v5, v19, 0x1

    move/from16 v19, v5

    move v15, v4

    move-wide/from16 v16, v6

    goto :goto_800

    .line 250
    :cond_831
    if-lez v15, :cond_854

    int-to-double v4, v15

    div-double v4, v16, v4

    const-wide v6, 0x3f9eb851eb851eb8L    # 0.03

    cmpg-double v4, v4, v6

    if-gez v4, :cond_854

    const/4 v4, 0x1

    :goto_840
    move-object/from16 v0, v22

    iput-boolean v4, v0, Ldev/palettelab/Detector$Region;->flat:Z

    .line 251
    move-object/from16 v0, v18

    iget-object v4, v0, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    move-object/from16 v0, v22

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 252
    aput v14, v20, v21

    .line 236
    add-int/lit8 v4, v14, 0x1

    move v14, v4

    goto/16 :goto_75a

    .line 250
    :cond_854
    const/4 v4, 0x0

    goto :goto_840

    .line 254
    :cond_856
    move/from16 v0, v27

    new-array v4, v0, [I

    move-object/from16 v0, v18

    iput-object v4, v0, Ldev/palettelab/Detector$Result;->regionAt:[I

    .line 255
    const/4 v4, 0x0

    :goto_85f
    move/from16 v0, v27

    if-ge v4, v0, :cond_870

    move-object/from16 v0, v18

    iget-object v5, v0, Ldev/palettelab/Detector$Result;->regionAt:[I

    aget v6, v31, v4

    aget v6, v20, v6

    aput v6, v5, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_85f

    :cond_870
    move-object/from16 v4, v18

    .line 256
    goto/16 :goto_39

    :cond_874
    move v4, v15

    move-wide/from16 v6, v16

    goto :goto_829

    :cond_878
    move-object v13, v6

    goto/16 :goto_74a

    :cond_87b
    move v6, v7

    goto/16 :goto_679

    :cond_87e
    move v7, v6

    goto/16 :goto_65c

    :cond_881
    move v6, v7

    goto/16 :goto_63e

    :cond_884
    move v7, v6

    goto/16 :goto_61c

    :cond_887
    move v9, v7

    goto/16 :goto_5d9

    :cond_88a
    move v4, v13

    goto/16 :goto_3cf

    :cond_88d
    move v4, v13

    move v5, v15

    goto/16 :goto_305

    :cond_891
    move v4, v5

    goto/16 :goto_335

    :cond_894
    move-object v10, v9

    goto/16 :goto_208

    :cond_897
    move v7, v11

    move v8, v12

    goto/16 :goto_18c
.end method
