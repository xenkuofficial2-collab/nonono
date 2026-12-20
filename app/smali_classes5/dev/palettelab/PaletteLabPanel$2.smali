.class Ldev/palettelab/PaletteLabPanel$2;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ldev/palettelab/ShapeMapView$CropListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->useFullFrame(Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;

.field final synthetic val$full:Landroid/graphics/Bitmap;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;Landroid/graphics/Bitmap;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 143
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$2;->val$full:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCrop(IIII)V
    .registers 12

    .prologue
    .line 145
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$2;->val$full:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$2;->val$full:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    .line 146
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$000(Ldev/palettelab/PaletteLabPanel;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "crop"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    int-to-float v5, p1

    int-to-float v6, v0

    div-float/2addr v5, v6

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ","

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    int-to-float v5, p2

    int-to-float v6, v1

    div-float/2addr v5, v6

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ","

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    int-to-float v5, p3

    int-to-float v6, v0

    div-float/2addr v5, v6

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ","

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    int-to-float v5, p4

    int-to-float v6, v1

    div-float/2addr v5, v6

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 147
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$100(Ldev/palettelab/PaletteLabPanel;)Ldev/palettelab/ShapeMapView;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Ldev/palettelab/ShapeMapView;->setCropMode(ZLdev/palettelab/ShapeMapView$CropListener;)V

    .line 148
    :try_start_61
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$2;->val$full:Landroid/graphics/Bitmap;

    const/4 v4, 0x1

    sub-int/2addr v0, p1

    sub-int v5, p3, p1

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/4 v4, 0x1

    sub-int/2addr v1, p2

    sub-int v5, p4, p2

    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v3, p1, p2, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v0

    const-string v1, "Editor (your area)"

    invoke-virtual {v2, v0, v1}, Ldev/palettelab/PaletteLabPanel;->useScan(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    :try_end_86
    .catch Ljava/lang/Throwable; {:try_start_61 .. :try_end_86} :catch_87

    .line 150
    :goto_86
    return-void

    .line 149
    :catch_87
    move-exception v0

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$200(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/TextView;

    move-result-object v0

    const-string v1, "That box did not work. Try again."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_86
.end method
