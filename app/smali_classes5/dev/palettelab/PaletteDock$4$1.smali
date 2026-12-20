.class Ldev/palettelab/PaletteDock$4$1;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ldev/palettelab/PaletteDock$Result;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock$4;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteDock$4;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteDock$4;)V
    .registers 2

    .prologue
    .line 86
    iput-object p1, p0, Ldev/palettelab/PaletteDock$4$1;->this$0:Ldev/palettelab/PaletteDock$4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public done(Landroid/graphics/Bitmap;)V
    .registers 5

    .prologue
    .line 88
    if-nez p1, :cond_11

    iget-object v0, p0, Ldev/palettelab/PaletteDock$4$1;->this$0:Ldev/palettelab/PaletteDock$4;

    iget-object v0, v0, Ldev/palettelab/PaletteDock$4;->val$host:Landroid/app/Activity;

    const-string v1, "Could not read the editor preview."

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 90
    :goto_10
    return-void

    .line 89
    :cond_11
    iget-object v0, p0, Ldev/palettelab/PaletteDock$4$1;->this$0:Ldev/palettelab/PaletteDock$4;

    iget-object v0, v0, Ldev/palettelab/PaletteDock$4;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v0, p1}, Ldev/palettelab/PaletteLabPanel;->useBitmap(Landroid/graphics/Bitmap;)V

    goto :goto_10
.end method
