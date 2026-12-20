.class public final Ldev/palettelab/PaletteCore;
.super Ljava/lang/Object;
.source "PaletteCore.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/PaletteCore$Pub;,
        Ldev/palettelab/PaletteCore$Prof;,
        Ldev/palettelab/PaletteCore$Palette;
    }
.end annotation


# static fields
.field private static final HARM:[[D

.field private static final HARM_NAMES:[Ljava/lang/String;

.field private static LAB:[F

.field public static final MOODS:[Ljava/lang/String;

.field private static final PROF:[Ldev/palettelab/PaletteCore$Prof;

.field private static PUB:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Pub;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 14

    .prologue
    .line 45
    const/16 v0, 0x8

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "Analogous"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "Complementary"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "Triad"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "Split"

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "Tetrad"

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "Mono"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "Wide"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "Drift"

    aput-object v2, v0, v1

    sput-object v0, Ldev/palettelab/PaletteCore;->HARM_NAMES:[Ljava/lang/String;

    .line 46
    const/16 v0, 0x8

    new-array v0, v0, [[D

    const/4 v1, 0x0

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_1da

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_1f6

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_212

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_22e

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_24a

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_266

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_282

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const/4 v2, 0x6

    new-array v2, v2, [D

    fill-array-data v2, :array_29e

    aput-object v2, v0, v1

    sput-object v0, Ldev/palettelab/PaletteCore;->HARM:[[D

    .line 49
    const/16 v0, 0x9

    new-array v0, v0, [Ldev/palettelab/PaletteCore$Prof;

    const/4 v13, 0x0

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "soft"

    const-string v3, "Calm"

    const-wide v4, 0x3fd6666666666666L    # 0.35

    const-wide v6, 0x3fed70a3d70a3d71L    # 0.92

    const-wide v8, 0x3fdccccccccccccdL    # 0.45

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x1

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "bold"

    const-string v3, "Bold"

    const-wide v4, 0x3fd3333333333333L    # 0.3

    const-wide v6, 0x3fe999999999999aL    # 0.8

    const-wide v8, 0x3ff4cccccccccccdL    # 1.3

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x2

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "pastel"

    const-string v3, "Pastel"

    const-wide v4, 0x3fe8f5c28f5c28f6L    # 0.78

    const-wide v6, 0x3feeb851eb851eb8L    # 0.96

    const-wide v8, 0x3fd999999999999aL    # 0.4

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x3

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "deep"

    const-string v3, "Dark"

    const-wide v4, 0x3fc3333333333333L    # 0.15

    const-wide v6, 0x3fe4cccccccccccdL    # 0.65

    const-wide v8, 0x3fe999999999999aL    # 0.8

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x4

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "earth"

    const-string v3, "Earthy"

    const-wide v4, 0x3fd3333333333333L    # 0.3

    const-wide v6, 0x3feb333333333333L    # 0.85

    const-wide/high16 v8, 0x3fe0000000000000L    # 0.5

    const-wide/high16 v10, 0x4044000000000000L    # 40.0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x5

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "neon"

    const-string v3, "Neon"

    const-wide v4, 0x3fe3333333333333L    # 0.6

    const-wide v6, 0x3feccccccccccccdL    # 0.9

    const-wide v8, 0x3ff999999999999aL    # 1.6

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x6

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "retro"

    const-string v3, "Vintage"

    const-wide v4, 0x3fd851eb851eb852L    # 0.38

    const-wide v6, 0x3fec28f5c28f5c29L    # 0.88

    const-wide v8, 0x3fe199999999999aL    # 0.55

    const-wide/high16 v10, 0x402e000000000000L    # 15.0

    const/4 v12, 0x0

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/4 v13, 0x7

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "text on dark"

    const-string v3, "Calm"

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const-wide v8, 0x3fe999999999999aL    # 0.8

    const-wide/16 v10, 0x0

    const/4 v12, 0x6

    new-array v12, v12, [D

    fill-array-data v12, :array_2ba

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    const/16 v13, 0x8

    new-instance v1, Ldev/palettelab/PaletteCore$Prof;

    const-string v2, "text on light"

    const-string v3, "Calm"

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const-wide v8, 0x3fe999999999999aL    # 0.8

    const-wide/16 v10, 0x0

    const/4 v12, 0x6

    new-array v12, v12, [D

    fill-array-data v12, :array_2d6

    invoke-direct/range {v1 .. v12}, Ldev/palettelab/PaletteCore$Prof;-><init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V

    aput-object v1, v0, v13

    sput-object v0, Ldev/palettelab/PaletteCore;->PROF:[Ldev/palettelab/PaletteCore$Prof;

    .line 60
    const/16 v0, 0xd

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "All"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "Easy to read"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "Books & art"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "Brands"

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "Screen themes"

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "Vision research"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "Calm"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "Bold"

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "Pastel"

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "Dark"

    aput-object v2, v0, v1

    const/16 v1, 0xa

    const-string v2, "Earthy"

    aput-object v2, v0, v1

    const/16 v1, 0xb

    const-string v2, "Neon"

    aput-object v2, v0, v1

    const/16 v1, 0xc

    const-string v2, "Vintage"

    aput-object v2, v0, v1

    sput-object v0, Ldev/palettelab/PaletteCore;->MOODS:[Ljava/lang/String;

    return-void

    .line 46
    nop

    :array_1da
    .array-data 8
        0x0
        -0x3fc7000000000000L    # -25.0
        0x4039000000000000L    # 25.0
        -0x3fb7000000000000L    # -50.0
        0x4049000000000000L    # 50.0
        0x4028000000000000L    # 12.0
    .end array-data

    :array_1f6
    .array-data 8
        0x0
        0x4066800000000000L    # 180.0
        0x402e000000000000L    # 15.0
        0x4068600000000000L    # 195.0
        -0x3fd2000000000000L    # -15.0
        0x4064a00000000000L    # 165.0
    .end array-data

    :array_212
    .array-data 8
        0x0
        0x405e000000000000L    # 120.0
        0x406e000000000000L    # 240.0
        0x4034000000000000L    # 20.0
        0x4061800000000000L    # 140.0
        0x4070400000000000L    # 260.0
    .end array-data

    :array_22e
    .array-data 8
        0x0
        0x4062c00000000000L    # 150.0
        0x406a400000000000L    # 210.0
        0x4034000000000000L    # 20.0
        0x4064a00000000000L    # 165.0
        0x406c200000000000L    # 225.0
    .end array-data

    :array_24a
    .array-data 8
        0x0
        0x4056800000000000L    # 90.0
        0x4066800000000000L    # 180.0
        0x4070e00000000000L    # 270.0
        0x403e000000000000L    # 30.0
        0x406a400000000000L    # 210.0
    .end array-data

    :array_266
    .array-data 8
        0x0
        0x4018000000000000L    # 6.0
        -0x3fe8000000000000L    # -6.0
        0x4028000000000000L    # 12.0
        -0x3fd8000000000000L    # -12.0
        0x0
    .end array-data

    :array_282
    .array-data 8
        0x0
        0x404e000000000000L    # 60.0
        0x405e000000000000L    # 120.0
        0x4066800000000000L    # 180.0
        0x406e000000000000L    # 240.0
        0x4072c00000000000L    # 300.0
    .end array-data

    :array_29e
    .array-data 8
        0x0
        0x4034000000000000L    # 20.0
        0x4044000000000000L    # 40.0
        0x404e000000000000L    # 60.0
        0x4054000000000000L    # 80.0
        0x4059000000000000L    # 100.0
    .end array-data

    .line 49
    :array_2ba
    .array-data 8
        0x3fc999999999999aL    # 0.2
        0x3fedc28f5c28f5c3L    # 0.93
        0x3fe6666666666666L    # 0.7
        0x3fe0000000000000L    # 0.5
        0x3feb333333333333L    # 0.85
        0x3fe3333333333333L    # 0.6
    .end array-data

    :array_2d6
    .array-data 8
        0x3feeb851eb851eb8L    # 0.96
        0x3fd3333333333333L    # 0.3
        0x3fe199999999999aL    # 0.55
        0x3fdccccccccccccdL    # 0.45
        0x3fc999999999999aL    # 0.2
        0x3fe6666666666666L    # 0.7
    .end array-data
.end method

.method private constructor <init>()V
    .registers 1

    .prologue
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static ab([D)[D
    .registers 13

    .prologue
    const/4 v4, 0x0

    const-wide v10, 0x4066800000000000L    # 180.0

    const-wide v8, 0x400921fb54442d18L    # Math.PI

    const/4 v6, 0x2

    const/4 v1, 0x1

    .line 178
    const/4 v0, 0x3

    new-array v0, v0, [D

    aget-wide v2, p0, v4

    aput-wide v2, v0, v4

    aget-wide v2, p0, v1

    aget-wide v4, p0, v6

    mul-double/2addr v4, v8

    div-double/2addr v4, v10

    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    move-result-wide v4

    mul-double/2addr v2, v4

    aput-wide v2, v0, v1

    aget-wide v2, p0, v1

    aget-wide v4, p0, v6

    mul-double/2addr v4, v8

    div-double/2addr v4, v10

    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    move-result-wide v4

    mul-double/2addr v2, v4

    aput-wide v2, v0, v6

    return-object v0
.end method

.method static clamp(DDD)D
    .registers 8

    .prologue
    .line 66
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    invoke-static {p4, p5, v0, v1}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    return-wide v0
.end method

.method public static contrast([I[I)D
    .registers 10

    .prologue
    const-wide v6, 0x3fa999999999999aL    # 0.05

    .line 123
    invoke-static {p0}, Ldev/palettelab/PaletteCore;->lum([I)D

    move-result-wide v0

    invoke-static {p1}, Ldev/palettelab/PaletteCore;->lum([I)D

    move-result-wide v2

    .line 124
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v4

    add-double/2addr v4, v6

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    add-double/2addr v0, v6

    div-double v0, v4, v0

    return-wide v0
.end method

.method public static exportAeScript(Ljava/util/List;)Ljava/lang/String;
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    const/16 v7, 0x5d

    const/4 v2, 0x0

    const/16 v6, 0x2c

    .line 279
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v0, "["

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move v1, v2

    .line 280
    :goto_d
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v1, v0, :cond_57

    .line 281
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v0

    .line 282
    if-lez v1, :cond_22

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 283
    :cond_22
    const/16 v4, 0x5b

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    aget v5, v0, v2

    invoke-static {v5}, Ldev/palettelab/PaletteCore;->num4(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    const/4 v5, 0x1

    aget v5, v0, v5

    invoke-static {v5}, Ldev/palettelab/PaletteCore;->num4(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    const/4 v5, 0x2

    aget v0, v0, v5

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->num4(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 280
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_d

    .line 285
    :cond_57
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 286
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "var c=app.project.activeItem;\nif(!(c instanceof CompItem)){alert(\"Open a composition first.\");}else{\napp.beginUndoGroup(\"Place palette\");\nvar cols="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ";\nvar w=c.width/cols.length,h=Math.round(c.height*0.1);\nfor(var i=0;i<cols.length;i++){var l=c.layers.addSolid(cols[i],\"Color \"+(i+1),Math.round(w),h,1);\nl.property(\"Position\").setValue([w*(i+0.5),c.height-h/2]);l.guideLayer=true;}\napp.endUndoGroup();}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static exportAse(Ljava/util/List;)[B
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;)[B"
        }
    .end annotation

    .prologue
    const/4 v1, 0x0

    .line 299
    :try_start_1
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 300
    new-instance v4, Ljava/io/DataOutputStream;

    invoke-direct {v4, v3}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    move v2, v1

    .line 301
    :goto_c
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v2, v0, :cond_87

    .line 302
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Color "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    add-int/lit8 v5, v2, 0x1

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 303
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v5}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 304
    new-instance v6, Ljava/io/DataOutputStream;

    invoke-direct {v6, v5}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 305
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v7

    add-int/lit8 v7, v7, 0x1

    invoke-virtual {v6, v7}, Ljava/io/DataOutputStream;->writeShort(I)V

    .line 306
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v7

    array-length v8, v7

    move v0, v1

    :goto_40
    if-ge v0, v8, :cond_4a

    aget-char v9, v7, v0

    invoke-virtual {v6, v9}, Ljava/io/DataOutputStream;->writeShort(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_40

    .line 307
    :cond_4a
    const/4 v0, 0x0

    invoke-virtual {v6, v0}, Ljava/io/DataOutputStream;->writeShort(I)V

    .line 308
    const-string v0, "RGB "

    invoke-virtual {v6, v0}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 309
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v7

    .line 310
    array-length v8, v7

    move v0, v1

    :goto_5f
    if-ge v0, v8, :cond_6d

    aget v9, v7, v0

    int-to-float v9, v9

    const/high16 v10, 0x437f0000    # 255.0f

    div-float/2addr v9, v10

    invoke-virtual {v6, v9}, Ljava/io/DataOutputStream;->writeFloat(F)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_5f

    .line 311
    :cond_6d
    const/4 v0, 0x0

    invoke-virtual {v6, v0}, Ljava/io/DataOutputStream;->writeShort(I)V

    .line 312
    const/4 v0, 0x1

    invoke-virtual {v4, v0}, Ljava/io/DataOutputStream;->writeShort(I)V

    .line 313
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v0

    invoke-virtual {v4, v0}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 314
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/io/DataOutputStream;->write([B)V

    .line 301
    add-int/lit8 v0, v2, 0x1

    move v2, v0

    goto :goto_c

    .line 316
    :cond_87
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 317
    new-instance v1, Ljava/io/DataOutputStream;

    invoke-direct {v1, v0}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 318
    const-string v2, "ASEF"

    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 319
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->writeShort(I)V

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->writeShort(I)V

    .line 320
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 321
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->write([B)V

    .line 322
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B
    :try_end_af
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_af} :catch_b1

    move-result-object v0

    return-object v0

    .line 323
    :catch_b1
    move-exception v0

    .line 324
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public static exportCss(Ljava/util/List;)Ljava/lang/String;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 266
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v0, ":root{\n"

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 267
    const/4 v0, 0x0

    move v1, v0

    :goto_9
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v1, v0, :cond_34

    const-string v0, "  --color-"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    add-int/lit8 v3, v1, 0x1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, ": "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, ";\n"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_9

    .line 268
    :cond_34
    const-string v0, "}"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static exportHex(Ljava/util/List;)Ljava/lang/String;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 260
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 261
    const/4 v0, 0x0

    move v1, v0

    :goto_7
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v1, v0, :cond_25

    if-lez v1, :cond_14

    const-string v0, ", "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_7

    .line 262
    :cond_25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static gam(D)D
    .registers 6

    .prologue
    .line 65
    const-wide v0, 0x3f69a5c37387b719L    # 0.0031308

    cmpg-double v0, p0, v0

    if-gtz v0, :cond_10

    const-wide v0, 0x4029d70a3d70a3d7L    # 12.92

    mul-double/2addr v0, p0

    :goto_f
    return-wide v0

    :cond_10
    const-wide v0, 0x3ff0e147ae147ae1L    # 1.055

    const-wide v2, 0x3fdaaaaaaaaaaaabL    # 0.4166666666666667

    invoke-static {p0, p1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    mul-double/2addr v0, v2

    const-wide v2, 0x3fac28f5c28f5c29L    # 0.055

    sub-double/2addr v0, v2

    goto :goto_f
.end method

.method public static gen(Ljava/lang/String;)Ljava/util/List;
    .registers 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;"
        }
    .end annotation

    .prologue
    .line 183
    invoke-static/range {p0 .. p0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v17

    .line 184
    invoke-static/range {v17 .. v17}, Ldev/palettelab/PaletteCore;->r2l([I)[D

    move-result-object v2

    .line 185
    const/4 v3, 0x0

    aget-wide v4, v2, v3

    const/4 v3, 0x1

    aget-wide v18, v2, v3

    const/4 v3, 0x2

    aget-wide v20, v2, v3

    .line 186
    invoke-static {v2}, Ldev/palettelab/PaletteCore;->ab([D)[D

    move-result-object v22

    .line 187
    new-instance v23, Ljava/util/ArrayList;

    invoke-direct/range {v23 .. v23}, Ljava/util/ArrayList;-><init>()V

    .line 188
    const/4 v2, 0x0

    move v8, v2

    :goto_1c
    sget-object v2, Ldev/palettelab/PaletteCore;->HARM:[[D

    array-length v2, v2

    if-ge v8, v2, :cond_1ae

    .line 189
    sget-object v2, Ldev/palettelab/PaletteCore;->HARM:[[D

    aget-object v24, v2, v8

    .line 190
    sget-object v25, Ldev/palettelab/PaletteCore;->PROF:[Ldev/palettelab/PaletteCore$Prof;

    move-object/from16 v0, v25

    array-length v0, v0

    move/from16 v26, v0

    const/4 v2, 0x0

    move/from16 v16, v2

    :goto_2f
    move/from16 v0, v16

    move/from16 v1, v26

    if-ge v0, v1, :cond_1a9

    aget-object v27, v25, v16

    .line 191
    const/4 v2, 0x4

    move v15, v2

    :goto_39
    const/4 v2, 0x6

    if-gt v15, v2, :cond_1a3

    .line 192
    move-object/from16 v0, v27

    iget-object v2, v0, Ldev/palettelab/PaletteCore$Prof;->fix:[D

    if-eqz v2, :cond_c3

    const/4 v2, 0x1

    move v9, v2

    .line 193
    :goto_44
    const/4 v2, 0x0

    move v14, v2

    :goto_46
    if-ge v14, v9, :cond_19e

    .line 194
    new-array v10, v15, [[D

    .line 195
    const/4 v2, 0x0

    move v11, v2

    :goto_4c
    if-ge v11, v15, :cond_da

    .line 196
    const/4 v2, 0x1

    if-le v15, v2, :cond_c7

    int-to-double v2, v11

    add-int/lit8 v4, v15, -0x1

    int-to-double v4, v4

    div-double/2addr v2, v4

    .line 197
    :goto_56
    move-object/from16 v0, v27

    iget-object v4, v0, Ldev/palettelab/PaletteCore$Prof;->fix:[D

    if-eqz v4, :cond_ca

    move-object/from16 v0, v27

    iget-object v2, v0, Ldev/palettelab/PaletteCore$Prof;->fix:[D

    aget-wide v2, v2, v11

    .line 198
    :goto_62
    const/4 v4, 0x3

    new-array v12, v4, [D

    const/4 v4, 0x0

    aput-wide v2, v12, v4

    const/4 v13, 0x1

    const-wide v2, 0x3f9eb851eb851eb8L    # 0.03

    .line 199
    move-wide/from16 v0, v18

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    move-object/from16 v0, v27

    iget-wide v4, v0, Ldev/palettelab/PaletteCore$Prof;->c:D

    mul-double/2addr v2, v4

    const-wide v4, 0x3fe999999999999aL    # 0.8

    const-wide v6, 0x3fd999999999999aL    # 0.4

    int-to-double v0, v11

    move-wide/from16 v28, v0

    const-wide v30, 0x4000cccccccccccdL    # 2.1

    mul-double v28, v28, v30

    invoke-static/range {v28 .. v29}, Ljava/lang/Math;->sin(D)D

    move-result-wide v28

    mul-double v6, v6, v28

    add-double/2addr v4, v6

    mul-double/2addr v2, v4

    const-wide v4, 0x3f947ae147ae147bL    # 0.02

    const-wide v6, 0x3fd7ae147ae147aeL    # 0.37

    invoke-static/range {v2 .. v7}, Ldev/palettelab/PaletteCore;->clamp(DDD)D

    move-result-wide v2

    aput-wide v2, v12, v13

    const/4 v2, 0x2

    aget-wide v4, v24, v11

    add-double v4, v4, v20

    move-object/from16 v0, v27

    iget-wide v6, v0, Ldev/palettelab/PaletteCore$Prof;->h:D

    add-double/2addr v4, v6

    const-wide v6, 0x4076800000000000L    # 360.0

    add-double/2addr v4, v6

    const-wide v6, 0x4076800000000000L    # 360.0

    rem-double/2addr v4, v6

    aput-wide v4, v12, v2

    aput-object v12, v10, v11

    .line 195
    add-int/lit8 v2, v11, 0x1

    move v11, v2

    goto :goto_4c

    .line 192
    :cond_c3
    const/4 v2, 0x2

    move v9, v2

    goto/16 :goto_44

    .line 196
    :cond_c7
    const-wide/16 v2, 0x0

    goto :goto_56

    .line 197
    :cond_ca
    move-object/from16 v0, v27

    iget-wide v4, v0, Ldev/palettelab/PaletteCore$Prof;->l0:D

    move-object/from16 v0, v27

    iget-wide v6, v0, Ldev/palettelab/PaletteCore$Prof;->l1:D

    move-object/from16 v0, v27

    iget-wide v12, v0, Ldev/palettelab/PaletteCore$Prof;->l0:D

    sub-double/2addr v6, v12

    mul-double/2addr v2, v6

    add-double/2addr v2, v4

    goto :goto_62

    .line 202
    :cond_da
    const/4 v2, 0x1

    if-ne v14, v2, :cond_fd

    .line 203
    new-array v4, v15, [[D

    .line 204
    const/4 v7, 0x0

    .line 205
    const/4 v3, 0x0

    add-int/lit8 v2, v15, -0x1

    move v5, v2

    move v6, v3

    :goto_e5
    if-gt v6, v5, :cond_fc

    add-int/lit8 v3, v7, 0x1

    aget-object v2, v10, v6

    aput-object v2, v4, v7

    if-eq v6, v5, :cond_242

    add-int/lit8 v2, v3, 0x1

    aget-object v7, v10, v5

    aput-object v7, v4, v3

    :goto_f5
    add-int/lit8 v6, v6, 0x1

    add-int/lit8 v3, v5, -0x1

    move v5, v3

    move v7, v2

    goto :goto_e5

    :cond_fc
    move-object v10, v4

    .line 208
    :cond_fd
    new-array v0, v15, [[I

    move-object/from16 v28, v0

    .line 209
    const/4 v2, 0x0

    move v11, v2

    :goto_103
    if-ge v11, v15, :cond_11e

    aget-object v2, v10, v11

    const/4 v3, 0x0

    aget-wide v2, v2, v3

    aget-object v4, v10, v11

    const/4 v5, 0x1

    aget-wide v4, v4, v5

    aget-object v6, v10, v11

    const/4 v7, 0x2

    aget-wide v6, v6, v7

    invoke-static/range {v2 .. v7}, Ldev/palettelab/PaletteCore;->l2r(DDD)[I

    move-result-object v2

    aput-object v2, v28, v11

    add-int/lit8 v2, v11, 0x1

    move v11, v2

    goto :goto_103

    .line 210
    :cond_11e
    const/4 v13, 0x0

    const-wide/high16 v10, 0x4022000000000000L    # 9.0

    .line 211
    const/4 v12, 0x0

    :goto_122
    if-ge v12, v15, :cond_154

    .line 212
    aget-object v2, v28, v12

    invoke-static {v2}, Ldev/palettelab/PaletteCore;->r2l([I)[D

    move-result-object v2

    invoke-static {v2}, Ldev/palettelab/PaletteCore;->ab([D)[D

    move-result-object v6

    .line 213
    const/4 v2, 0x0

    aget-wide v2, v6, v2

    const/4 v4, 0x0

    aget-wide v4, v22, v4

    sub-double/2addr v2, v4

    const/4 v4, 0x1

    aget-wide v4, v6, v4

    const/4 v7, 0x1

    aget-wide v30, v22, v7

    sub-double v4, v4, v30

    const/4 v7, 0x2

    aget-wide v6, v6, v7

    const/16 v29, 0x2

    aget-wide v30, v22, v29

    sub-double v6, v6, v30

    invoke-static/range {v2 .. v7}, Ldev/palettelab/PaletteCore;->hypot3(DDD)D

    move-result-wide v2

    .line 214
    cmpg-double v4, v2, v10

    if-gez v4, :cond_23e

    move v4, v12

    .line 211
    :goto_14f
    add-int/lit8 v12, v12, 0x1

    move-wide v10, v2

    move v13, v4

    goto :goto_122

    .line 216
    :cond_154
    aput-object v17, v28, v13

    .line 217
    new-instance v2, Ldev/palettelab/PaletteCore$Palette;

    invoke-direct {v2}, Ldev/palettelab/PaletteCore$Palette;-><init>()V

    .line 218
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Ldev/palettelab/PaletteCore;->HARM_NAMES:[Ljava/lang/String;

    aget-object v4, v4, v8

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, v27

    iget-object v4, v0, Ldev/palettelab/PaletteCore$Prof;->n:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Ldev/palettelab/PaletteCore$Palette;->name:Ljava/lang/String;

    move-object/from16 v0, v27

    iget-object v3, v0, Ldev/palettelab/PaletteCore$Prof;->m:Ljava/lang/String;

    iput-object v3, v2, Ldev/palettelab/PaletteCore$Palette;->mood:Ljava/lang/String;

    iput v15, v2, Ldev/palettelab/PaletteCore$Palette;->n:I

    iput-wide v10, v2, Ldev/palettelab/PaletteCore$Palette;->d:D

    .line 219
    move-object/from16 v0, v28

    invoke-static {v0, v15}, Ldev/palettelab/PaletteCore;->readable([[II)Z

    move-result v3

    iput-boolean v3, v2, Ldev/palettelab/PaletteCore$Palette;->readable:Z

    .line 220
    invoke-static/range {v28 .. v28}, Ldev/palettelab/PaletteCore;->hexes([[I)[Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Ldev/palettelab/PaletteCore$Palette;->cols:[Ljava/lang/String;

    .line 221
    move-object/from16 v0, v23

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 193
    add-int/lit8 v2, v14, 0x1

    move v14, v2

    goto/16 :goto_46

    .line 191
    :cond_19e
    add-int/lit8 v2, v15, 0x1

    move v15, v2

    goto/16 :goto_39

    .line 190
    :cond_1a3
    add-int/lit8 v2, v16, 0x1

    move/from16 v16, v2

    goto/16 :goto_2f

    .line 188
    :cond_1a9
    add-int/lit8 v2, v8, 0x1

    move v8, v2

    goto/16 :goto_1c

    .line 226
    :cond_1ae
    sget-object v2, Ldev/palettelab/PaletteCore;->PUB:Ljava/util/List;

    if-eqz v2, :cond_233

    .line 227
    sget-object v2, Ldev/palettelab/PaletteCore;->PUB:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_1b8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_233

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/palettelab/PaletteCore$Pub;

    .line 228
    const/4 v6, 0x0

    const-wide/high16 v4, 0x4022000000000000L    # 9.0

    .line 229
    const/4 v3, 0x0

    :goto_1c8
    iget v8, v2, Ldev/palettelab/PaletteCore$Pub;->n:I

    if-ge v3, v8, :cond_1fe

    .line 230
    iget v8, v2, Ldev/palettelab/PaletteCore$Pub;->o:I

    add-int/2addr v8, v3

    mul-int/lit8 v8, v8, 0x3

    .line 231
    sget-object v9, Ldev/palettelab/PaletteCore;->LAB:[F

    aget v9, v9, v8

    float-to-double v10, v9

    const/4 v9, 0x0

    aget-wide v12, v22, v9

    sub-double/2addr v10, v12

    sget-object v9, Ldev/palettelab/PaletteCore;->LAB:[F

    add-int/lit8 v12, v8, 0x1

    aget v9, v9, v12

    float-to-double v12, v9

    const/4 v9, 0x1

    aget-wide v14, v22, v9

    sub-double/2addr v12, v14

    sget-object v9, Ldev/palettelab/PaletteCore;->LAB:[F

    add-int/lit8 v8, v8, 0x2

    aget v8, v9, v8

    float-to-double v8, v8

    const/4 v14, 0x2

    aget-wide v14, v22, v14

    sub-double/2addr v8, v14

    .line 232
    mul-double/2addr v10, v10

    mul-double/2addr v12, v12

    add-double/2addr v10, v12

    mul-double/2addr v8, v8

    add-double/2addr v8, v10

    .line 233
    cmpg-double v10, v8, v4

    if-gez v10, :cond_1fb

    move-wide v4, v8

    move v6, v3

    .line 229
    :cond_1fb
    add-int/lit8 v3, v3, 0x1

    goto :goto_1c8

    .line 235
    :cond_1fe
    iget-object v3, v2, Ldev/palettelab/PaletteCore$Pub;->rgb:[[I

    invoke-virtual {v3}, [[I->clone()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [[I

    .line 236
    aput-object v17, v3, v6

    .line 237
    new-instance v6, Ldev/palettelab/PaletteCore$Palette;

    invoke-direct {v6}, Ldev/palettelab/PaletteCore$Palette;-><init>()V

    .line 238
    iget-object v8, v2, Ldev/palettelab/PaletteCore$Pub;->name:Ljava/lang/String;

    iput-object v8, v6, Ldev/palettelab/PaletteCore$Palette;->name:Ljava/lang/String;

    iget-object v8, v2, Ldev/palettelab/PaletteCore$Pub;->mood:Ljava/lang/String;

    iput-object v8, v6, Ldev/palettelab/PaletteCore$Palette;->mood:Ljava/lang/String;

    iget v8, v2, Ldev/palettelab/PaletteCore$Pub;->n:I

    iput v8, v6, Ldev/palettelab/PaletteCore$Palette;->n:I

    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v4

    iput-wide v4, v6, Ldev/palettelab/PaletteCore$Palette;->d:D

    .line 239
    iget v2, v2, Ldev/palettelab/PaletteCore$Pub;->n:I

    invoke-static {v3, v2}, Ldev/palettelab/PaletteCore;->readable([[II)Z

    move-result v2

    iput-boolean v2, v6, Ldev/palettelab/PaletteCore$Palette;->readable:Z

    .line 240
    invoke-static {v3}, Ldev/palettelab/PaletteCore;->hexes([[I)[Ljava/lang/String;

    move-result-object v2

    iput-object v2, v6, Ldev/palettelab/PaletteCore$Palette;->cols:[Ljava/lang/String;

    .line 241
    move-object/from16 v0, v23

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1b8

    .line 244
    :cond_233
    new-instance v2, Ldev/palettelab/PaletteCore$1;

    invoke-direct {v2}, Ldev/palettelab/PaletteCore$1;-><init>()V

    move-object/from16 v0, v23

    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 247
    return-object v23

    :cond_23e
    move-wide v2, v10

    move v4, v13

    goto/16 :goto_14f

    :cond_242
    move v2, v3

    goto/16 :goto_f5
.end method

.method public static h2r(Ljava/lang/String;)[I
    .registers 9

    .prologue
    const/4 v7, 0x3

    const/4 v1, 0x0

    .line 72
    const-string v0, "#"

    const-string v2, ""

    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-ne v2, v7, :cond_2d

    .line 74
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v3

    array-length v4, v3

    move v0, v1

    :goto_1b
    if-ge v0, v4, :cond_29

    aget-char v5, v3, v0

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1b

    .line 76
    :cond_29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 78
    :cond_2d
    const/16 v2, 0x10

    invoke-static {v0, v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v0

    .line 79
    new-array v2, v7, [I

    shr-int/lit8 v3, v0, 0x10

    and-int/lit16 v3, v3, 0xff

    aput v3, v2, v1

    const/4 v1, 0x1

    shr-int/lit8 v3, v0, 0x8

    and-int/lit16 v3, v3, 0xff

    aput v3, v2, v1

    const/4 v1, 0x2

    and-int/lit16 v0, v0, 0xff

    aput v0, v2, v1

    return-object v2
.end method

.method private static hexes([[I)[Ljava/lang/String;
    .registers 4

    .prologue
    .line 253
    array-length v0, p0

    new-array v1, v0, [Ljava/lang/String;

    .line 254
    const/4 v0, 0x0

    :goto_4
    array-length v2, v1

    if-ge v0, v2, :cond_12

    aget-object v2, p0, v0

    invoke-static {v2}, Ldev/palettelab/PaletteCore;->r2h([I)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    .line 255
    :cond_12
    return-object v1
.end method

.method private static hypot3(DDD)D
    .registers 10

    .prologue
    .line 250
    mul-double v0, p0, p0

    mul-double v2, p2, p2

    add-double/2addr v0, v2

    mul-double v2, p4, p4

    add-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    return-wide v0
.end method

.method public static inkIsBlack(Ljava/lang/String;)Z
    .registers 6

    .prologue
    const/4 v4, 0x3

    .line 128
    invoke-static {p0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v0

    .line 129
    new-array v1, v4, [I

    fill-array-data v1, :array_20

    invoke-static {v0, v1}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v2

    new-array v1, v4, [I

    fill-array-data v1, :array_2a

    invoke-static {v0, v1}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v0

    cmpl-double v0, v2, v0

    if-lez v0, :cond_1d

    const/4 v0, 0x1

    :goto_1c
    return v0

    :cond_1d
    const/4 v0, 0x0

    goto :goto_1c

    nop

    :array_20
    .array-data 4
        0x0
        0x0
        0x0
    .end array-data

    :array_2a
    .array-data 4
        0xff
        0xff
        0xff
    .end array-data
.end method

.method public static l2r(DDD)[I
    .registers 20

    .prologue
    .line 103
    :goto_0
    const-wide v0, 0x400921fb54442d18L    # Math.PI

    mul-double v0, v0, p4

    const-wide v2, 0x4066800000000000L    # 180.0

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    mul-double v0, v0, p2

    const-wide v2, 0x400921fb54442d18L    # Math.PI

    mul-double v2, v2, p4

    const-wide v4, 0x4066800000000000L    # 180.0

    div-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    move-result-wide v2

    mul-double v2, v2, p2

    .line 104
    const-wide v4, 0x3fd95d9920068c8aL    # 0.3963377774

    mul-double/2addr v4, v0

    add-double/2addr v4, p0

    const-wide v6, 0x3fcb9f751ffa8cc8L    # 0.2158037573

    mul-double/2addr v6, v2

    add-double/2addr v4, v6

    const-wide/high16 v6, 0x4008000000000000L    # 3.0

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v4

    .line 105
    const-wide v6, 0x3fbb06117feec881L    # 0.1055613458

    mul-double/2addr v6, v0

    sub-double v6, p0, v6

    const-wide v8, 0x3fb058bf3fe39e34L    # 0.0638541728

    mul-double/2addr v8, v2

    sub-double/2addr v6, v8

    const-wide/high16 v8, 0x4008000000000000L    # 3.0

    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v6

    .line 106
    const-wide v8, 0x3fb6e86f5fdf38b5L    # 0.0894841775

    mul-double/2addr v0, v8

    sub-double v0, p0, v0

    const-wide v8, 0x3ff4a9ecbffeaa8dL    # 1.291485548

    mul-double/2addr v2, v8

    sub-double/2addr v0, v2

    const-wide/high16 v2, 0x4008000000000000L    # 3.0

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    .line 107
    const/4 v2, 0x3

    new-array v8, v2, [D

    const/4 v2, 0x0

    const-wide v10, 0x40104e955dc3d73aL    # 4.0767416621

    mul-double/2addr v10, v4

    const-wide v12, 0x400a76317ea9de73L    # 3.3077115913

    mul-double/2addr v12, v6

    sub-double/2addr v10, v12

    const-wide v12, 0x3fcd906c3222ffefL    # 0.2309699292

    mul-double/2addr v12, v0

    add-double/2addr v10, v12

    aput-wide v10, v8, v2

    const/4 v2, 0x1

    const-wide v10, -0x400bb47a59d3d501L    # -1.2684380046

    mul-double/2addr v10, v4

    const-wide v12, 0x4004e0c87d01bf65L    # 2.6097574011

    mul-double/2addr v12, v6

    add-double/2addr v10, v12

    const-wide v12, 0x3fd5d82d4f5d4f2aL    # 0.3413193965

    mul-double/2addr v12, v0

    sub-double/2addr v10, v12

    aput-wide v10, v8, v2

    const/4 v2, 0x2

    const-wide v10, -0x408ed015a91ff98fL    # -0.0041960863

    mul-double/2addr v4, v10

    const-wide v10, 0x3fe68267c131178dL    # 0.7034186147

    mul-double/2addr v6, v10

    sub-double/2addr v4, v6

    const-wide v6, 0x3ffb5263caef6bcdL    # 1.707614701

    mul-double/2addr v0, v6

    add-double/2addr v0, v4

    aput-wide v0, v8, v2

    .line 110
    const-wide v0, 0x3f60624dd2f1a9fcL    # 0.002

    cmpg-double v0, p2, v0

    if-gez v0, :cond_fb

    const/4 v0, 0x1

    .line 111
    :goto_b6
    if-nez v0, :cond_d2

    const/4 v0, 0x1

    array-length v2, v8

    const/4 v1, 0x0

    :goto_bb
    if-ge v1, v2, :cond_d2

    aget-wide v4, v8, v1

    const-wide v6, -0x40af9db22d0e5604L    # -0.001

    cmpl-double v3, v4, v6

    if-ltz v3, :cond_d1

    const-wide v6, 0x3ff004189374bc6aL    # 1.001

    cmpg-double v3, v4, v6

    if-lez v3, :cond_fd

    :cond_d1
    const/4 v0, 0x0

    .line 112
    :cond_d2
    if-eqz v0, :cond_100

    .line 113
    const/4 v0, 0x3

    new-array v7, v0, [I

    .line 114
    const/4 v0, 0x0

    move v6, v0

    :goto_d9
    const/4 v0, 0x3

    if-ge v6, v0, :cond_109

    const-wide v10, 0x406fe00000000000L    # 255.0

    aget-wide v0, v8, v6

    const-wide/16 v2, 0x0

    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v0 .. v5}, Ldev/palettelab/PaletteCore;->clamp(DDD)D

    move-result-wide v0

    invoke-static {v0, v1}, Ldev/palettelab/PaletteCore;->gam(D)D

    move-result-wide v0

    mul-double/2addr v0, v10

    invoke-static {v0, v1}, Ldev/palettelab/PaletteCore;->round(D)J

    move-result-wide v0

    long-to-int v0, v0

    aput v0, v7, v6

    add-int/lit8 v0, v6, 0x1

    move v6, v0

    goto :goto_d9

    .line 110
    :cond_fb
    const/4 v0, 0x0

    goto :goto_b6

    .line 111
    :cond_fd
    add-int/lit8 v1, v1, 0x1

    goto :goto_bb

    .line 117
    :cond_100
    const-wide v0, 0x3fedc28f5c28f5c3L    # 0.93

    mul-double p2, p2, v0

    .line 118
    goto/16 :goto_0

    .line 115
    :cond_109
    return-object v7
.end method

.method static lin(D)D
    .registers 6

    .prologue
    .line 64
    const-wide v0, 0x3fa4b5dcc63f1412L    # 0.04045

    cmpg-double v0, p0, v0

    if-gtz v0, :cond_11

    const-wide v0, 0x4029d70a3d70a3d7L    # 12.92

    div-double v0, p0, v0

    :goto_10
    return-wide v0

    :cond_11
    const-wide v0, 0x3fac28f5c28f5c29L    # 0.055

    add-double/2addr v0, p0

    const-wide v2, 0x3ff0e147ae147ae1L    # 1.055

    div-double/2addr v0, v2

    const-wide v2, 0x4003333333333333L    # 2.4

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    goto :goto_10
.end method

.method public static declared-synchronized loadPack(Ljava/lang/String;)V
    .registers 19

    .prologue
    .line 142
    const-class v3, Ldev/palettelab/PaletteCore;

    monitor-enter v3

    :try_start_3
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 143
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 144
    const/4 v0, 0x0

    .line 145
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    const-string v2, ";"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    array-length v7, v6

    const/4 v1, 0x0

    move v2, v1

    :goto_1b
    if-ge v2, v7, :cond_e5

    aget-object v1, v6, v2

    .line 146
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_29

    .line 145
    :cond_25
    :goto_25
    add-int/lit8 v1, v2, 0x1

    move v2, v1

    goto :goto_1b

    .line 147
    :cond_29
    const/16 v8, 0x7c

    invoke-virtual {v1, v8}, Ljava/lang/String;->indexOf(I)I

    move-result v8

    .line 148
    if-ltz v8, :cond_25

    .line 149
    const/4 v9, 0x0

    invoke-virtual {v1, v9, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    add-int/lit8 v8, v8, 0x1

    invoke-virtual {v1, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v8

    .line 151
    const/4 v1, 0x0

    invoke-virtual {v9, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    sparse-switch v1, :sswitch_data_106

    .line 155
    const-string v1, "Screen themes"

    .line 157
    :goto_46
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v10

    div-int/lit8 v10, v10, 0x6

    .line 158
    new-instance v11, Ldev/palettelab/PaletteCore$Pub;

    const/4 v12, 0x0

    invoke-direct {v11, v12}, Ldev/palettelab/PaletteCore$Pub;-><init>(Ldev/palettelab/PaletteCore$1;)V

    .line 159
    const/4 v12, 0x1

    invoke-virtual {v9, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v11, Ldev/palettelab/PaletteCore$Pub;->name:Ljava/lang/String;

    iput-object v1, v11, Ldev/palettelab/PaletteCore$Pub;->mood:Ljava/lang/String;

    iput v10, v11, Ldev/palettelab/PaletteCore$Pub;->n:I

    iput v0, v11, Ldev/palettelab/PaletteCore$Pub;->o:I

    new-array v1, v10, [[I

    iput-object v1, v11, Ldev/palettelab/PaletteCore$Pub;->rgb:[[I

    .line 160
    const/4 v1, 0x0

    :goto_64
    if-ge v1, v10, :cond_dc

    .line 161
    iget-object v9, v11, Ldev/palettelab/PaletteCore$Pub;->rgb:[[I

    mul-int/lit8 v12, v1, 0x6

    mul-int/lit8 v13, v1, 0x6

    add-int/lit8 v13, v13, 0x6

    invoke-virtual {v8, v12, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v12

    aput-object v12, v9, v1

    .line 162
    iget-object v9, v11, Ldev/palettelab/PaletteCore$Pub;->rgb:[[I

    aget-object v9, v9, v1

    invoke-static {v9}, Ldev/palettelab/PaletteCore;->r2l([I)[D

    move-result-object v9

    .line 163
    const/4 v12, 0x0

    aget-wide v12, v9, v12

    double-to-float v12, v12

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-interface {v5, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    const/4 v12, 0x1

    aget-wide v12, v9, v12

    const/4 v14, 0x2

    aget-wide v14, v9, v14

    const-wide v16, 0x400921fb54442d18L    # Math.PI

    mul-double v14, v14, v16

    const-wide v16, 0x4066800000000000L    # 180.0

    div-double v14, v14, v16

    invoke-static {v14, v15}, Ljava/lang/Math;->cos(D)D

    move-result-wide v14

    mul-double/2addr v12, v14

    double-to-float v12, v12

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-interface {v5, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 165
    const/4 v12, 0x1

    aget-wide v12, v9, v12

    const/4 v14, 0x2

    aget-wide v14, v9, v14

    const-wide v16, 0x400921fb54442d18L    # Math.PI

    mul-double v14, v14, v16

    const-wide v16, 0x4066800000000000L    # 180.0

    div-double v14, v14, v16

    invoke-static {v14, v15}, Ljava/lang/Math;->sin(D)D

    move-result-wide v14

    mul-double/2addr v12, v14

    double-to-float v9, v12

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-interface {v5, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 160
    add-int/lit8 v1, v1, 0x1

    goto :goto_64

    .line 152
    :sswitch_d0
    const-string v1, "Books & art"

    goto/16 :goto_46

    .line 153
    :sswitch_d4
    const-string v1, "Vision research"

    goto/16 :goto_46

    .line 154
    :sswitch_d8
    const-string v1, "Brands"

    goto/16 :goto_46

    .line 167
    :cond_dc
    add-int/2addr v0, v10

    .line 168
    invoke-interface {v4, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_e0
    .catchall {:try_start_3 .. :try_end_e0} :catchall_e2

    goto/16 :goto_25

    .line 142
    :catchall_e2
    move-exception v0

    monitor-exit v3

    throw v0

    .line 170
    :cond_e5
    :try_start_e5
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v0

    new-array v2, v0, [F

    .line 171
    const/4 v0, 0x0

    move v1, v0

    :goto_ed
    array-length v0, v2

    if-ge v1, v0, :cond_100

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    aput v0, v2, v1

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_ed

    .line 172
    :cond_100
    sput-object v4, Ldev/palettelab/PaletteCore;->PUB:Ljava/util/List;

    sput-object v2, Ldev/palettelab/PaletteCore;->LAB:[F
    :try_end_104
    .catchall {:try_start_e5 .. :try_end_104} :catchall_e2

    .line 173
    monitor-exit v3

    return-void

    .line 151
    :sswitch_data_106
    .sparse-switch
        0x42 -> :sswitch_d4
        0x4d -> :sswitch_d0
        0x52 -> :sswitch_d8
        0x57 -> :sswitch_d0
    .end sparse-switch
.end method

.method static lum([I)D
    .registers 9

    .prologue
    const-wide v6, 0x406fe00000000000L    # 255.0

    .line 121
    const-wide v0, 0x3fcb367a0f9096bcL    # 0.2126

    const/4 v2, 0x0

    aget v2, p0, v2

    int-to-double v2, v2

    div-double/2addr v2, v6

    invoke-static {v2, v3}, Ldev/palettelab/PaletteCore;->lin(D)D

    move-result-wide v2

    mul-double/2addr v0, v2

    const-wide v2, 0x3fe6e2eb1c432ca5L    # 0.7152

    const/4 v4, 0x1

    aget v4, p0, v4

    int-to-double v4, v4

    div-double/2addr v4, v6

    invoke-static {v4, v5}, Ldev/palettelab/PaletteCore;->lin(D)D

    move-result-wide v4

    mul-double/2addr v2, v4

    add-double/2addr v0, v2

    const-wide v2, 0x3fb27bb2fec56d5dL    # 0.0722

    const/4 v4, 0x2

    aget v4, p0, v4

    int-to-double v4, v4

    div-double/2addr v4, v6

    invoke-static {v4, v5}, Ldev/palettelab/PaletteCore;->lin(D)D

    move-result-wide v4

    mul-double/2addr v2, v4

    add-double/2addr v0, v2

    return-wide v0
.end method

.method private static num4(I)Ljava/lang/String;
    .registers 11

    .prologue
    .line 272
    new-instance v0, Ljava/math/BigDecimal;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "%.4f"

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    int-to-double v6, p0

    const-wide v8, 0x406fe00000000000L    # 255.0

    div-double/2addr v6, v8

    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    aput-object v5, v3, v4

    invoke-static {v1, v2, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/math/BigDecimal;->stripTrailingZeros()Ljava/math/BigDecimal;

    move-result-object v0

    .line 273
    invoke-virtual {v0}, Ljava/math/BigDecimal;->toPlainString()Ljava/lang/String;

    move-result-object v0

    .line 274
    return-object v0
.end method

.method public static publishedCount()I
    .registers 1

    .prologue
    .line 175
    sget-object v0, Ldev/palettelab/PaletteCore;->PUB:Ljava/util/List;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    :goto_5
    return v0

    :cond_6
    sget-object v0, Ldev/palettelab/PaletteCore;->PUB:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    goto :goto_5
.end method

.method public static r2h([I)Ljava/lang/String;
    .registers 7

    .prologue
    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v0, "#"

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    array-length v2, p0

    const/4 v0, 0x0

    :goto_9
    if-ge v0, v2, :cond_23

    aget v3, p0, v0

    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x2

    if-ge v4, v5, :cond_1d

    const/16 v4, 0x30

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_1d
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v0, 0x1

    goto :goto_9

    .line 85
    :cond_23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static r2l([I)[D
    .registers 13

    .prologue
    .line 90
    const/4 v0, 0x0

    aget v0, p0, v0

    int-to-double v0, v0

    const-wide v2, 0x406fe00000000000L    # 255.0

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ldev/palettelab/PaletteCore;->lin(D)D

    move-result-wide v0

    const/4 v2, 0x1

    aget v2, p0, v2

    int-to-double v2, v2

    const-wide v4, 0x406fe00000000000L    # 255.0

    div-double/2addr v2, v4

    invoke-static {v2, v3}, Ldev/palettelab/PaletteCore;->lin(D)D

    move-result-wide v2

    const/4 v4, 0x2

    aget v4, p0, v4

    int-to-double v4, v4

    const-wide v6, 0x406fe00000000000L    # 255.0

    div-double/2addr v4, v6

    invoke-static {v4, v5}, Ldev/palettelab/PaletteCore;->lin(D)D

    move-result-wide v4

    .line 91
    const-wide v6, 0x3fda61d629f2e197L    # 0.4122214708

    mul-double/2addr v6, v0

    const-wide v8, 0x3fe129a2d9e60e32L    # 0.5363325363

    mul-double/2addr v8, v2

    add-double/2addr v6, v8

    const-wide v8, 0x3faa572112081026L    # 0.0514459929

    mul-double/2addr v8, v4

    add-double/2addr v6, v8

    invoke-static {v6, v7}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v6

    .line 92
    const-wide v8, 0x3fcb1fa76156a7c5L    # 0.2119034982

    mul-double/2addr v8, v0

    const-wide v10, 0x3fe5c84a69936914L    # 0.6806995451

    mul-double/2addr v10, v2

    add-double/2addr v8, v10

    const-wide v10, 0x3fbb7e5df0497455L    # 0.1073969566

    mul-double/2addr v10, v4

    add-double/2addr v8, v10

    invoke-static {v8, v9}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v8

    .line 93
    const-wide v10, 0x3fb69afd7a044c17L    # 0.0883024619

    mul-double/2addr v0, v10

    const-wide v10, 0x3fd207ae728a2f45L    # 0.2817188376

    mul-double/2addr v2, v10

    add-double/2addr v0, v2

    const-wide v2, 0x3fe428c9177a5edbL    # 0.6299787005

    mul-double/2addr v2, v4

    add-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v0

    .line 94
    const-wide v2, 0x3fcaf02a3fe8a4faL    # 0.2104542553

    mul-double/2addr v2, v6

    const-wide v4, 0x3fe9655120032aadL    # 0.793617785

    mul-double/2addr v4, v8

    add-double/2addr v2, v4

    const-wide v4, 0x3f70add9bd572b38L    # 0.0040720468

    mul-double/2addr v4, v0

    sub-double/2addr v2, v4

    .line 95
    const-wide v4, 0x3fffa5e1bfffde12L    # 1.9779984951

    mul-double/2addr v4, v6

    const-wide v10, 0x40036dc1bffe5d3eL    # 2.428592205

    mul-double/2addr v10, v8

    sub-double/2addr v4, v10

    const-wide v10, 0x3fdcd686fff371a5L    # 0.4505937099

    mul-double/2addr v10, v0

    add-double/2addr v4, v10

    .line 96
    const-wide v10, 0x3f9a869680b729e0L    # 0.0259040371

    mul-double/2addr v6, v10

    const-wide v10, 0x3fe90c776001f502L    # 0.7827717662

    mul-double/2addr v8, v10

    add-double/2addr v6, v8

    const-wide v8, 0x3fe9e0ac0001353dL    # 0.808675766

    mul-double/2addr v0, v8

    sub-double v0, v6, v0

    .line 97
    const/4 v6, 0x3

    new-array v6, v6, [D

    const/4 v7, 0x0

    aput-wide v2, v6, v7

    const/4 v2, 0x1

    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v8

    aput-wide v8, v6, v2

    const/4 v2, 0x2

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v0

    const-wide v4, 0x4066800000000000L    # 180.0

    mul-double/2addr v0, v4

    const-wide v4, 0x400921fb54442d18L    # Math.PI

    div-double/2addr v0, v4

    const-wide v4, 0x4076800000000000L    # 360.0

    add-double/2addr v0, v4

    const-wide v4, 0x4076800000000000L    # 360.0

    rem-double/2addr v0, v4

    aput-wide v0, v6, v2

    return-object v6
.end method

.method private static readable([[II)Z
    .registers 8

    .prologue
    const-wide/high16 v4, 0x4012000000000000L    # 4.5

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 133
    const/4 v2, 0x5

    if-lt p1, v2, :cond_26

    aget-object v2, p0, v1

    aget-object v3, p0, v0

    invoke-static {v2, v3}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v2

    cmpl-double v2, v2, v4

    if-ltz v2, :cond_24

    aget-object v2, p0, v1

    add-int/lit8 v3, p1, -0x1

    aget-object v3, p0, v3

    invoke-static {v2, v3}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v2

    const-wide/high16 v4, 0x4008000000000000L    # 3.0

    cmpl-double v2, v2, v4

    if-ltz v2, :cond_24

    :cond_23
    :goto_23
    return v0

    :cond_24
    move v0, v1

    goto :goto_23

    :cond_26
    aget-object v2, p0, v1

    aget-object v3, p0, v0

    invoke-static {v2, v3}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v2

    cmpl-double v2, v2, v4

    if-gez v2, :cond_23

    move v0, v1

    goto :goto_23
.end method

.method static round(D)J
    .registers 4

    .prologue
    .line 67
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    add-double/2addr v0, p0

    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    move-result-wide v0

    double-to-long v0, v0

    return-wide v0
.end method

.method public static validHex(Ljava/lang/String;)Z
    .registers 2

    .prologue
    .line 69
    if-eqz p0, :cond_c

    const-string v0, "^#[0-9a-fA-F]{6}$"

    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_c

    const/4 v0, 0x1

    :goto_b
    return v0

    :cond_c
    const/4 v0, 0x0

    goto :goto_b
.end method
