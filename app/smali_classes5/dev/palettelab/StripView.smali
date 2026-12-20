.class public Ldev/palettelab/StripView;
.super Landroid/view/View;
.source "StripView.java"


# instance fields
.field private final clip:Landroid/graphics/Path;

.field private cols:[Ljava/lang/String;

.field private final paint:Landroid/graphics/Paint;

.field private final radius:F

.field private weights:[F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 4

    .prologue
    .line 19
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 12
    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    iput-object v0, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    .line 14
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/palettelab/StripView;->paint:Landroid/graphics/Paint;

    .line 15
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    .line 20
    const/high16 v0, 0x40400000    # 3.0f

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    iput v0, p0, Ldev/palettelab/StripView;->radius:F

    .line 21
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .registers 13

    .prologue
    const/4 v3, 0x0

    const/4 v2, 0x0

    .line 32
    iget-object v0, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    array-length v10, v0

    .line 33
    if-nez v10, :cond_8

    .line 49
    :goto_7
    return-void

    .line 34
    :cond_8
    invoke-virtual {p0}, Ldev/palettelab/StripView;->getWidth()I

    move-result v0

    int-to-float v8, v0

    invoke-virtual {p0}, Ldev/palettelab/StripView;->getHeight()I

    move-result v0

    int-to-float v4, v0

    .line 35
    iget-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 36
    iget-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1, v2, v2, v8, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget v5, p0, Ldev/palettelab/StripView;->radius:F

    iget v6, p0, Ldev/palettelab/StripView;->radius:F

    sget-object v7, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v1, v5, v6, v7}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 37
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 38
    iget-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 40
    iget-object v0, p0, Ldev/palettelab/StripView;->weights:[F

    if-eqz v0, :cond_80

    iget-object v5, p0, Ldev/palettelab/StripView;->weights:[F

    array-length v6, v5

    move v1, v3

    move v0, v2

    :goto_38
    if-ge v1, v6, :cond_40

    aget v7, v5, v1

    add-float/2addr v0, v7

    add-int/lit8 v1, v1, 0x1

    goto :goto_38

    :cond_40
    move v6, v0

    :goto_41
    move v9, v3

    move v1, v2

    .line 42
    :goto_43
    if-ge v9, v10, :cond_7c

    .line 43
    iget-object v0, p0, Ldev/palettelab/StripView;->weights:[F

    if-eqz v0, :cond_71

    cmpl-float v0, v6, v2

    if-lez v0, :cond_71

    iget-object v0, p0, Ldev/palettelab/StripView;->weights:[F

    aget v0, v0, v9

    mul-float/2addr v0, v8

    div-float/2addr v0, v6

    move v7, v0

    .line 44
    :goto_54
    iget-object v0, p0, Ldev/palettelab/StripView;->paint:Landroid/graphics/Paint;

    iget-object v3, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    aget-object v3, v3, v9

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 45
    add-int/lit8 v0, v10, -0x1

    if-ne v9, v0, :cond_76

    move v3, v8

    :goto_66
    iget-object v5, p0, Ldev/palettelab/StripView;->paint:Landroid/graphics/Paint;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 46
    add-float/2addr v1, v7

    .line 42
    add-int/lit8 v0, v9, 0x1

    move v9, v0

    goto :goto_43

    .line 43
    :cond_71
    int-to-float v0, v10

    div-float v0, v8, v0

    move v7, v0

    goto :goto_54

    .line 45
    :cond_76
    add-float v0, v1, v7

    const/high16 v3, 0x3f800000    # 1.0f

    add-float/2addr v3, v0

    goto :goto_66

    .line 48
    :cond_7c
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_7

    :cond_80
    move v6, v2

    goto :goto_41
.end method

.method public setColors([Ljava/lang/String;)V
    .registers 3

    .prologue
    .line 23
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Ldev/palettelab/StripView;->setColors([Ljava/lang/String;[F)V

    return-void
.end method

.method public setColors([Ljava/lang/String;[F)V
    .registers 5

    .prologue
    .line 26
    if-nez p1, :cond_15

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    :goto_5
    iput-object v0, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    .line 27
    if-eqz p2, :cond_17

    if-eqz p1, :cond_17

    array-length v0, p2

    array-length v1, p1

    if-ne v0, v1, :cond_17

    :goto_f
    iput-object p2, p0, Ldev/palettelab/StripView;->weights:[F

    .line 28
    invoke-virtual {p0}, Ldev/palettelab/StripView;->invalidate()V

    .line 29
    return-void

    :cond_15
    move-object v0, p1

    .line 26
    goto :goto_5

    .line 27
    :cond_17
    const/4 p2, 0x0

    goto :goto_f
.end method
