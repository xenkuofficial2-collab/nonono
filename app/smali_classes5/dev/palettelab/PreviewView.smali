.class public Ldev/palettelab/PreviewView;
.super Landroid/view/View;
.source "PreviewView.java"


# static fields
.field public static final COUNT:I = 0x4

.field public static final NAMES:[Ljava/lang/String;


# instance fields
.field private cols:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final d:F

.field private final p:Landroid/graphics/Paint;

.field private template:I


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .prologue
    .line 17
    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "Poster"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "App card"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "Bar chart"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "Gradient"

    aput-object v2, v0, v1

    sput-object v0, Ldev/palettelab/PreviewView;->NAMES:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .registers 4

    .prologue
    .line 24
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 20
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Ldev/palettelab/PreviewView;->d:F

    .line 26
    return-void
.end method

.method private col(I)I
    .registers 4

    .prologue
    .line 34
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    iget-object v1, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    rem-int v1, p1, v1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method private ink(Ljava/lang/String;)I
    .registers 3

    .prologue
    .line 35
    invoke-static {p1}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9

    const/high16 v0, -0x1000000

    :goto_8
    return v0

    :cond_9
    const/4 v0, -0x1

    goto :goto_8
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .registers 14

    .prologue
    const/high16 v11, 0x41600000    # 14.0f

    const/4 v6, 0x0

    const/high16 v10, 0x40800000    # 4.0f

    const/4 v1, 0x0

    const/4 v7, 0x1

    .line 38
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    if-eqz v0, :cond_13

    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_14

    .line 97
    :cond_13
    :goto_13
    return-void

    .line 39
    :cond_14
    invoke-virtual {p0}, Ldev/palettelab/PreviewView;->getWidth()I

    move-result v0

    int-to-float v3, v0

    invoke-virtual {p0}, Ldev/palettelab/PreviewView;->getHeight()I

    move-result v0

    int-to-float v4, v0

    .line 40
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    .line 41
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 42
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 43
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-direct {p0, v6}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 44
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0, v1, v1, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v10

    iget v8, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v8, v10

    iget-object v9, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2, v8, v9}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 45
    iget v0, p0, Ldev/palettelab/PreviewView;->template:I

    if-nez v0, :cond_129

    .line 47
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v6

    .line 48
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    add-int/lit8 v1, v5, -0x1

    invoke-static {v7, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    move v2, v7

    move-object v1, v0

    .line 49
    :goto_6a
    if-ge v2, v5, :cond_94

    .line 50
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v0

    invoke-static {v0, v6}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v8

    invoke-static {v1}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v0

    invoke-static {v0, v6}, Ldev/palettelab/PaletteCore;->contrast([I[I)D

    move-result-wide v10

    cmpl-double v0, v8, v10

    if-lez v0, :cond_347

    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 49
    :goto_90
    add-int/lit8 v2, v2, 0x1

    move-object v1, v0

    goto :goto_6a

    .line 51
    :cond_94
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    .line 52
    iget-object v1, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/high16 v1, 0x41f00000    # 30.0f

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v2

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 53
    const-string v0, "Make it loud."

    const/high16 v1, 0x41a00000    # 20.0f

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v2

    const/high16 v2, 0x42600000    # 56.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v6

    iget-object v6, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 54
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/high16 v1, 0x41700000    # 15.0f

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v2

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/16 v1, 0xcd

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 55
    const-string v0, "Poster sample"

    const/high16 v1, 0x41a00000    # 20.0f

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v2

    const/high16 v2, 0x42a80000    # 84.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v6

    iget-object v6, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 56
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/16 v1, 0xff

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 57
    :goto_ef
    if-ge v7, v5, :cond_13

    .line 58
    add-int/lit8 v0, v7, -0x1

    mul-int/lit8 v0, v0, 0x6

    rsub-int/lit8 v0, v0, 0x3c

    int-to-float v0, v0

    iget v1, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v0, v1

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    .line 59
    iget-object v1, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-direct {p0, v7}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 60
    add-int/lit8 v1, v7, -0x1

    mul-int/lit8 v1, v1, 0x22

    add-int/lit8 v1, v1, 0xa

    int-to-float v1, v1

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v2

    sub-float v1, v3, v1

    sub-float/2addr v1, v0

    add-int/lit8 v2, v7, -0x1

    mul-int/lit8 v2, v2, 0xe

    add-int/lit8 v2, v2, 0xc

    int-to-float v2, v2

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v6

    sub-float v2, v4, v2

    sub-float/2addr v2, v0

    iget-object v6, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v2, v0, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 57
    add-int/lit8 v7, v7, 0x1

    goto :goto_ef

    .line 62
    :cond_129
    iget v0, p0, Ldev/palettelab/PreviewView;->template:I

    if-ne v0, v7, :cond_29e

    .line 63
    const/high16 v0, 0x41800000    # 16.0f

    iget v1, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v0, v1

    .line 64
    new-instance v1, Landroid/graphics/RectF;

    sub-float v2, v3, v0

    sub-float v3, v4, v0

    invoke-direct {v1, v0, v0, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 65
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-direct {p0, v7}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget v0, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v0, v10

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v10

    iget-object v3, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 66
    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    rem-int v2, v7, v5

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {p0, v0}, Ldev/palettelab/PreviewView;->ink(Ljava/lang/String;)I

    move-result v0

    .line 67
    iget-object v2, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/high16 v2, 0x41880000    # 17.0f

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v3

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 68
    const-string v0, "Weekly report"

    iget v2, v1, Landroid/graphics/RectF;->left:F

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v11

    add-float/2addr v2, v3

    iget v3, v1, Landroid/graphics/RectF;->top:F

    const/high16 v4, 0x42000000    # 32.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v4, v6

    add-float/2addr v3, v4

    iget-object v4, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 69
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/high16 v2, 0x41500000    # 13.0f

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v3

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/16 v2, 0xcd

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 70
    const-string v0, "3 new colors added to your set."

    iget v2, v1, Landroid/graphics/RectF;->left:F

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v11

    add-float/2addr v2, v3

    iget v3, v1, Landroid/graphics/RectF;->top:F

    const/high16 v4, 0x42580000    # 54.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v4, v6

    add-float/2addr v3, v4

    iget-object v4, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 71
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/16 v2, 0xff

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 72
    new-instance v2, Landroid/graphics/RectF;

    iget v0, v1, Landroid/graphics/RectF;->left:F

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v11

    add-float/2addr v0, v3

    iget v3, v1, Landroid/graphics/RectF;->top:F

    const/high16 v4, 0x428c0000    # 70.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v4, v6

    add-float/2addr v3, v4

    iget v4, v1, Landroid/graphics/RectF;->left:F

    const/high16 v6, 0x42b40000    # 90.0f

    iget v7, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v6, v7

    add-float/2addr v4, v6

    iget v6, v1, Landroid/graphics/RectF;->top:F

    const/high16 v7, 0x42d40000    # 106.0f

    iget v8, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v7, v8

    add-float/2addr v6, v7

    invoke-direct {v2, v0, v3, v4, v6}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 73
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/4 v3, 0x2

    invoke-direct {p0, v3}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 v0, 0x41000000    # 8.0f

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v0, v3

    const/high16 v3, 0x41000000    # 8.0f

    iget v4, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v4

    iget-object v4, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v0, v3, v4}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 74
    iget-object v3, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    const/4 v4, 0x2

    rem-int/2addr v4, v5

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {p0, v0}, Ldev/palettelab/PreviewView;->ink(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v11

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 75
    const-string v0, "Open"

    iget v3, v2, Landroid/graphics/RectF;->left:F

    const/high16 v4, 0x41a00000    # 20.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v4, v6

    add-float/2addr v3, v4

    iget v2, v2, Landroid/graphics/RectF;->top:F

    const/high16 v4, 0x41b80000    # 23.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v4, v6

    add-float/2addr v2, v4

    iget-object v4, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v3, v2, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 76
    new-instance v2, Landroid/graphics/RectF;

    iget v0, v1, Landroid/graphics/RectF;->left:F

    const/high16 v3, 0x42cc0000    # 102.0f

    iget v4, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v4

    add-float/2addr v0, v3

    iget v3, v1, Landroid/graphics/RectF;->top:F

    const/high16 v4, 0x42980000    # 76.0f

    iget v6, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v4, v6

    add-float/2addr v3, v4

    iget v4, v1, Landroid/graphics/RectF;->left:F

    const/high16 v6, 0x43160000    # 150.0f

    iget v7, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v6, v7

    add-float/2addr v4, v6

    iget v1, v1, Landroid/graphics/RectF;->top:F

    const/high16 v6, 0x42c80000    # 100.0f

    iget v7, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v6, v7

    add-float/2addr v1, v6

    invoke-direct {v2, v0, v3, v4, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 77
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/4 v1, 0x3

    invoke-direct {p0, v1}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 v0, 0x41400000    # 12.0f

    iget v1, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v0, v1

    const/high16 v1, 0x41400000    # 12.0f

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v3

    iget-object v3, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v0, v1, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 78
    iget-object v1, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    iget-object v0, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    const/4 v3, 0x3

    rem-int/2addr v3, v5

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {p0, v0}, Ldev/palettelab/PreviewView;->ink(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/high16 v1, 0x41400000    # 12.0f

    iget v3, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v3

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 79
    const-string v0, "New"

    iget v1, v2, Landroid/graphics/RectF;->left:F

    const/high16 v3, 0x41300000    # 11.0f

    iget v4, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v4

    add-float/2addr v1, v3

    iget v2, v2, Landroid/graphics/RectF;->top:F

    const/high16 v3, 0x41800000    # 16.0f

    iget v4, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v3, v4

    add-float/2addr v2, v3

    iget-object v3, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    goto/16 :goto_13

    .line 80
    :cond_29e
    iget v0, p0, Ldev/palettelab/PreviewView;->template:I

    const/4 v2, 0x2

    if-ne v0, v2, :cond_304

    .line 81
    const/high16 v0, 0x41900000    # 18.0f

    iget v1, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v0

    const/high16 v0, 0x41200000    # 10.0f

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v0

    .line 82
    const/high16 v0, 0x40000000    # 2.0f

    mul-float/2addr v0, v1

    sub-float v0, v3, v0

    add-int/lit8 v3, v5, -0x2

    int-to-float v3, v3

    mul-float/2addr v3, v2

    sub-float/2addr v0, v3

    add-int/lit8 v3, v5, -0x1

    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    int-to-float v3, v3

    div-float v3, v0, v3

    move v0, v7

    .line 83
    :goto_2c1
    if-ge v0, v5, :cond_13

    .line 84
    mul-int/lit8 v6, v0, 0x25

    rem-int/lit8 v6, v6, 0x5a

    add-int/lit8 v6, v6, 0x32

    int-to-float v6, v6

    iget v7, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v6, v7

    const/high16 v7, 0x433e0000    # 190.0f

    iget v8, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v7, v8

    div-float v7, v4, v7

    mul-float/2addr v6, v7

    .line 85
    add-int/lit8 v7, v0, -0x1

    int-to-float v7, v7

    add-float v8, v3, v2

    mul-float/2addr v7, v8

    add-float/2addr v7, v1

    .line 86
    iget-object v8, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-direct {p0, v0}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v9

    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 87
    new-instance v8, Landroid/graphics/RectF;

    sub-float v9, v4, v1

    sub-float v6, v9, v6

    add-float v9, v7, v3

    sub-float v10, v4, v1

    invoke-direct {v8, v7, v6, v9, v10}, Landroid/graphics/RectF;-><init>(FFFF)V

    const/high16 v6, 0x40c00000    # 6.0f

    iget v7, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v6, v7

    const/high16 v7, 0x40c00000    # 6.0f

    iget v9, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v7, v9

    iget-object v9, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v8, v6, v7, v9}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 83
    add-int/lit8 v0, v0, 0x1

    goto :goto_2c1

    .line 90
    :cond_304
    new-array v0, v5, [I

    move v2, v6

    .line 91
    :goto_307
    if-ge v2, v5, :cond_312

    invoke-direct {p0, v2}, Ldev/palettelab/PreviewView;->col(I)I

    move-result v8

    aput v8, v0, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_307

    .line 92
    :cond_312
    if-ne v5, v7, :cond_345

    const/4 v2, 0x2

    new-array v5, v2, [I

    aget v2, v0, v6

    aput v2, v5, v6

    aget v0, v0, v6

    aput v0, v5, v7

    .line 93
    :goto_31f
    iget-object v8, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/LinearGradient;

    const/4 v6, 0x0

    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move v2, v1

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 94
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0, v1, v1, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget v1, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v1, v10

    iget v2, p0, Ldev/palettelab/PreviewView;->d:F

    mul-float/2addr v2, v10

    iget-object v3, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 95
    iget-object v0, p0, Ldev/palettelab/PreviewView;->p:Landroid/graphics/Paint;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    goto/16 :goto_13

    :cond_345
    move-object v5, v0

    goto :goto_31f

    :cond_347
    move-object v0, v1

    goto/16 :goto_90
.end method

.method public set(Ljava/util/List;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 29
    iput-object p1, p0, Ldev/palettelab/PreviewView;->cols:Ljava/util/List;

    .line 30
    iput p2, p0, Ldev/palettelab/PreviewView;->template:I

    .line 31
    invoke-virtual {p0}, Ldev/palettelab/PreviewView;->invalidate()V

    .line 32
    return-void
.end method
