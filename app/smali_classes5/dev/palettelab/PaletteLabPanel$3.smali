.class Ldev/palettelab/PaletteLabPanel$3;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->useScan(Landroid/graphics/Bitmap;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;

.field final synthetic val$b:Landroid/graphics/Bitmap;

.field final synthetic val$label:Ljava/lang/String;

.field final synthetic val$seq:I


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;Landroid/graphics/Bitmap;ILjava/lang/String;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 166
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$3;->this$0:Ldev/palettelab/PaletteLabPanel;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    iput p3, p0, Ldev/palettelab/PaletteLabPanel$3;->val$seq:I

    iput-object p4, p0, Ldev/palettelab/PaletteLabPanel$3;->val$label:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 9

    .prologue
    const/4 v2, 0x0

    .line 168
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v7

    .line 169
    mul-int v0, v3, v7

    new-array v1, v0, [I

    .line 170
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    move v4, v2

    move v5, v2

    move v6, v3

    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 171
    invoke-static {v1, v3, v7}, Ldev/palettelab/Detector;->run([III)Ldev/palettelab/Detector$Result;

    move-result-object v1

    .line 172
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    .line 173
    iget v2, v1, Ldev/palettelab/Detector$Result;->cropW:I

    if-lt v2, v3, :cond_27

    iget v2, v1, Ldev/palettelab/Detector$Result;->cropH:I

    if-ge v2, v7, :cond_60

    .line 175
    :cond_27
    const/4 v0, 0x0

    add-int/lit8 v2, v3, -0x1

    :try_start_2a
    iget v4, v1, Ldev/palettelab/Detector$Result;->cropX:I

    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/4 v2, 0x0

    add-int/lit8 v4, v7, -0x1

    iget v5, v1, Ldev/palettelab/Detector$Result;->cropY:I

    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    move-result v4

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 176
    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    const/4 v5, 0x1

    sub-int/2addr v3, v0

    iget v6, v1, Ldev/palettelab/Detector$Result;->cropW:I

    invoke-static {v3, v6}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-static {v5, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    const/4 v5, 0x1

    sub-int v6, v7, v2

    iget v7, v1, Ldev/palettelab/Detector$Result;->cropH:I

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-static {v4, v0, v2, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;
    :try_end_5f
    .catch Ljava/lang/Throwable; {:try_start_2a .. :try_end_5f} :catch_6f

    move-result-object v0

    .line 180
    :cond_60
    :goto_60
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$3;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$500(Ldev/palettelab/PaletteLabPanel;)Landroid/os/Handler;

    move-result-object v2

    new-instance v3, Ldev/palettelab/PaletteLabPanel$3$1;

    invoke-direct {v3, p0, v0, v1}, Ldev/palettelab/PaletteLabPanel$3$1;-><init>(Ldev/palettelab/PaletteLabPanel$3;Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 181
    return-void

    .line 177
    :catch_6f
    move-exception v0

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3;->val$b:Landroid/graphics/Bitmap;

    goto :goto_60
.end method
