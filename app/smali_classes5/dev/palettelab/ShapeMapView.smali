.class public Ldev/palettelab/ShapeMapView;
.super Landroid/view/View;
.source "ShapeMapView.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/ShapeMapView$Listener;,
        Ldev/palettelab/ShapeMapView$CropListener;
    }
.end annotation


# instance fields
.field private bmp:Landroid/graphics/Bitmap;

.field private cropListener:Ldev/palettelab/ShapeMapView$CropListener;

.field private cropMode:Z

.field private cropping:Z

.field private cx0:F

.field private cx1:F

.field private cy0:F

.field private cy1:F

.field private final d:F

.field private final dst:Landroid/graphics/RectF;

.field private final inv:Landroid/graphics/Matrix;

.field private listener:Ldev/palettelab/ShapeMapView$Listener;

.field private final m:Landroid/graphics/Matrix;

.field private final p:Landroid/graphics/Paint;

.field private pickColor:I

.field private px:F

.field private py:F

.field private res:Ldev/palettelab/Detector$Result;

.field private selected:I

.field private showShapes:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 6

    .prologue
    const/4 v3, 0x1

    const/high16 v2, -0x40800000    # -1.0f

    const/4 v1, 0x0

    .line 36
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 20
    const/4 v0, -0x1

    iput v0, p0, Ldev/palettelab/ShapeMapView;->selected:I

    .line 21
    iput v2, p0, Ldev/palettelab/ShapeMapView;->px:F

    iput v2, p0, Ldev/palettelab/ShapeMapView;->py:F

    .line 22
    iput v1, p0, Ldev/palettelab/ShapeMapView;->pickColor:I

    .line 24
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    .line 25
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Ldev/palettelab/ShapeMapView;->inv:Landroid/graphics/Matrix;

    .line 26
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    .line 27
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    .line 29
    iput-boolean v3, p0, Ldev/palettelab/ShapeMapView;->showShapes:Z

    .line 30
    iput-boolean v1, p0, Ldev/palettelab/ShapeMapView;->cropMode:Z

    .line 33
    iput-boolean v1, p0, Ldev/palettelab/ShapeMapView;->cropping:Z

    .line 37
    invoke-static {p1}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v0

    iput v0, p0, Ldev/palettelab/ShapeMapView;->d:F

    .line 38
    const v0, -0xe3e4e7

    invoke-virtual {p0, v0}, Ldev/palettelab/ShapeMapView;->setBackgroundColor(I)V

    .line 39
    return-void
.end method

.method private fit()V
    .registers 10

    .prologue
    const/high16 v8, 0x40000000    # 2.0f

    .line 69
    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 70
    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    if-nez v0, :cond_c

    .line 78
    :goto_b
    return-void

    .line 71
    :cond_c
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->getHeight()I

    move-result v1

    int-to-float v1, v1

    .line 72
    iget-object v2, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    int-to-float v2, v2

    div-float v2, v0, v2

    iget-object v3, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float v3, v1, v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v2

    .line 73
    iget-object v3, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v3, v2

    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v2

    .line 74
    iget-object v5, p0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    sub-float v6, v0, v3

    div-float/2addr v6, v8

    sub-float v7, v1, v4

    div-float/2addr v7, v8

    add-float/2addr v0, v3

    div-float/2addr v0, v8

    add-float/2addr v1, v4

    div-float/2addr v1, v8

    invoke-virtual {v5, v6, v7, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 75
    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    invoke-virtual {v0, v2, v2}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 76
    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    iget-object v1, p0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v1, v1, Landroid/graphics/RectF;->left:F

    iget-object v2, p0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v2, v2, Landroid/graphics/RectF;->top:F

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 77
    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    iget-object v1, p0, Ldev/palettelab/ShapeMapView;->inv:Landroid/graphics/Matrix;

    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    goto :goto_b
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .registers 18

    .prologue
    .line 81
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    if-nez v1, :cond_7

    .line 138
    :goto_6
    return-void

    .line 82
    :cond_7
    invoke-direct/range {p0 .. p0}, Ldev/palettelab/ShapeMapView;->fit()V

    .line 83
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 84
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    move-object/from16 v0, p0

    iget-object v3, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 85
    move-object/from16 v0, p0

    iget-boolean v1, v0, Ldev/palettelab/ShapeMapView;->showShapes:Z

    if-eqz v1, :cond_17d

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    if-eqz v1, :cond_17d

    .line 86
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    move-result v10

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    move-result v11

    .line 87
    const/4 v1, 0x0

    move v8, v1

    :goto_41
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget-object v1, v1, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v8, v1, :cond_17d

    .line 88
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget-object v1, v1, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Ldev/palettelab/Detector$Region;

    .line 89
    move-object/from16 v0, p0

    iget v1, v0, Ldev/palettelab/ShapeMapView;->selected:I

    if-ne v8, v1, :cond_168

    const/4 v1, 0x1

    move v9, v1

    .line 90
    :goto_62
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v1, v1, Landroid/graphics/RectF;->left:F

    iget v2, v7, Ldev/palettelab/Detector$Region;->l:F

    mul-float/2addr v2, v10

    add-float/2addr v2, v1

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v1, v1, Landroid/graphics/RectF;->top:F

    iget v3, v7, Ldev/palettelab/Detector$Region;->t:F

    mul-float/2addr v3, v11

    add-float/2addr v3, v1

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v1, v1, Landroid/graphics/RectF;->left:F

    iget v4, v7, Ldev/palettelab/Detector$Region;->r:F

    mul-float/2addr v4, v10

    add-float/2addr v4, v1

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v1, v1, Landroid/graphics/RectF;->top:F

    iget v5, v7, Ldev/palettelab/Detector$Region;->b:F

    mul-float/2addr v5, v11

    add-float/2addr v5, v1

    .line 91
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 92
    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    if-eqz v9, :cond_16c

    const/high16 v1, 0x40000000    # 2.0f

    :goto_9b
    move-object/from16 v0, p0

    iget v12, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v1, v12

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 93
    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    if-eqz v9, :cond_170

    const v1, -0x27bcd6

    :goto_ac
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    if-nez v9, :cond_d5

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    new-instance v6, Landroid/graphics/DashPathEffect;

    const/4 v12, 0x2

    new-array v12, v12, [F

    const/4 v13, 0x0

    const/high16 v14, 0x40800000    # 4.0f

    move-object/from16 v0, p0

    iget v15, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v14, v15

    aput v14, v12, v13

    const/4 v13, 0x1

    const/high16 v14, 0x40400000    # 3.0f

    move-object/from16 v0, p0

    iget v15, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v14, v15

    aput v14, v12, v13

    const/4 v13, 0x0

    invoke-direct {v6, v12, v13}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 95
    :cond_d5
    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 96
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 98
    iget v1, v7, Ldev/palettelab/Detector$Region;->id:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    .line 99
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 100
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/high16 v4, 0x41100000    # 9.0f

    move-object/from16 v0, p0

    iget v5, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v4, v5

    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 101
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v4, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 102
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v1

    const/high16 v4, 0x41000000    # 8.0f

    move-object/from16 v0, p0

    iget v5, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v4, v5

    add-float/2addr v4, v1

    const/high16 v1, 0x41600000    # 14.0f

    move-object/from16 v0, p0

    iget v5, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float v12, v1, v5

    .line 103
    move-object/from16 v0, p0

    iget-object v5, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    if-eqz v9, :cond_175

    const v1, -0x27bcd6

    :goto_12d
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 104
    add-float/2addr v4, v2

    add-float v5, v3, v12

    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 105
    move-object/from16 v0, p0

    iget-object v4, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    if-eqz v9, :cond_179

    const v1, -0x40a16

    :goto_145
    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 106
    const/high16 v1, 0x40800000    # 4.0f

    move-object/from16 v0, p0

    iget v4, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v1, v4

    add-float/2addr v1, v2

    add-float v2, v3, v12

    const/high16 v3, 0x40800000    # 4.0f

    move-object/from16 v0, p0

    iget v4, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v3, v4

    sub-float/2addr v2, v3

    move-object/from16 v0, p0

    iget-object v3, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v7, v1, v2, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 87
    add-int/lit8 v1, v8, 0x1

    move v8, v1

    goto/16 :goto_41

    .line 89
    :cond_168
    const/4 v1, 0x0

    move v9, v1

    goto/16 :goto_62

    .line 92
    :cond_16c
    const/high16 v1, 0x3f800000    # 1.0f

    goto/16 :goto_9b

    .line 93
    :cond_170
    const v1, -0x4c101624

    goto/16 :goto_ac

    .line 103
    :cond_175
    const v1, -0x33ebebed    # -3.8817868E7f

    goto :goto_12d

    .line 105
    :cond_179
    const v1, -0x101624

    goto :goto_145

    .line 109
    :cond_17d
    move-object/from16 v0, p0

    iget-boolean v1, v0, Ldev/palettelab/ShapeMapView;->cropMode:Z

    if-eqz v1, :cond_283

    move-object/from16 v0, p0

    iget-boolean v1, v0, Ldev/palettelab/ShapeMapView;->cropping:Z

    if-eqz v1, :cond_283

    .line 110
    const/4 v1, 0x4

    new-array v7, v1, [F

    const/4 v1, 0x0

    move-object/from16 v0, p0

    iget v2, v0, Ldev/palettelab/ShapeMapView;->cx0:F

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->cx1:F

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v2

    aput v2, v7, v1

    const/4 v1, 0x1

    move-object/from16 v0, p0

    iget v2, v0, Ldev/palettelab/ShapeMapView;->cy0:F

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->cy1:F

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v2

    aput v2, v7, v1

    const/4 v1, 0x2

    move-object/from16 v0, p0

    iget v2, v0, Ldev/palettelab/ShapeMapView;->cx0:F

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->cx1:F

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    aput v2, v7, v1

    const/4 v1, 0x3

    move-object/from16 v0, p0

    iget v2, v0, Ldev/palettelab/ShapeMapView;->cy0:F

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->cy1:F

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    aput v2, v7, v1

    .line 111
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    invoke-virtual {v1, v7}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 112
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 113
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/high16 v2, -0x67000000

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 114
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->left:F

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v3, v1, Landroid/graphics/RectF;->top:F

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v4, v1, Landroid/graphics/RectF;->right:F

    const/4 v1, 0x1

    aget v5, v7, v1

    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 115
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->left:F

    const/4 v1, 0x3

    aget v3, v7, v1

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v4, v1, Landroid/graphics/RectF;->right:F

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v5, v1, Landroid/graphics/RectF;->bottom:F

    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 116
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->left:F

    const/4 v1, 0x1

    aget v3, v7, v1

    const/4 v1, 0x0

    aget v4, v7, v1

    const/4 v1, 0x3

    aget v5, v7, v1

    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 117
    const/4 v1, 0x2

    aget v2, v7, v1

    const/4 v1, 0x1

    aget v3, v7, v1

    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->dst:Landroid/graphics/RectF;

    iget v4, v1, Landroid/graphics/RectF;->right:F

    const/4 v1, 0x3

    aget v5, v7, v1

    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 118
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 119
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/high16 v2, 0x40000000    # 2.0f

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v2, v3

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 120
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const v2, -0x27bcd6

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 121
    const/4 v1, 0x0

    aget v2, v7, v1

    const/4 v1, 0x1

    aget v3, v7, v1

    const/4 v1, 0x2

    aget v4, v7, v1

    const/4 v1, 0x3

    aget v5, v7, v1

    move-object/from16 v0, p0

    iget-object v6, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 123
    :cond_283
    move-object/from16 v0, p0

    iget v1, v0, Ldev/palettelab/ShapeMapView;->px:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_336

    .line 124
    const/4 v1, 0x2

    new-array v1, v1, [F

    const/4 v2, 0x0

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->px:F

    aput v3, v1, v2

    const/4 v2, 0x1

    move-object/from16 v0, p0

    iget v3, v0, Ldev/palettelab/ShapeMapView;->py:F

    aput v3, v1, v2

    .line 125
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->m:Landroid/graphics/Matrix;

    invoke-virtual {v2, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 126
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 127
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/high16 v3, 0x40400000    # 3.0f

    move-object/from16 v0, p0

    iget v4, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v3, v4

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 128
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const v3, -0xebebed

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 129
    const/4 v2, 0x0

    aget v2, v1, v2

    const/4 v3, 0x1

    aget v3, v1, v3

    const/high16 v4, 0x41100000    # 9.0f

    move-object/from16 v0, p0

    iget v5, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v4, v5

    move-object/from16 v0, p0

    iget-object v5, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 130
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/high16 v3, 0x3fc00000    # 1.5f

    move-object/from16 v0, p0

    iget v4, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v3, v4

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 131
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const v3, -0x101624

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 132
    const/4 v2, 0x0

    aget v2, v1, v2

    const/4 v3, 0x1

    aget v3, v1, v3

    const/high16 v4, 0x41100000    # 9.0f

    move-object/from16 v0, p0

    iget v5, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v4, v5

    move-object/from16 v0, p0

    iget-object v5, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 133
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 134
    move-object/from16 v0, p0

    iget-object v2, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    const/high16 v3, -0x1000000

    move-object/from16 v0, p0

    iget v4, v0, Ldev/palettelab/ShapeMapView;->pickColor:I

    or-int/2addr v3, v4

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 135
    const/4 v2, 0x0

    aget v2, v1, v2

    const/4 v3, 0x1

    aget v1, v1, v3

    const/high16 v3, 0x40a00000    # 5.0f

    move-object/from16 v0, p0

    iget v4, v0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v3, v4

    move-object/from16 v0, p0

    iget-object v4, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v1, v3, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 137
    :cond_336
    move-object/from16 v0, p0

    iget-object v1, v0, Ldev/palettelab/ShapeMapView;->p:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    goto/16 :goto_6
.end method

.method protected onMeasure(II)V
    .registers 9

    .prologue
    .line 61
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    .line 62
    iget-boolean v0, p0, Ldev/palettelab/ShapeMapView;->cropMode:Z

    if-eqz v0, :cond_49

    const/16 v0, 0x12c

    :goto_a
    int-to-float v0, v0

    iget v2, p0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v2

    .line 63
    const/high16 v0, 0x42f00000    # 120.0f

    iget v3, p0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 64
    iget-object v3, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    if-eqz v3, :cond_45

    const/high16 v0, 0x42b40000    # 90.0f

    iget v3, p0, Ldev/palettelab/ShapeMapView;->d:F

    mul-float/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    int-to-float v3, v1

    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    iget-object v5, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v4, v5

    mul-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 65
    :cond_45
    invoke-virtual {p0, v1, v0}, Ldev/palettelab/ShapeMapView;->setMeasuredDimension(II)V

    .line 66
    return-void

    .line 62
    :cond_49
    const/16 v0, 0xbe

    goto :goto_a
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .registers 11

    .prologue
    const/4 v8, 0x3

    const/4 v7, 0x0

    const/4 v6, 0x2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 141
    iget-object v2, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    if-nez v2, :cond_a

    .line 177
    :goto_9
    return v0

    .line 142
    :cond_a
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    .line 143
    iget-boolean v3, p0, Ldev/palettelab/ShapeMapView;->cropMode:Z

    if-eqz v3, :cond_c2

    .line 144
    invoke-direct {p0}, Ldev/palettelab/ShapeMapView;->fit()V

    .line 145
    new-array v3, v6, [F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    aput v4, v3, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    aput v4, v3, v1

    .line 146
    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->inv:Landroid/graphics/Matrix;

    invoke-virtual {v4, v3}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 147
    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    int-to-float v4, v4

    aget v5, v3, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    move-result v4

    invoke-static {v7, v4}, Ljava/lang/Math;->max(FF)F

    move-result v4

    iget-object v5, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    int-to-float v5, v5

    aget v3, v3, v1

    invoke-static {v5, v3}, Ljava/lang/Math;->min(FF)F

    move-result v3

    invoke-static {v7, v3}, Ljava/lang/Math;->max(FF)F

    move-result v3

    .line 148
    if-nez v2, :cond_66

    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    iput v4, p0, Ldev/palettelab/ShapeMapView;->cx1:F

    iput v4, p0, Ldev/palettelab/ShapeMapView;->cx0:F

    iput v3, p0, Ldev/palettelab/ShapeMapView;->cy1:F

    iput v3, p0, Ldev/palettelab/ShapeMapView;->cy0:F

    iput-boolean v1, p0, Ldev/palettelab/ShapeMapView;->cropping:Z

    .line 157
    :cond_61
    :goto_61
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->invalidate()V

    move v0, v1

    .line 158
    goto :goto_9

    .line 149
    :cond_66
    if-ne v2, v6, :cond_6d

    iput v4, p0, Ldev/palettelab/ShapeMapView;->cx1:F

    iput v3, p0, Ldev/palettelab/ShapeMapView;->cy1:F

    goto :goto_61

    .line 150
    :cond_6d
    if-eq v2, v1, :cond_71

    if-ne v2, v8, :cond_61

    .line 151
    :cond_71
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    invoke-interface {v3, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 152
    iget v3, p0, Ldev/palettelab/ShapeMapView;->cx0:F

    iget v4, p0, Ldev/palettelab/ShapeMapView;->cx1:F

    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    iget v4, p0, Ldev/palettelab/ShapeMapView;->cy0:F

    iget v5, p0, Ldev/palettelab/ShapeMapView;->cy1:F

    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    .line 153
    iget v5, p0, Ldev/palettelab/ShapeMapView;->cx0:F

    iget v6, p0, Ldev/palettelab/ShapeMapView;->cx1:F

    invoke-static {v5, v6}, Ljava/lang/Math;->max(FF)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    iget v6, p0, Ldev/palettelab/ShapeMapView;->cy0:F

    iget v7, p0, Ldev/palettelab/ShapeMapView;->cy1:F

    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    .line 154
    iput-boolean v0, p0, Ldev/palettelab/ShapeMapView;->cropping:Z

    .line 155
    if-ne v2, v1, :cond_61

    sub-int v0, v5, v3

    const/16 v2, 0x18

    if-lt v0, v2, :cond_61

    sub-int v0, v6, v4

    const/16 v2, 0x18

    if-lt v0, v2, :cond_61

    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->cropListener:Ldev/palettelab/ShapeMapView$CropListener;

    if-eqz v0, :cond_61

    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->cropListener:Ldev/palettelab/ShapeMapView$CropListener;

    invoke-interface {v0, v3, v4, v5, v6}, Ldev/palettelab/ShapeMapView$CropListener;->onCrop(IIII)V

    goto :goto_61

    .line 160
    :cond_c2
    if-nez v2, :cond_cb

    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    invoke-interface {v3, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 161
    :cond_cb
    if-eqz v2, :cond_cf

    if-ne v2, v6, :cond_166

    .line 162
    :cond_cf
    invoke-direct {p0}, Ldev/palettelab/ShapeMapView;->fit()V

    .line 163
    new-array v2, v6, [F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    aput v3, v2, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    aput v3, v2, v1

    .line 164
    iget-object v3, p0, Ldev/palettelab/ShapeMapView;->inv:Landroid/graphics/Matrix;

    invoke-virtual {v3, v2}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 165
    iget-object v3, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    aget v4, v2, v0

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 166
    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    aget v2, v2, v1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v4, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 167
    const/4 v0, -0x1

    .line 168
    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    if-eqz v4, :cond_15a

    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget v4, v4, Ldev/palettelab/Detector$Result;->gw:I

    if-lez v4, :cond_15a

    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget-object v4, v4, Ldev/palettelab/Detector$Result;->regionAt:[I

    if-eqz v4, :cond_15a

    .line 169
    iget-object v0, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget v0, v0, Ldev/palettelab/Detector$Result;->gw:I

    add-int/lit8 v0, v0, -0x1

    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget v4, v4, Ldev/palettelab/Detector$Result;->gw:I

    mul-int/2addr v4, v3

    iget-object v5, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    div-int/2addr v4, v5

    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 170
    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget v4, v4, Ldev/palettelab/Detector$Result;->gh:I

    add-int/lit8 v4, v4, -0x1

    iget-object v5, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget v5, v5, Ldev/palettelab/Detector$Result;->gh:I

    mul-int/2addr v5, v2

    iget-object v6, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    div-int/2addr v5, v6

    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    move-result v4

    .line 171
    iget-object v5, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget-object v5, v5, Ldev/palettelab/Detector$Result;->regionAt:[I

    iget-object v6, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    iget v6, v6, Ldev/palettelab/Detector$Result;->gw:I

    mul-int/2addr v4, v6

    add-int/2addr v0, v4

    aget v0, v5, v0

    .line 173
    :cond_15a
    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->listener:Ldev/palettelab/ShapeMapView$Listener;

    if-eqz v4, :cond_163

    iget-object v4, p0, Ldev/palettelab/ShapeMapView;->listener:Ldev/palettelab/ShapeMapView$Listener;

    invoke-interface {v4, v3, v2, v0}, Ldev/palettelab/ShapeMapView$Listener;->onPick(III)V

    :cond_163
    move v0, v1

    .line 174
    goto/16 :goto_9

    .line 176
    :cond_166
    if-eq v2, v1, :cond_16a

    if-ne v2, v8, :cond_171

    :cond_16a
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    invoke-interface {v2, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_171
    move v0, v1

    .line 177
    goto/16 :goto_9
.end method

.method public setCropMode(ZLdev/palettelab/ShapeMapView$CropListener;)V
    .registers 4

    .prologue
    .line 51
    iput-boolean p1, p0, Ldev/palettelab/ShapeMapView;->cropMode:Z

    iput-object p2, p0, Ldev/palettelab/ShapeMapView;->cropListener:Ldev/palettelab/ShapeMapView$CropListener;

    const/4 v0, 0x0

    iput-boolean v0, p0, Ldev/palettelab/ShapeMapView;->cropping:Z

    .line 52
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->requestLayout()V

    .line 53
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->invalidate()V

    .line 54
    return-void
.end method

.method public setListener(Ldev/palettelab/ShapeMapView$Listener;)V
    .registers 2

    .prologue
    .line 41
    iput-object p1, p0, Ldev/palettelab/ShapeMapView;->listener:Ldev/palettelab/ShapeMapView$Listener;

    return-void
.end method

.method public setPicked(III)V
    .registers 5

    .prologue
    .line 58
    int-to-float v0, p1

    iput v0, p0, Ldev/palettelab/ShapeMapView;->px:F

    int-to-float v0, p2

    iput v0, p0, Ldev/palettelab/ShapeMapView;->py:F

    iput p3, p0, Ldev/palettelab/ShapeMapView;->pickColor:I

    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->invalidate()V

    return-void
.end method

.method public setScan(Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;)V
    .registers 4

    .prologue
    .line 44
    iput-object p1, p0, Ldev/palettelab/ShapeMapView;->bmp:Landroid/graphics/Bitmap;

    iput-object p2, p0, Ldev/palettelab/ShapeMapView;->res:Ldev/palettelab/Detector$Result;

    const/4 v0, -0x1

    iput v0, p0, Ldev/palettelab/ShapeMapView;->selected:I

    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p0, Ldev/palettelab/ShapeMapView;->py:F

    iput v0, p0, Ldev/palettelab/ShapeMapView;->px:F

    .line 45
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->requestLayout()V

    .line 46
    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->invalidate()V

    .line 47
    return-void
.end method

.method public setSelected(I)V
    .registers 2

    .prologue
    .line 57
    iput p1, p0, Ldev/palettelab/ShapeMapView;->selected:I

    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->invalidate()V

    return-void
.end method

.method public setShowShapes(Z)V
    .registers 2

    .prologue
    .line 56
    iput-boolean p1, p0, Ldev/palettelab/ShapeMapView;->showShapes:Z

    invoke-virtual {p0}, Ldev/palettelab/ShapeMapView;->invalidate()V

    return-void
.end method
