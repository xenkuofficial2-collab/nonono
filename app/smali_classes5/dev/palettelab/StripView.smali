.class public Ldev/palettelab/StripView;
.super Landroid/view/View;
.source "StripView.java"


# instance fields
.field private final clip:Landroid/graphics/Path;

.field private cols:[Ljava/lang/String;

.field private final paint:Landroid/graphics/Paint;

.field private final radius:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 4

    .prologue
    .line 18
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 12
    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    iput-object v0, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    .line 13
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/palettelab/StripView;->paint:Landroid/graphics/Paint;

    .line 14
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    .line 19
    const/high16 v0, 0x41200000    # 10.0f

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    iput v0, p0, Ldev/palettelab/StripView;->radius:F

    .line 20
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .registers 11

    .prologue
    const/4 v2, 0x0

    .line 28
    iget-object v0, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    array-length v7, v0

    .line 29
    if-nez v7, :cond_7

    .line 40
    :goto_6
    return-void

    .line 30
    :cond_7
    invoke-virtual {p0}, Ldev/palettelab/StripView;->getWidth()I

    move-result v0

    int-to-float v8, v0

    invoke-virtual {p0}, Ldev/palettelab/StripView;->getHeight()I

    move-result v0

    int-to-float v4, v0

    .line 31
    iget-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 32
    iget-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1, v2, v2, v8, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget v3, p0, Ldev/palettelab/StripView;->radius:F

    iget v5, p0, Ldev/palettelab/StripView;->radius:F

    sget-object v6, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v1, v3, v5, v6}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 33
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 34
    iget-object v0, p0, Ldev/palettelab/StripView;->clip:Landroid/graphics/Path;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 35
    const/4 v0, 0x0

    move v6, v0

    :goto_30
    if-ge v6, v7, :cond_57

    .line 36
    iget-object v0, p0, Ldev/palettelab/StripView;->paint:Landroid/graphics/Paint;

    iget-object v1, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    aget-object v1, v1, v6

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 37
    int-to-float v0, v6

    mul-float/2addr v0, v8

    int-to-float v1, v7

    div-float v1, v0, v1

    add-int/lit8 v0, v6, 0x1

    int-to-float v0, v0

    mul-float/2addr v0, v8

    int-to-float v3, v7

    div-float/2addr v0, v3

    const/high16 v3, 0x3f800000    # 1.0f

    add-float/2addr v3, v0

    iget-object v5, p0, Ldev/palettelab/StripView;->paint:Landroid/graphics/Paint;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 35
    add-int/lit8 v0, v6, 0x1

    move v6, v0

    goto :goto_30

    .line 39
    :cond_57
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_6
.end method

.method public setColors([Ljava/lang/String;)V
    .registers 3

    .prologue
    .line 23
    if-nez p1, :cond_5

    const/4 v0, 0x0

    new-array p1, v0, [Ljava/lang/String;

    :cond_5
    iput-object p1, p0, Ldev/palettelab/StripView;->cols:[Ljava/lang/String;

    .line 24
    invoke-virtual {p0}, Ldev/palettelab/StripView;->invalidate()V

    .line 25
    return-void
.end method
